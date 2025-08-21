package Masterdata;

//wip - madhu sir.[charge code & save btn error]
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class Charge_masters {
	public static void main(String[] args) throws Exception {
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "\\driver\\chromedriver120.exe");
		ChromeOptions co = new ChromeOptions();
		co.addArguments("--remote-allow-origins=*");
		WebDriver driver = new ChromeDriver(co);
		driver.get("https://customer.nanohealthplan.com/users/sign_in");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("user_login")).sendKeys("sunilcm@gmail.com");
		driver.findElement(By.id("user_password")).sendKeys("Demo@1234");
		driver.findElement(By.name("commit")).click();
		Thread.sleep(1000);
		// selecting Role clicking on Clinic manager Role
		driver.findElement(By.xpath("//*[@id=\"account-selection\"]/div/div[2]/a[1]/div/div/div/div[2]")).click();
		Thread.sleep(1000);
		// hover the mouse on Reports
		Actions action = new Actions(driver);
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("admin-reports"))).build().perform();
		action.moveToElement(driver.findElement(By.xpath("//a[text()='Master Data']"))).click().build().perform();
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[13]/a")).click();
		Thread.sleep(1000);
		// clicking on the add new charge code detail
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/form/div/div/a/i")).click();
		Thread.sleep(1000);
		// selecting the service type
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[1]/span/span[1]/span"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[1]/span/span[1]/span"))
				.sendKeys(Keys.DOWN);
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[1]/span/span[1]/span"))
				.sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		// selecting the service detail
		driver.findElement(By.xpath("//li[text()='Covid19 Basic']")).click();
		Thread.sleep(1000);
		// entering the hospital service name
		driver.findElement(By.id("hospital_surgery_mapping_master_alias")).sendKeys("service");
		Thread.sleep(1000);
		// entering the charge code
		driver.findElement(By.id("hospital_surgery_mapping_master_charge_code_master_id")).sendKeys("100");
		Thread.sleep(1000);
		// selecting the room type
		driver.findElement(By.xpath(
				"/html/body/main/div/div[3]/div/div[2]/form/div[2]/div/div/div/div[1]/span/span[1]/span/span[1]"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Single Room']")).click();
		Thread.sleep(1000);
		// selecting the department
		driver.findElement(By.xpath(
				"/html/body/main/div/div[3]/div/div[2]/form/div[2]/div/div/div/div[2]/span/span[1]/span/span[1]"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Emergency']")).click();
		Thread.sleep(1000);
		// selecting the payment mode
		driver.findElement(By.xpath(
				"/html/body/main/div/div[3]/div/div[2]/form/div[2]/div/div/div/div[3]/span/span[1]/span/span[1]"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Self']")).click();
		Thread.sleep(1000);
		// entering the price
		driver.findElement(
				By.id("hospital_surgery_mapping_master_ip_charge_configuration_details_attributes_0_final_price"))
				.sendKeys("25000");
		// clicking on the save button
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[4]/input")).click();
		// driver.close();

	}
}