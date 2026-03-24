package com.apitest.tests;

import com.apitest.base.ApiBaseTest;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

/**
 * Test class cho User API endpoints
 * Kế thừa từ ApiBaseTest để sử dụng requestSpec và responseSpec đã cấu hình
 * 
 * NOTE: Nếu ReqRes.in bị Cloudflare block, các test sẽ fail với 403
 * Fallback solution: Sử dụng JSONPlaceholder hoặc WireMock server
 */
public class UserApiTest extends ApiBaseTest {

    /**
     * Test 1: GET /api/users?page=1
     * Kiểm tra danh sách users trang 1
     */
    @Test
    public void test1_getUsersPage1() {
        given()
            .spec(requestSpec)
        .when()
            .get("/api/users?page=1")
        .then()
            .spec(responseSpec)
            .statusCode(200)
            .contentType(containsString("application/json"))  // Manual content-type check
            .body("page", equalTo(1))
            .body("total_pages", greaterThan(0))
            .body("data.size()", greaterThanOrEqualTo(1));
    }

    /**
     * Test 2: GET /api/users?page=2  
     * Kiểm tra danh sách users trang 2 và validate các field bắt buộc
     */
    @Test
    public void test2_getUsersPage2() {
        given()
            .spec(requestSpec)
        .when()
            .get("/api/users?page=2")
        .then()
            .spec(responseSpec)
            .statusCode(200)
            .contentType(containsString("application/json"))  // Manual content-type check
            .body("page", equalTo(2))
            .body("data", everyItem(hasKey("id")))
            .body("data", everyItem(hasKey("email")))
            .body("data", everyItem(hasKey("first_name")))
            .body("data", everyItem(hasKey("last_name")))
            .body("data", everyItem(hasKey("avatar")));
    }

    /**
     * Test 3: GET /api/users/3
     * Kiểm tra thông tin chi tiết user có ID = 3
     */
    @Test
    public void test3_getUserById3() {
        given()
            .spec(requestSpec)
        .when()
            .get("/api/users/3")
        .then()
            .spec(responseSpec)
            .statusCode(200)
            .contentType(containsString("application/json"))  // Manual content-type check
            .body("data.id", equalTo(3))
            .body("data.email", containsString("@reqres.in"))
            .body("data.first_name", not(emptyOrNullString()));
    }

    /**
     * Test 4: GET /api/users/9999
     * Kiểm tra trường hợp user không tồn tại
     */
    @Test
    public void test4_getUserNotFound() {
        given()
            .spec(requestSpec)
        .when()
            .get("/api/users/9999")
        .then()
            .statusCode(404)  // Không dùng responseSpec vì 404 có thể không trả JSON
            .body(equalTo("{}"));  // Body là object rỗng
    }
}