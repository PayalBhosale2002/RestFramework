package Selenium_Revision;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class PrintAllLinksOnAWebPage {
	
	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.amazon.in/");
		
		List<WebElement> links = driver.findElements(By.tagName("a"));

		System.out.println("Total links: " + links.size());

		for (WebElement e : links) {
		    String text = e.getText();
		    String url = e.getAttribute("href");

		    if (url != null && !url.isEmpty()) {
		        System.out.println("Text: " + text + " | URL: " + url);
		    }
		}

		driver.quit();
	}

}
