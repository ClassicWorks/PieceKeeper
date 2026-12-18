package com.piecekeeper.Gateway;

import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.client.WireMock;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.springframework.http.MediaType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.test.web.servlet.client.RestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;


import static com.github.tomakehurst.wiremock.client.WireMock.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

//Setups for testing, wireMock & testClient uses a random port not already in use
@SpringBootTest(
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
@AutoConfigureRestTestClient
class GatewayRoutingTest{
    private static WireMockServer wireMock;

    @Autowired
    private RestTestClient restTestClient;

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry){
        registry.add("INVENTORY_SERVICE_URL", ()-> wireMock.baseUrl());
    }

    @BeforeAll
    static void setup(){
        wireMock = new WireMockServer(com.github.tomakehurst.wiremock.core.WireMockConfiguration.options().dynamicPort());
        wireMock.start();
    }
    @AfterAll
    static void tearDown(){
        if (wireMock != null){
            wireMock.stop();
        }
    }
    //Test, getRequest returns status 200, status OK
    @Test
    void shouldRouteToInventoryService() {
        wireMock.stubFor(
                get(urlEqualTo("/api/articles"))
                        .willReturn(
                                aResponse()
                                        .withStatus(200)
                                        .withBody("Inventory fungerar")
                        )
        );

        String response = restTestClient.get()
                .uri("/api/articles")
                .exchange()
                .expectStatus().isOk()
                .expectBody(String.class)
                .returnResult()
                .getResponseBody();

        System.out.println("Svar från inventory (get): " + response);

        assertEquals("Inventory fungerar", response);

        wireMock.verify(getRequestedFor(urlEqualTo("/api/articles")));
    }
    //Test, postRequest returns status 201 created
    @Test
    void shouldForwardPostRequest() {
        wireMock.stubFor(
                post(urlEqualTo("/api/articles"))
                        .willReturn(
                                aResponse().withStatus(201).withBody("Post fungerar")
                        )
        );
        String response = restTestClient.post()
                .uri("/api/articles")
                .contentType(MediaType.APPLICATION_JSON)
                .body("{\"name\":\"Skruv\"}")
                .exchange()
                .expectStatus().isCreated()
                .expectBody(String.class)
                .returnResult()
                .getResponseBody();

        System.out.println("Svar från inventory (post): " + response);

        assertEquals("Post fungerar", response);

        wireMock.verify(1, postRequestedFor(urlEqualTo("/api/articles")).withRequestBody(containing("Skruv")));
    }
    //Test deleteRequest returns status 204 no content
    @Test
    void shouldForwardDeleteRequest() {
        wireMock.stubFor(
                delete(urlEqualTo("/api/articles/123"))
                        .willReturn(
                                aResponse().withStatus(204).withBody("Delete fungerar")
                        )
        );
        String response = restTestClient.delete()
                .uri("/api/articles/123")
                .exchange()
                .expectStatus().isNoContent()
                .expectBody(String.class)
                .returnResult()
                .getResponseBody();

        assertNull(response);

        System.out.println(response);

        wireMock.verify(1, deleteRequestedFor(urlEqualTo("/api/articles/123")));
    }
    //Test getRequest with query returns status 200 OK with correct String
    @Test
    void shouldForwardQueryParameters() {
        wireMock.stubFor(
                get(urlEqualTo("/api/articles?category=skruv"))
                        .willReturn(
                                aResponse()
                                        .withStatus(200)
                                        .withBody("Skruvar")
                        )
        );

        restTestClient.get()
                .uri("/api/articles?category=skruv")
                .exchange()
                .expectStatus().isOk()
                .expectBody(String.class)
                .isEqualTo("Skruvar");

         wireMock.verify(1,
                 getRequestedFor(
                         urlEqualTo("/api/articles?category=skruv")
                 ));
    }

}