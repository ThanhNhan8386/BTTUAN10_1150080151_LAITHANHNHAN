package base;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.testng.annotations.BeforeClass;

import static org.hamcrest.Matchers.lessThan;

public class ApiBaseTest {
    
    protected RequestSpecification requestSpec;
    protected ResponseSpecification responseSpec;
    
    @BeforeClass
    public void setUp() {
        // Cấu hình base URI - chuyển sang JSONPlaceholder vì ReqRes.in có vấn đề
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
        
        // Tạo RequestSpecification dùng chung
        requestSpec = new RequestSpecBuilder()
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                // Bỏ x-api-key vì ReqRes.in hiện tại không cần cho endpoint cơ bản
                .addFilter(new RequestLoggingFilter())  // Log request
                .addFilter(new ResponseLoggingFilter()) // Log response
                .build();
        
        // Tạo ResponseSpecification dùng chung
        responseSpec = new ResponseSpecBuilder()
                .expectResponseTime(lessThan(3000L)) // Response time < 3000ms
                .build();
    }
}