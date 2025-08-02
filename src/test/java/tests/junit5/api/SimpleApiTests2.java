package tests.junit5.api;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasSize;

public class SimpleApiTests2 {

    @Test
    public void getAllUsersTest() {
        given().get("https://jsonplaceholder.typicode.com/users")
                .then()
                .log().all()
                .statusCode(200);
    }

    @Test
    public void getSingleUserTest() {
        int userId = 2;
        given().pathParam("userId", userId)
                .get("https://jsonplaceholder.typicode.com/users/{userId}")
                .then()
                .body("id", equalTo(userId))
                .log().all()
                .statusCode(200);
    }

    @Test
    public void getAllUsersWithLimitTest(){
        int limitSize = 5;
        given().queryParam("userId", limitSize)
                .get("https://jsonplaceholder.typicode.com/posts")
                .then().log().all()
                .body("", hasSize(limitSize));
    }

}
