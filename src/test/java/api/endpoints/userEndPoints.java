 package api.endpoints;
 
 import static io.restassured.RestAssured.given;

import api.payload.user;
import io.restassured.http.ContentType;
import io.restassured.response.Response;;
public class userEndPoints {
	//methods for api request
	
	public static Response createUser(user paylod)
	{
		Response response=given()
		.accept(ContentType.JSON)
		.contentType(ContentType.JSON)
		.body(paylod).log().uri()
		.when()
		.post(Routes.post_url); 
		return response;
		
	}
	
	public static Response GetUser(String userName)
	{
		Response response=given()
		.accept(ContentType.JSON)
		.pathParam("username", userName)
		.log().uri()
		.when()
		.get(Routes.get_url);
		return response;
		
	}
	public static Response updateUser(user paylod,String userName)
	{
		Response response=given()
		.accept(ContentType.JSON)
		.contentType(ContentType.JSON)
		.body(paylod)
		.pathParam("username", userName)
		.log().uri()
		.when()
		.put(Routes.put_url);
		return response;
		
	}
	
	public static Response deleteUser(String userName)
	{
		Response response=given()
		.accept(ContentType.JSON)
		.pathParam("username", userName)
		.log().uri()
		.when()
		.delete(Routes.delete_url);
		return response;
		
	}
	

}
