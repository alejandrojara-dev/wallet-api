package com.davidjara.wallet;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;
import static org.hamcrest.Matchers.equalTo;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class AccountApiTest {

    @LocalServerPort
    private int port;

    @BeforeEach
    void setUp() {
        RestAssured.port = port;
    }

    @Test
    void shouldCreateAccountAndReturn201(){
        given()
                .contentType(ContentType.JSON)
                .body("""
                    {
                      "owner": "David", "balance": 100
                    }
                    """)
                .when()
                .post("/api/accounts")
                .then()
                .statusCode(200)
                .body("owner", equalTo("David"));
    }

    @Test
    void shouldReturn404WhenAccountDoesNotExist(){
        when()
                .get("/api/accounts/9999")
                .then()
                .statusCode(404)
                .body("message" ,equalTo("Account with id 9999 not found"));
    }

    @Test
    void shouldReturn400WhenOwnerHasNumbers(){
        given()
                .contentType(ContentType.JSON)
                .body("""
                    {
                      "owner": "David123", "balance": 100
                    }
                      """)
                .when()
                .post("/api/accounts")
                .then()
                .statusCode(400)
                .body("errors.owner", equalTo("Only letters"));
    }
}