package ReviseRestAssured;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.specification.QueryableRequestSpecification;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.SpecificationQuerier;

public class RetriveQuerySpecificationDetails {
	@Test
	public void gett()
	{
		
	RequestSpecification re=(RequestSpecification) RestAssured.given().baseUri("https://reqres.in/api/users/1").queryParam("page","2");
	QueryableRequestSpecification q=SpecificationQuerier.query(re);
	System.out.println("query para:"+q.getQueryParams());
	
	
	
	}
	

}
