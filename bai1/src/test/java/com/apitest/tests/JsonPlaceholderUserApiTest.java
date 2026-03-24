package com.apitest.tests;

import com.apitest.base.JsonPlaceholderBaseTest;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

/**
 * FALLBACK SOLUTION: JSONPlaceholder User API Tests
 * 
 * Thay thế cho ReqRes.in bị Cloudflare block
 * Sử dụng JSONPlaceholder API với cấu trúc tương tự
 * 
 * API Endpoints:
 * - GET /users - Lấy danh sách users
 * - GET /users/{id} - Lấy user theo ID
 * - GET /users/999 - Test user không tồn tại
 */
public class JsonPlaceholderUserApiTest extends JsonPlaceholderBaseTest {

    /**
     * Test 1: GET /users (equivalent to ReqRes page=1)
     * Kiểm tra danh sách users
     */
    @Test
    public void test1_getAllUsers() {
        given()
            .spec(requestSpec)
        .when()
            .get("/users")
        .then()
            .spec(responseSpec)
            .statusCode(200)
            .body("size()", greaterThan(0))  // Có ít nhất 1 user
            .body("[0].id", notNullValue())  // User đầu tiên có ID
            .body("[0].name", not(emptyOrNullString()));  // User có name
    }

    /**
     * Test 2: GET /users (kiểm tra structure)
     * Kiểm tra tất cả users có đủ fields bắt buộc
     */
    @Test
    public void test2_validateUserStructure() {
        given()
            .spec(requestSpec)
        .when()
            .get("/users")
        .then()
            .spec(responseSpec)
            .statusCode(200)
            .body("", everyItem(hasKey("id")))
            .body("", everyItem(hasKey("name")))
            .body("", everyItem(hasKey("username")))
            .body("", everyItem(hasKey("email")))
            .body("", everyItem(hasKey("address")));
    }

    /**
     * Test 3: GET /users/1
     * Kiểm tra thông tin chi tiết user có ID = 1
     */
    @Test
    public void test3_getUserById1() {
        given()
            .spec(requestSpec)
        .when()
            .get("/users/1")
        .then()
            .spec(responseSpec)
            .statusCode(200)
            .body("id", equalTo(1))
            .body("email", containsString("@"))  // Email có format đúng
            .body("name", not(emptyOrNullString()));  // Name không rỗng
    }

    /**
     * Test 4: GET /users/999
     * Kiểm tra trường hợp user không tồn tại
     */
    @Test
    public void test4_getUserNotFound() {
        given()
            .spec(requestSpec)
        .when()
            .get("/users/999")
        .then()
            .statusCode(404);  // JSONPlaceholder trả 404 cho resource không tồn tại
    }
}