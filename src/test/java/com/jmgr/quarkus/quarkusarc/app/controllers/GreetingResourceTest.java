package com.jmgr.quarkus.quarkusarc.app.controllers;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

@QuarkusTest
class GreetingResourceTest {

    @Test
    void returnsGreetingAsJson() {
        given()
                .when().get("/hello")
                .then()
                .statusCode(200)
                .contentType("application/json")
                .body("message", is("Hola desde Quarkus"));
    }
}
