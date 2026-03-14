package api.testcases;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.Routes;
import api.endpoints.userEndPoints;
import api.payload.user;
import io.restassured.response.Response;

public class userTest {

    Faker faker;
    user Userpayload;
    public static org.apache.logging.log4j.Logger logger;

    @BeforeClass
    public void generateTestData() {
        faker = new Faker();
        Userpayload = new user();

        // Generate fake user data
        Userpayload.setId(faker.idNumber().hashCode());

        // Clean username to avoid invalid characters
        String cleanUsername = faker.name().username().replaceAll("[^a-zA-Z0-9]", "");
        Userpayload.setUsername(cleanUsername);

        Userpayload.setFirstName(faker.name().firstName());
        Userpayload.setLastName(faker.name().lastName());
        Userpayload.setEmail(faker.internet().emailAddress());
        Userpayload.setPassword(faker.internet().password(5, 10));
        Userpayload.setPhone(faker.phoneNumber().cellPhone());

        System.out.println("Generated Test Data:");
        System.out.println("Username: " + Userpayload.getUsername());
        System.out.println("Email: " + Userpayload.getEmail());
        
        //Obtain logger
        logger=LogManager.getLogger("RestAssuredAutomationFramework");
        
    }

    // ---------------- CREATE USER ---------------- //
    @Test(priority = 0)
    public void testCreateUser() {
        System.out.println("========== TEST CREATE USER START ==========");
 
        Response response = userEndPoints.createUser(Userpayload);

        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(), 200);

        logger.info("Create User executed");
        System.out.println("Response Body:\n" + response.getBody().asPrettyString());
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("========== TEST CREATE USER END ==========\n");
    }

    // ---------------- GET USER ---------------- //
    @Test(priority = 1, dependsOnMethods = {"testCreateUser"})
    public void testGetUser() throws InterruptedException {
        System.out.println("========== TEST GET USER START ==========");

        // Build actual request URL
        String resolvedUrl = Routes.get_url.replace("{username}", this.Userpayload.getUsername());
        System.out.println("Request URL: " + resolvedUrl);

        // Wait for Petstore API to register user (optional but safer)
        Thread.sleep(2000);

        Response response = userEndPoints.GetUser(this.Userpayload.getUsername());
        response.then().log().all();

        Assert.assertEquals(response.getStatusCode(), 200, "User not found!");
        System.out.println("Response Body:\n" + response.getBody().asPrettyString());
        logger.info("Get User executed");
        System.out.println("========== TEST GET USER END ==========\n");
    }

    // ---------------- UPDATE USER ---------------- //
    @Test(priority = 2, dependsOnMethods = {"testCreateUser"})
    public void testUpdateUser() {
        System.out.println("========== TEST UPDATE USER START ==========");

        // Update user info
        Userpayload.setFirstName(faker.name().firstName());
        Userpayload.setLastName(faker.name().lastName());
        Userpayload.setEmail(faker.internet().emailAddress());

//        String resolvedUrl = Routes.put_url.replace("{username}", this.Userpayload.getUsername());
//        System.out.println("Request URL: " + resolvedUrl);

        Response response = userEndPoints.updateUser(Userpayload, this.Userpayload.getUsername());
        response.then().log().all();

        Assert.assertEquals(response.getStatusCode(), 200);
        System.out.println("Response Body:\n" + response.getBody().asPrettyString());
        logger.info("Update User executed");
        System.out.println("========== TEST UPDATE USER END ==========\n");
    }

    // ---------------- DELETE USER ---------------- //
    @Test(priority = 3, dependsOnMethods = {"testCreateUser"})
    public void testDeleteUser() { 
        System.out.println("========== TEST DELETE USER START ==========");

//        String resolvedUrl = Routes.delete_url.replace("{username}", this.Userpayload.getUsername());
//        System.out.println("Request URL: " + resolvedUrl);

        Response response = userEndPoints.deleteUser(this.Userpayload.getUsername());
        response.then().log().all();

        Assert.assertEquals(response.getStatusCode(), 200);
        System.out.println("Response Body:\n" + response.getBody().asPrettyString());
        logger.info("delete User executed");
        System.out.println("========== TEST DELETE USER END ==========\n");
    }
}
