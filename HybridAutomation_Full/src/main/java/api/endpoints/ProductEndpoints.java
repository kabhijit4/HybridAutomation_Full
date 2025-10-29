package api.endpoints;

import api.helpers.RequestBuilder;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class ProductEndpoints {
    public static Response listPosts() { return given().spec(RequestBuilder.getRequestSpec()).when().get("/posts"); }
    public static Response singlePost(int id) { return given().spec(RequestBuilder.getRequestSpec()).when().get("/posts/"+id); }
    public static Response createPost(String body) { return given().spec(RequestBuilder.getRequestSpec()).body(body).when().post("/posts"); }
}
