package ReviseRestAssured;

import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class AuthorizationInRestAssured {

    @Test
    public void loginAndGetToken() {

        Response response =
            given()
                .baseUri("https://fakestoreapi.com")
                .basePath("/auth/login")
                .contentType(ContentType.JSON)
                .body("{\n" +
                      "  \"username\": \"mor_2314\",\n" +
                      "  \"password\": \"83r5^_\"\n" +
                      "}")
            .when()
                .post()
            .then()
                .statusCode(201)
                .log().all()
                .extract().response();

        String token = response.jsonPath().getString("token");
        System.out.println("TOKEN: " + token);
    }
}
