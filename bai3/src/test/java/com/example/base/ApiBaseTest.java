package com.example.base;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.testng.annotations.BeforeClass;

import static io.restassured.RestAssured.expect;
import static io.restassured.RestAssured.given;

public class ApiBaseTest {
    
    protected RequestSpecification requestSpec;
    protected ResponseSpecification responseSpec;
    
    @BeforeClass
    public void setUp() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
        
        requestSpec = given()
                .contentType("application/json")
                .accept("application/json")
                .header("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36");
        
        responseSpec = expect();
    }
    
    protected RequestSpecification getRequestSpec() {
        return requestSpec;
    }
    
    protected ResponseSpecification getResponseSpec() {
        return responseSpec;
    }
}