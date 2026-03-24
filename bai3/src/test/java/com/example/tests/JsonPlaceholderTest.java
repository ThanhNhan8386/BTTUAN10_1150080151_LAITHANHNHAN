package com.example.tests;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class JsonPlaceholderTest {
    
    @BeforeClass
    public void setUp() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }
    
    @Test(description = "Test JSONPlaceholder API to verify it works")
    public void testJsonPlaceholderUsers() {
        given()
                .log().all()
                .when()
                .get("/users")
                .then()
                .log().all()
                .statusCode(200);
    }
    
    @Test(description = "Test single user")
    public void testSingleUser() {
        given()
                .log().all()
                .when()
                .get("/users/1")
                .then()
                .log().all()
                .statusCode(200);
    }
}