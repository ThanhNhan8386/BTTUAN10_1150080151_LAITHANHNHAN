package com.example.tests;

import com.example.base.ApiBaseTest;
import org.testng.annotations.Test;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;

public class UserSchemaTest extends ApiBaseTest {

    @Test(description = "Validate user list schema for GET /users")
    public void testGetUsersListSchema() {
        getRequestSpec()
                .when()
                .get("/users")
                .then()
                .spec(getResponseSpec())
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("schemas/user-list-schema.json"));
    }

    @Test(description = "Validate single user schema for GET /users/1")
    public void testGetSingleUserSchema() {
        getRequestSpec()
                .when()
                .get("/users/1")
                .then()
                .spec(getResponseSpec())
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("schemas/user-schema.json"));
    }

    @Test(description = "Validate create post schema for POST /posts")
    public void testCreatePostSchema() {
        String requestBody = "{\n" +
                "    \"title\": \"Test Post Title\",\n" +
                "    \"body\": \"This is a test post body content\",\n" +
                "    \"userId\": 1\n" +
                "}";

        getRequestSpec()
                .body(requestBody)
                .when()
                .post("/posts")
                .then()
                .spec(getResponseSpec())
                .statusCode(201)
                .body(matchesJsonSchemaInClasspath("schemas/create-user-schema.json"));
    }

    @Test(description = "Demo test that should fail - invalid schema validation", 
          expectedExceptions = AssertionError.class)
    public void testCreatePostSchemaInvalidDemo() {
        String requestBody = "{\n" +
                "    \"title\": \"Test Post Title\",\n" +
                "    \"body\": \"This is a test post body content\",\n" +
                "    \"userId\": 1\n" +
                "}";

        // This test will fail because the response doesn't contain the required "token" field
        // as specified in the invalid schema
        getRequestSpec()
                .body(requestBody)
                .when()
                .post("/posts")
                .then()
                .spec(getResponseSpec())
                .statusCode(201)
                .body(matchesJsonSchemaInClasspath("schemas/create-user-schema-invalid-demo.json"));
    }

    @Test(description = "Additional validation - check specific field values")
    public void testGetSingleUserWithFieldValidation() {
        getRequestSpec()
                .when()
                .get("/users/1")
                .then()
                .spec(getResponseSpec())
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("schemas/user-schema.json"))
                .body("id", equalTo(1))
                .body("name", equalTo("Leanne Graham"))
                .body("email", equalTo("Sincere@april.biz"));
    }
}