package ReviseRestAssured;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Testt {
	@Test
	public void test1() {
		System.out.println("First Test");
	}

	@Test
	public void test2() {
		System.out.println("Second Test");
		Assert.assertEquals("Hi","hiii");
	}

}
