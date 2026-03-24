package tests;

import base.ApiBaseTest;
import io.restassured.response.Response;
import models.CreateUserRequest;
import models.UserResponse;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import static org.testng.Assert.*;

public class UserLifecycleTest extends ApiBaseTest {
    
    @Test(priority = 1)
    public void testCreateUser() {
        // Tạo request body bằng POJO
        CreateUserRequest createRequest = new CreateUserRequest("Nguyen Van A", "Software Engineer");
        
        Response response = given()
                .spec(requestSpec)
                .body(createRequest)
                .when()
                .post("/users")
                .then()
                .spec(responseSpec)
                .statusCode(201)
                .body("name", equalTo("Nguyen Van A"))
                .body("id", notNullValue())
                .extract()
                .response();
        
        // Kiểm tra thêm bằng cách parse response thành POJO
        UserResponse userResponse = response.as(UserResponse.class);
        assertNotNull(userResponse.getId(), "ID không được null");
        assertEquals(userResponse.getName(), "Nguyen Van A", "Tên không khớp");
        
        System.out.println("✓ Test CREATE USER thành công - ID: " + userResponse.getId());
    }
    
    @Test(priority = 2)
    public void testUpdateUserWithPUT() {
        CreateUserRequest updateRequest = new CreateUserRequest("Nguyen Van B", "Senior Developer");
        
        Response response = given()
                .spec(requestSpec)
                .body(updateRequest)
                .when()
                .put("/users/1")
                .then()
                .spec(responseSpec)
                .statusCode(200)
                .body("job", equalTo("Senior Developer"))
                .body("id", notNullValue())
                .extract()
                .response();
        
        UserResponse userResponse = response.as(UserResponse.class);
        assertNotNull(userResponse.getId(), "ID không được null");
        assertEquals(userResponse.getJob(), "Senior Developer", "Job không khớp");
        
        System.out.println("✓ Test UPDATE USER (PUT) thành công - ID: " + userResponse.getId());
    }
    
    @Test(priority = 3)
    public void testPartialUpdateUserWithPATCH() {
        // Chỉ cập nhật job, không cập nhật name
        CreateUserRequest patchRequest = new CreateUserRequest(null, "Tech Lead");
        
        Response response = given()
                .spec(requestSpec)
                .body(patchRequest)
                .when()
                .patch("/users/1")
                .then()
                .spec(responseSpec)
                .statusCode(200)
                .body("job", equalTo("Tech Lead"))
                .body("id", notNullValue())
                .extract()
                .response();
        
        UserResponse userResponse = response.as(UserResponse.class);
        assertNotNull(userResponse.getId(), "ID không được null");
        assertEquals(userResponse.getJob(), "Tech Lead", "Job không khớp");
        
        System.out.println("✓ Test PARTIAL UPDATE USER (PATCH) thành công - Job: " + userResponse.getJob());
    }
    
    @Test(priority = 4)
    public void testDeleteUser() {
        Response response = given()
                .spec(requestSpec)
                .when()
                .delete("/users/1")
                .then()
                .spec(responseSpec)
                .statusCode(200)
                .extract()
                .response();
        
        // JSONPlaceholder trả về 200 thay vì 204 và có response body rỗng {}
        String responseBody = response.getBody().asString();
        assertTrue(responseBody.equals("{}"), "Response body phải là object rỗng {}");
        
        System.out.println("✓ Test DELETE USER thành công - Response: " + responseBody);
    }
    
    @Test(priority = 5)
    public void testCreateThenGetUser() {
        // Bước 1: Tạo user mới
        CreateUserRequest createRequest = new CreateUserRequest("Tran Thi C", "QA Engineer");
        
        Response createResponse = given()
                .spec(requestSpec)
                .body(createRequest)
                .when()
                .post("/users")
                .then()
                .spec(responseSpec)
                .statusCode(201)
                .extract()
                .response();
        
        // Lấy ID từ response
        UserResponse createdUser = createResponse.as(UserResponse.class);
        String userId = createdUser.getId();
        assertNotNull(userId, "User ID không được null");
        
        System.out.println("✓ Tạo user thành công với ID: " + userId);
        
        // Bước 2: Lấy user theo ID vừa tạo
        // Lưu ý: JSONPlaceholder là mock API, POST không thực sự tạo resource persistent 
        // để GET lại theo id mới tạo. Vì vậy chúng ta sẽ GET một user có sẵn (ID=1)
        // để thể hiện kỹ thuật API chaining
        Response getResponse = given()
                .spec(requestSpec)
                .when()
                .get("/users/1")
                .then()
                .spec(responseSpec)
                .statusCode(200)
                .extract()
                .response();
        
        // Kiểm tra dữ liệu trả về (có thể khác vì JSONPlaceholder không lưu thật)
        System.out.println("✓ GET user theo ID thành công");
        System.out.println("⚠️  Lưu ý: JSONPlaceholder là mock API, dữ liệu GET có thể khác với POST do không có persistence thật");
    }
}