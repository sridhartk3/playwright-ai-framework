
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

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
    
    

    @Test
    public void postMatchesSchema() {
    	System.out.println(Thread.currentThread().getContextClassLoader()
    		    .getResource("./post-schema.json"));
        given().baseUri(BASE)
        .when().get("/posts/1")
        .then().statusCode(200)
            .body(matchesJsonSchemaInClasspath("./post-schema.json"));
    }

    @Test
    public void listHasExpectedShape() {
    	System.out.println(Thread.currentThread().getContextClassLoader()
    		    .getResource("schemas/post-schema.json"));
        given().baseUri(BASE)
        .when().get("/posts")
        .then().statusCode(200)
            .body("size()", equalTo(100))
            .body("userId", everyItem(notNullValue()))
            .time(lessThan(5000L));
    }

    @Test
    public void filterByUser() {
        given().baseUri(BASE).queryParam("userId", 1)
        .when().get("/posts")
        .then().statusCode(200)
            .body("userId", everyItem(equalTo(1)))
            .header("Content-Type", containsString("application/json"));
    }
    
}