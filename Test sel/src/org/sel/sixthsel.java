package org.sel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class sixthsel {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Kavitha S\\eclipse-workspace\\selenium\\Test sel\\Resource\\chromedriver.exe");
		WebDriver RN = new ChromeDriver();
		RN.manage().window().maximize();
		Thread.sleep(2000);
		RN.get("https://www.primevideo.com/offers/nonprimehomepage/ref=dvm_pds_amz_in_as_s_gm_28_mkw_p452-kw30-cr548111-c?mrntrk=go_cmp-6636914552_adg-84577172528_ad-766487322411_kwd-308511887188_dev-c_ext-");
		Thread.sleep(2000);
		WebElement Primevedio = RN.findElement(By.xpath("(//a[text()='Sign in to join Prime' or  @type='button'])[1]"));
		Primevedio.click();
	}

}
