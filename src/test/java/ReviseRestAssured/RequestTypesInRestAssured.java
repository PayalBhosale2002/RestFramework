package ReviseRestAssured;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class RequestTypesInRestAssured {

    // Common RequestSpecification
    RequestSpecification spec = given()
            .baseUri("https://fakestoreapi.com/products")
            .header("Content-Type", "application/json"); // always specify JSON for POST

    int id;
    // ----------------- GET Request -----------------
    @Test
    public void getUsersShortWay() {
        spec
            .when()
                .get()
            .then()
                .statusCode(200);
    }

    // ----------------- POST Request -----------------
    @Test
    public void PostReq() {

        // Step 1: Create payload inside test
    	Map<String, Object> payload = new HashMap<>();
    	payload.put("title", "My Test Product");
    	payload.put("price", 12.99);                   // number
    	payload.put("description", "Test description");
    	payload.put("image", "https://i.pravatar.cc"); // valid image URL
    	payload.put("category", "electronics");        // valid category


        // Step 2: Send POST request using the common RequestSpecification
        Response rr=given()
            .spec(spec)          // attach common config
            .body(payload)       // attach payload
        .when()
            .post()              // POST request to baseUri
        .then()
            .statusCode(201)     // 200 or 201 depending on API
            .log().all()
            .extract().response();// print response
        
   id=rr.jsonPath().getInt("id");
        System.out.println(id);
        Assert.assertEquals(rr.getStatusCode(), 201);
        
    }
    
    @Test(dependsOnMethods = {"PostReq"})
    public void putMethod()
    {
    	  // Step 1: Create payload inside test
    	Map<String, Object> payload = new HashMap<>();
    	payload.put("title", "My Test1 Product");
    	payload.put("price", 12.99);                   // number
    	payload.put("description", "Test description");
    	payload.put("image", "https://i.pravatar.cc"); // valid image URL
    	payload.put("category", "electronics");        // valid category


        // Step 2: Send POST request using the common RequestSpecification
        Response rr=given()
            .spec(spec)          // attach common config
            .body(payload)       // attach payload
        .when()
            .put("/{id}",id)
        // POST request to baseUri
        .then()
            .statusCode(200)     // 200 or 201 depending on API
            .log().all()
            .extract().response();// print response
        
   
        Assert.assertEquals(rr.getStatusCode(), 200);
        
    	
    }
    
    @Test(dependsOnMethods = {"PostReq","putMethod"})
    public void DeleteMethod()
    {
    	


        // Step 2: Send POST request using the common RequestSpecification
    given()
            .spec(spec)          // attach common config
             // attach payload
        .when()
          .delete("/{id}",id)
        // POST request to baseUri
  ;
           
           // print response
        
   
       
        
    	
    }
}
