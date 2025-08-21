package Masterdata;

//done
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class Device_Management {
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
		// hover the mouse on Reports
		Actions action = new Actions(driver);
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("admin-reports"))).build().perform();
		action.moveToElement(driver.findElement(By.xpath("//a[text()='Master Data']"))).click().build().perform();
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[26]/a")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(1000);
		// selecting the device type
		driver.findElement(By.xpath(
				"/html/body/main/div/div[3]/div/div/div[2]/div/div[2]/form/div[1]/div[1]/div/div/span/span[1]/span"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='deviceTest']")).click();
		// entering the device id
		driver.findElement(By.id("device_master_device_id")).sendKeys("109371");
		// entering the device name
		driver.findElement(By.id("device_master_device_name")).sendKeys("Demo Device109371");
		// entering the UUID
		driver.findElement(By.id("device_master_uuid")).sendKeys("UUID0012");
		// entering the major
		driver.findElement(By.id("device_master_major")).sendKeys("demo maojor");
		// entering the minor
		driver.findElement(By.id("device_master_minor")).sendKeys("demo minor");
		// entering the rent p.day
		driver.findElement(By.id("device_master_rent_per_day")).sendKeys("2000");
		// entering the sale price
		driver.findElement(By.id("device_master_sale_price")).sendKeys("60000");
		// clicking on the save button
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div/div[2]/div/div[2]/form/div[4]/input[1]"))
				.click();
		Thread.sleep(3000);
		driver.close();
	}
}