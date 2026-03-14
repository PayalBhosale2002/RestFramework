package ReviseRestAssured;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

public class Deserilization_JsonRespose {
	RequestSpecification res=RestAssured.given().baseUri("https://fakestoreapi.com/products");
	@Test
	public void validateReponseHeaders()
	{
given()
				.spec(res)
				.when()
				.get()
				.then()
				 .body("[0].id", equalTo(1))
				.log()
				.all();
}
	
}



