package org.sel;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.*;

public class secsel {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.edge.driver", "C:\\Users\\Kavitha S\\eclipse-workspace\\selenium\\Test sel\\Resource\\msedgedriver.exe");
		WebDriver Driver = new EdgeDriver();
		Driver.manage().window().maximize();
		Thread.sleep(2000);
		Driver.get("https://www.facebook.com/login.php/");
		Thread.sleep(2000);
		WebElement Userid = Driver.findElement(By.cssSelector("input#email"));
		Userid.sendKeys("Kavitha@gamail");
		WebElement Pass = Driver.findElement(By.cssSelector("input[type=\"password\"]"));
		Pass.sendKeys("12345");
		WebElement login = Driver.findElement(By.cssSelector("button.inputext[id=\"loginbutton\")"));
		login.click();
		
		
	}

}
