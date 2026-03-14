package testng;

import org.testng.annotations.Test;

public class testdepency {

	 @Test
	    public void Login() {
	        System.out.println("Login method");
	    }

	    @Test(dependsOnMethods = {"Login"})
	    public void Order() {
	        System.out.println("Order Method");
	    }

	    @Test(dependsOnMethods = {"Order"})
	    public void checkout() {
	        System.out.println("Checkout method");
	    }
}
