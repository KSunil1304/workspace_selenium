package Masterdata;

//donee-
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class Promo_code {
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
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[18]/a")).click();
		Thread.sleep(1000);
		// clicking on the add new icon +
		driver.findElement(By.xpath("//i[text()='add']")).click();
		// entering the promo code
		driver.findElement(By.id("promo_code_master_promo_code")).sendKeys("Sss19"); // change name & change dates path
																						// end date
		Thread.sleep(1000);
		// selecting the start date -
		driver.findElement(By.id("promo_code_master_start_date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='1']")).click();
		Thread.sleep(1000);
		// selecting the end date
		driver.findElement(By.id("promo_code_master_end_date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='30'])[2]")).click();
		Thread.sleep(1000);
		// selecting the program
		driver.findElement(By.xpath(
				"/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[5]/div/div/div/div[1]/div/div/span/span[1]/span/ul/li/input"))
				.click();
		driver.findElement(By.xpath(
				"/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[5]/div/div/div/div[1]/div/div/span/span[1]/span/ul/li/input"))
				.sendKeys(Keys.DOWN);
		driver.findElement(By.xpath(
				"/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[5]/div/div/div/div[1]/div/div/span/span[1]/span/ul/li/input"))
				.sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		// selecting the status master
		driver.findElement(By.xpath(
				"/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[5]/div/div/div/div[2]/div/div/span/span[1]/span/ul/li/input"))
				.click();
		driver.findElement(By.xpath(
				"/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[5]/div/div/div/div[2]/div/div/span/span[1]/span/ul/li/input"))
				.sendKeys(Keys.DOWN);
		driver.findElement(By.xpath(
				"/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[5]/div/div/div/div[2]/div/div/span/span[1]/span/ul/li/input"))
				.sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		// selecting the pharmacy
		driver.findElement(By.xpath(
				"/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[5]/div/div/div/div[3]/div/div/span/span[1]/span/ul/li/input"))
				.click();
		driver.findElement(By.xpath(
				"/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[5]/div/div/div/div[3]/div/div/span/span[1]/span/ul/li/input"))
				.sendKeys(Keys.DOWN);
		driver.findElement(By.xpath(
				"/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[5]/div/div/div/div[3]/div/div/span/span[1]/span/ul/li/input"))
				.sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		// entering the logic
		driver.findElement(By.className("custom_logic")).sendKeys("Demo Logic");
		Thread.sleep(1000);
		// entering the discount
		driver.findElement(By.id("promo_code_master_promo_code_service_details_attributes_0_discount")).clear();
		driver.findElement(By.className("discount")).sendKeys("5");
		Thread.sleep(1000);
		// entering the flat discount
		// driver.findElement(By.className("amount")).sendKeys("5");
		// Thread.sleep(1000);
		// entering the max discount
		// driver.findElement(By.className("max_disc_amt")).sendKeys("8");
		// Thread.sleep(1000);
		// entering the max utilization
		// driver.findElement(By.className("max_utilisation")).sendKeys("5");
		// Thread.sleep(1000);
		// clicking on the checkbox-family
		WebElement fam = driver.findElement(By.xpath("//label[text()='Family?']"));
		Thread.sleep(1000);
		fam.click();
		// clicking on the save button
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[2]/input[1]")).click();
		Thread.sleep(5000);
		driver.close();
	}
}
