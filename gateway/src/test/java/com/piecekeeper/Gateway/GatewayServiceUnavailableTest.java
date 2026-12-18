package com.piecekeeper.Gateway;

import com.github.tomakehurst.wiremock.WireMockServer;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.client.RestTestClient;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static com.github.tomakehurst.wiremock.client.WireMock.getRequestedFor;
import static com.github.tomakehurst.wiremock.client.WireMock.urlEqualTo;

//Setups for testing, wireMock & testClient uses a random port not already in use
@SpringBootTest(
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
@AutoConfigureRestTestClient
public class GatewayServiceUnavailableTest {
    private static WireMockServer wireMock;

    @Autowired
    private RestTestClient restTestClient;

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry){
        registry.add("INVENTORY_SERVICE_URL", () -> wireMock.baseUrl());
    }

    @BeforeAll
    static void setup(){
        wireMock = new WireMockServer(com.github.tomakehurst.wiremock.core.WireMockConfiguration.options().dynamicPort());
        wireMock.start();
    }
    @BeforeEach
    void resetWireMock() {
        wireMock.resetAll();
    }
    @AfterAll
    static void tearDown(){
        if(wireMock != null){
            wireMock.stop();
        }
    }
    //Test, getRequest returns status 500 internal server error
    @Test
    void shouldForward500FromInventory(){
        wireMock.stubFor(
                get(urlEqualTo("/api/articles/500"))
                        .willReturn(
                                aResponse()
                                        .withStatus(500)
                        )
        );

        restTestClient.get()
                .uri("/api/articles/500")
                .exchange()
                .expectStatus().isEqualTo(500);

        wireMock.verify(
                1, getRequestedFor(
                        urlEqualTo("/api/articles/500")
                )
        );
    }
}
