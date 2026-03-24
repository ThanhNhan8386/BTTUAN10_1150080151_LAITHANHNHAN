package com.example.tests;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class DebugTest {
    
    @Test
    public void debugApiResponse() {
        RestAssured.baseURI = "https://reqres.in";
        
        given()
                .header("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36")
                .log().all()
                .when()
                .get("/api/users")
                .then()
                .log().all();
    }
}