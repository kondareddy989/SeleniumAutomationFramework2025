package test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BasicScript1 {

	public static void main(String[] args) {
		
	WebDriver driver = new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofMillis(500));
	driver.get("https://www.google.com/");
	String title = driver.getTitle();
	System.out.println("Titile is:"+title);
	WebElement searchbox = driver.findElement(By.name("q"));
	System.out.println(searchbox.getText());
	searchbox.sendKeys("Selenuim");
	
//	driver.quit();
	
	}

}
