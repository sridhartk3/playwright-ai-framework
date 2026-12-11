import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.*;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class AuthApiTest {
    private RequestSpecification spec;

    @BeforeClass
    public void setUp() {
        spec = new RequestSpecBuilder()
            .setBaseUri("https://httpbin.org")
            .setContentType(ContentType.JSON)
            .addHeader("Accept", "application/json")
            .build();
    }

    @Test
    public void basicAuthValid() {
        given().spec(spec).auth().basic("user", "pass")
        .when().get("/basic-auth/user/pass")
        .then().statusCode(200)
            .body("authenticated", equalTo(true));
    }

    @Test
    public void basicAuthInvalid() {
        given().spec(spec).auth().basic("user", "wrong")
        .when().get("/basic-auth/user/pass")
        .then().statusCode(401);
    }

    @Test
    public void bearerToken() {
        given().spec(spec).auth().oauth2("my-token")
        .when().get("/bearer")
        .then().statusCode(200)
            .body("token", equalTo("my-token"));
    }

    @Test
    public void customHeaderIsSent() {
        given().spec(spec).header("X-Test-Id", "123")
        .when().get("/headers")
        .then().statusCode(200)
            .body("headers.'X-Test-Id'", equalTo("123"));
    }
}