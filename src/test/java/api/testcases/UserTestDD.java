package api.testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.userEndPoints;
import api.payload.user;
import api.utilities.DataProviders;
import io.restassured.response.Response;

public class UserTestDD {
	  @Test(priority = 0,dataProvider = "AllData",dataProviderClass = DataProviders.class)
	    public void testCreateUser(String UserId,String UserName,String First_Name,String Last_Name,String Email_,String Password_,String Phone_) {
		  System.out.println("========== Setting Pre req ===============");
		  user Userpayload=new user();
		  System.out.println(UserId);
		  Userpayload.setId(Integer.parseInt(UserId));
		  Userpayload.setUsername(UserName);

	        Userpayload.setFirstName(First_Name);
	        Userpayload.setLastName(Last_Name);
	        Userpayload.setEmail(Email_);
	        Userpayload.setPassword(Password_);
	        Userpayload.setPhone(Phone_);

	        System.out.println("Generated Test Data:");
	        System.out.println("Username: " + Userpayload.getUsername());
	        System.out.println("Email: " + Userpayload.getEmail());
		  
		  
		  
		  
	        System.out.println("========== TEST CREATE USER START ==========");
	 
	        Response response = userEndPoints.createUser(Userpayload);

	        response.then().log().all();
	        Assert.assertEquals(response.getStatusCode(), 200);

	        System.out.println("Response Body:\n" + response.getBody().asPrettyString());
	        System.out.println("Status Code: " + response.getStatusCode());
	        System.out.println("========== TEST CREATE USER END ==========\n");
	    }

}
