package tests;

import base.BaseTest;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class CreateBooking extends BaseTest {

    @Test
    public void createBooking() {

        String payload = """
            {
              "firstname": "Anurag",
              "lastname": "Singh",
              "totalprice": 500,
              "depositpaid": true,
              "bookingdates": {
                "checkin": "2025-01-01",
                "checkout": "2025-01-10"
              },
              "additionalneeds": "Breakfast"
            }
            """;

        given()
                .header("Content-Type", "application/json")
                .body(payload)
                .when()
                .post("/booking")
                .then()
                .statusCode(200);
    }
}
