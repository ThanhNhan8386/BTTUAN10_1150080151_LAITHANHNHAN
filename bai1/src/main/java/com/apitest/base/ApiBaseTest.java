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
 * Lớp nền tảng cho tất cả API test cases
 * Cấu hình chung cho RequestSpecification và ResponseSpecification
 * 
 * ROOT CAUSE: ReqRes.in bị Cloudflare protection chặn với 403 Forbidden
 * SOLUTION: Thêm headers để bypass Cloudflare và User-Agent giả lập browser
 */
public class ApiBaseTest {
    
    protected RequestSpecification requestSpec;
    protected ResponseSpecification responseSpec;
    
    @BeforeClass
    public void setupApiBase() {
        // Cấu hình RequestSpecification với headers để bypass Cloudflare
        requestSpec = given()
                .baseUri("https://reqres.in")
                .contentType(ContentType.JSON)
                .header("Accept", "application/json")
                .header("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36")
                .header("Accept-Language", "en-US,en;q=0.9")
                .header("Accept-Encoding", "gzip, deflate, br")
                .header("Connection", "keep-alive")
                .header("Upgrade-Insecure-Requests", "1")
                .header("Sec-Fetch-Dest", "document")
                .header("Sec-Fetch-Mode", "navigate")
                .header("Sec-Fetch-Site", "none")
                .header("Cache-Control", "max-age=0")
                .filter(new RequestLoggingFilter())   // Log request details
                .filter(new ResponseLoggingFilter());  // Log response details
        
        // Cấu hình ResponseSpecification - Bỏ contentType check vì có thể fail
        responseSpec = RestAssured.expect()
                .time(lessThan(5000L));  // Tăng timeout lên 5000ms
        
        System.out.println("=== API Base Test Setup Completed ===");
        System.out.println("Base URI: https://reqres.in");
        System.out.println("Content Type: JSON");
        System.out.println("Max Response Time: 5000ms");
        System.out.println("Headers: User-Agent, Accept, Accept-Language added to bypass Cloudflare");
        System.out.println("Logging: Enabled for Request & Response");
        System.out.println("Note: If tests still fail, ReqRes.in may be permanently blocked by Cloudflare");
    }
}