package tests;

import base.BaseTest;
import models.User;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class CreateUserTest extends BaseTest {

    @Test
    public void createUser() {

        User user = new User("Anurag", "QA Engineer");

        given()
                .header("Content-Type", "application/json")
                .body(user)
                .when()
                .post("/users")
                .then()
                .statusCode(201)
                .body("name", equalTo("Anurag"));
    }
}
