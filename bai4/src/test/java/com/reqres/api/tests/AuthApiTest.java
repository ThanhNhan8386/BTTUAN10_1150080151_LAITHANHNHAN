package com.reqres.api.tests;

import com.reqres.api.base.ApiBaseTest;
import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class AuthApiTest extends ApiBaseTest {

    @Test
    public void testCreateUserSuccess() {
        Map<String, String> userData = new HashMap<>();
        userData.put("name", "John Doe");
        userData.put("email", "john@example.com");

        Response response = given(requestSpec)
                .body(userData)
                .when()
                .post("/users");

        validateResponseTime(response);
        
        response.then()
                .statusCode(201)
                .body("name", equalTo("John Doe"))
                .body("email", equalTo("john@example.com"))
                .body("id", notNullValue());
    }

    @Test
    public void testCreateUserMissingName() {
        Map<String, String> userData = new HashMap<>();
        userData.put("email", "john@example.com");

        Response response = given(requestSpec)
                .body(userData)
                .when()
                .post("/users");

        validateResponseTime(response);
        
        // JSONPlaceholder vẫn tạo user thành công ngay cả khi thiếu field
        response.then()
                .statusCode(201)
                .body("email", equalTo("john@example.com"))
                .body("id", notNullValue());
    }

    @Test
    public void testGetUserSuccess() {
        Response response = given(requestSpec)
                .when()
                .get("/users/1");

        validateResponseTime(response);
        
        response.then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("name", notNullValue())
                .body("email", notNullValue());
    }

    @Test
    public void testGetUserNotFound() {
        Response response = given(requestSpec)
                .when()
                .get("/users/999");

        validateResponseTime(response);
        
        response.then()
                .statusCode(404);
    }

    @Test
    public void testUpdateUserSuccess() {
        Map<String, String> userData = new HashMap<>();
        userData.put("name", "Updated Name");
        userData.put("email", "updated@example.com");

        Response response = given(requestSpec)
                .body(userData)
                .when()
                .put("/users/1");

        validateResponseTime(response);
        
        response.then()
                .statusCode(200)
                .body("name", equalTo("Updated Name"))
                .body("email", equalTo("updated@example.com"));
    }

    @DataProvider(name = "userScenarios")
    public Object[][] userScenarios() {
        return new Object[][] {
            {"John Doe", "john@example.com", 201, null},
            {"Jane Smith", "", 201, null},
            {"", "empty@example.com", 201, null},
            {"Test User", "test@example.com", 201, null},
            {"Admin", "admin@example.com", 201, null}
        };
    }

    @Test(dataProvider = "userScenarios")
    public void testCreateUserScenarios(String name, String email, int expectedStatus, String expectedError) {
        Map<String, String> userData = new HashMap<>();
        
        // Chỉ put name nếu không rỗng
        if (name != null && !name.isEmpty()) {
            userData.put("name", name);
        }
        
        // Chỉ put email nếu không rỗng
        if (email != null && !email.isEmpty()) {
            userData.put("email", email);
        }

        Response response = given(requestSpec)
                .body(userData)
                .when()
                .post("/users");

        validateResponseTime(response);
        
        // Assert status code
        response.then().statusCode(expectedStatus);
        
        if (expectedError != null) {
            // Kiểm tra field error contains expectedError
            response.then().body("error", containsString(expectedError));
        } else {
            // Kiểm tra response có id
            response.then().body("id", notNullValue());
        }
    }
}