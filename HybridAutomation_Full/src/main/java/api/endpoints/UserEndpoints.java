package api.endpoints;

import api.helpers.RequestBuilder;
import api.models.User;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class UserEndpoints {
    public static Response listUsers() { return given().spec(RequestBuilder.getRequestSpec()).when().get("/users?page=2"); }
    public static Response singleUser(int id) { return given().spec(RequestBuilder.getRequestSpec()).when().get("/users/"+id); }
    public static Response createUser(User u) { return given().spec(RequestBuilder.getRequestSpec()).body(u).when().post("/users"); }
    public static Response updateUser(int id, User u) { return given().spec(RequestBuilder.getRequestSpec()).body(u).when().put("/users/"+id); }
    public static Response deleteUser(int id) { return given().spec(RequestBuilder.getRequestSpec()).when().delete("/users/"+id); }
}
