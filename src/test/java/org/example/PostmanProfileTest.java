package org.example;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.notNullValue;

public class PostmanProfileTest {

    private static final String BASE_URL = "https://api.getpostman.com";
    private static final String API_KEY = "PMAK-69c427d75f161c000154a188-232b63aa463a5e28f63c54202e16b40f0c";

    @BeforeClass
    public void setUp() {
        RestAssured.baseURI = BASE_URL;
    }

    @Test
    public void verifyGetMyProfile() {
        given()
                .header("X-Api-Key", API_KEY)
                .contentType(ContentType.JSON)
                .when()
                .get("/me")
                .then()
                .statusCode(200)
                .body("user", notNullValue())
                .body("user.username", notNullValue())
                .body("user.email", notNullValue())
                .body("user.fullName", notNullValue());
    }
}