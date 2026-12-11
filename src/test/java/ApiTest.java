
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class ApiTest {
    private static final String BASE = "https://jsonplaceholder.typicode.com";

    @Test
    public void getPost() {
        given().baseUri(BASE)
        .when().get("/posts/1")
        .then().statusCode(200)
            .body("id", equalTo(1))
            .body("title", not(emptyOrNullString()));
    }

    @Test
    public void createPost() {
        String body = "{\"title\":\"hello\",\"body\":\"world\",\"userId\":1}";
        given().baseUri(BASE)
            .header("Content-Type", "application/json")
            .body(body)
        .when().post("/posts")
        .then().statusCode(201)
            .body("title", equalTo("hello"))
            .body("id", notNullValue());
    }

    @Test
    public void postNotFound() {
        given().baseUri(BASE)
        .when().get("/posts/99999")
        .then().statusCode(404);
    }
}