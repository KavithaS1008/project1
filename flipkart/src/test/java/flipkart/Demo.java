package flipkart;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo {
@SuppressWarnings("unchecked")
public static void main(String[] args) throws AWTException, InterruptedException {
	System.setProperty("webdriver.chrome.driver", "C:\\Users\\Kavitha S\\eclipse-workspace\\selenium\\Test sel\\Resource\\chromedriver.exe");
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.flipkart.com/");
	Thread.sleep(2000);
	driver.findElement(By.name("q")).sendKeys("realme 5g mobile");
	Robot kk = new Robot();
	kk.keyPress(KeyEvent.VK_ENTER);
	kk.keyRelease(KeyEvent.VK_ENTER);
	Thread.sleep(2000);
	List<WebElement> mobileNames = driver.findElements(By.xpath("//div[contains(@class,'RG5Slk')]"));
	List<WebElement> prize = driver.findElements(By.xpath("//div[contains(@class,'hZ3P6w DeU9vF')]"));
	Thread.sleep(2000);
	int count= Math.min(mobileNames.size(),prize.size());
    for (int i = 0; i < count; i++) {
    	System.out.println(mobileNames.get(i).getText()+ prize.get(i).getText());
    	Thread.sleep(20000);
   	while(driver.findElements(By.xpath("//a/span[text()='Next']")).size()>0) {
  		Thread.sleep(20000);
    	driver.findElement(By.xpath("//a/span[text()='Next']")).click();
    	 	break;
    	 		
    	 	}
    	 	
    }	
		
	}
    }

	


 


