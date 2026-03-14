package ReviseRestAssured;

import org.testng.Assert;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ValidateHttpResponseStatusLine {
	
	RequestSpecification res=RestAssured.given().baseUri("https://fakestoreapi.com/products");
	
	@Test
	public void  verifyResponseStatusLine()
	{
		
		Response re=(Response) given()
				.spec(res)
				.when()
				.get()
				.then()
				.extract().response();
		
		String r=re.getStatusLine();
		System.out.println(r);
		Assert.assertEquals("HTTP/1.1 200 OK",re.getStatusLine());
		
	}

}
