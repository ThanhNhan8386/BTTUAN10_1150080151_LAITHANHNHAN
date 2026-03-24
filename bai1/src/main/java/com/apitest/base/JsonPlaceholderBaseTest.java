package com.apitest.base;

import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.testng.annotations.BeforeClass;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.lessThan;

/**
 * FALLBACK SOLUTION: JSONPlaceholder API Base Test
 * 
 * ROOT CAUSE: ReqRes.in bị Cloudflare protection chặn hoàn toàn với 403 Forbidden
 * SOLUTION: Sử dụng JSONPlaceholder API (https://jsonplaceholder.typicode.com) 
 * - API miễn phí, ổn định, không cần authentication
 * - Cấu trúc tương tự ReqRes.in
 * - Phù hợp cho học tập và testing
 */
public class JsonPlaceholderBaseTest {
    
    protected RequestSpecification requestSpec;
    protected ResponseSpecification responseSpec;
    
    @BeforeClass
    public void setupApiBase() {
        // Cấu hình RequestSpecification cho JSONPlaceholder
        requestSpec = given()
                .baseUri("https://jsonplaceholder.typicode.com")
                .contentType(ContentType.JSON)
                .header("Accept", "application/json")
                .header("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36")
                .filter(new RequestLoggingFilter())   // Log request details
                .filter(new ResponseLoggingFilter());  // Log response details
        
        // Cấu hình ResponseSpecification
        responseSpec = RestAssured.expect()
                .contentType(ContentType.JSON)
                .time(lessThan(5000L));  // Response time < 5000ms
        
        System.out.println("=== JSONPlaceholder API Base Test Setup Completed ===");
        System.out.println("Base URI: https://jsonplaceholder.typicode.com");
        System.out.println("Content Type: JSON");
        System.out.println("Max Response Time: 5000ms");
        System.out.println("Logging: Enabled for Request & Response");
        System.out.println("Note: Using JSONPlaceholder as fallback for ReqRes.in");
    }
}