package ReviseRestAssured;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import static io.restassured.RestAssured.*;

public class ValidateResponseHeaders {
	
	RequestSpecification res=RestAssured.given().baseUri("https://fakestoreapi.com/products");
	@Test
	public void validateReponseHeaders()
	{
		Response re=(Response)given()
				.spec(res)
				.when()
				.get()
				.then()
				.extract()
				.response();
		
		Headers h=re.getHeaders();
		
		for(Header h1:h)
		{
			System.out.println(h1.getName()+": "+h1.getValue());
		}
		
		Assert.assertEquals(re.getHeader("Content-Type"), "application/json; charset=utf-8");
	}

}
