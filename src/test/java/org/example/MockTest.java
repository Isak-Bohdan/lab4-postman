package org.example;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class MockTest {

    private static final String BASE_URL = "https://cd9b164d-a7f3-485f-9e3b-87faf48531aa.mock.pstmn.io";

    @BeforeClass
    public void setUp() {
        RestAssured.baseURI = BASE_URL;
    }

    @Test
    public void verifyGetSuccess() {
        given()
                .contentType(ContentType.JSON)
                .when()
                .get("/ownerName/success")
                .then()
                .statusCode(200)
                .body("name", equalTo("Isak Bohdan"));
    }

    @Test
    public void verifyGetUnsuccess() {
        given()
                .contentType(ContentType.JSON)
                .when()
                .get("/ownerName/unsuccess")
                .then()
                .statusCode(403)
                .body("exception", equalTo("I won't say my name"));
    }

    @Test
    public void verifyPost200() {
        given()
                .contentType(ContentType.JSON)
                .queryParam("permission", "yes")
                .when()
                .post("/createSomething")
                .then()
                .statusCode(200)
                .body("result", equalTo("Nothing was created"));
    }

    @Test
    public void verifyPost400() {
        given()
                .contentType(ContentType.JSON)
                .when()
                .post("/createSomething")
                .then()
                .statusCode(400)
                .body("result", equalTo("You don't have permission to create Something"));
    }

    @Test
    public void verifyPut500() {
        Map<String, String> requestBody = Map.of(
                "name", "",
                "surname", ""
        );

        given()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .put("/updateMe")
                .then()
                .statusCode(500);
    }

    @Test
    public void verifyDelete410() {
        given()
                .contentType(ContentType.JSON)
                .header("SessionId", "123456789")
                .when()
                .delete("/deleteWorld")
                .then()
                .statusCode(410)
                .body("world", equalTo("0"));
    }
}