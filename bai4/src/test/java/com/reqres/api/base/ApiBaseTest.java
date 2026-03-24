package com.reqres.api.base;

import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeClass;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.lessThan;

public class ApiBaseTest {
    
    protected RequestSpecification requestSpec;
    
    @BeforeClass
    public void setUp() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
        
        requestSpec = given()
                .contentType(ContentType.JSON)
                .header("Accept", "application/json")
                .header("User-Agent", "reqres-qa-tests/1.0")
                .filter(new RequestLoggingFilter())
                .filter(new ResponseLoggingFilter());
    }
    
    protected void validateResponseTime(Response response) {
        response.then().time(lessThan(3000L));
    }
}