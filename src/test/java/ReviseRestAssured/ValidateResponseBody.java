package ReviseRestAssured;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.matcher.ResponseAwareMatcher;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import net.bytebuddy.implementation.bytecode.assign.Assigner.EqualTypesOnly;

public class ValidateResponseBody {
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


