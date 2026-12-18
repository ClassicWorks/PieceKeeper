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

//Setups for testing, wireMock & testClient uses a random port not already in use
@SpringBootTest(
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
@AutoConfigureRestTestClient
public class GatewayErrorHandlingTest {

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
    //Test, getRequest returns status 404 not found
    @Test
    void shouldForward404FromInventory(){
        wireMock.stubFor(
                get(urlEqualTo("/api/articles/999"))
                        .willReturn(
                                aResponse()
                                        .withStatus(404)
                        )
        );

        restTestClient.get()
                .uri("/api/articles/999")
                .exchange()
                .expectStatus().isNotFound();

        wireMock.verify(
                1, getRequestedFor(
                        urlEqualTo("/api/articles/999")
                )
        );
    }
    //Test, inventory service is unavailable and returns no response from a get request
    @Test
    void shouldHandleInventoryServiceUnavailable() {
        wireMock.stop();

        try {
            restTestClient.get()
                    .uri("/api/articles")
                    .exchange()
                    .expectStatus().is5xxServerError();
        } finally {
            wireMock.start();
        }

    }
}

