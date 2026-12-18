package com.piecekeeper.Gateway;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.client.RestTestClient;

//Setup on random port, not already in use
@SpringBootTest(
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
@AutoConfigureRestTestClient
public class GatewayCorsTest {

    @Autowired
    private RestTestClient restTestClient;

    //Test CORS, allows requests from correct frontend origin
    @Test
    void shouldAllowFrontendOrigin() {
        restTestClient.options()
                .uri("/api/articles")
                .header("Origin", "http://localhost:5173")
                .header("Access-Control-Request-Method", "GET")
                .exchange()
                .expectStatus().isOk()
                .expectHeader()
                .valueEquals("Access-Control-Allow-Origin", "http://localhost:5173");
    }
    //Test CORS, denies requests from wrong origin (status 403)
    @Test
    void shouldRejectUnknownOrigin() {
        restTestClient.options()
                .uri("/api/articles")
                .header("Origin", "http://test.com")
                .header("Access-Control-Request-Method", "GET")
                .exchange()
                .expectStatus().isForbidden()
                .expectHeader()
                .doesNotExist("Access-Control-Allow-Origin");
    }
    //Test CORS, allows postRequests from correct frontend origin
    @Test
    void shouldAllowPostMethod() {
        restTestClient.options()
                .uri("/api/articles")
                .header("Origin", "http://localhost:5173")
                .header("Access-Control-Request-Method", "POST")
                .exchange()
                .expectStatus().isOk()
                .expectHeader()
                .valueEquals(
                        "Access-Control-Allow-Origin",
                        "http://localhost:5173"
                );
    }
}
