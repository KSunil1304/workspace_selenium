package Masterdata;

//done-chnge details
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class Demand_programs {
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
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[2]/a")).click();
		Thread.sleep(1000);
		// clicking on the add new program icon
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(1000);
		// entering the new program name
		driver.findElement(By.id("program_master_program_name")).sendKeys("Program899");
		Thread.sleep(1000);
		// selecting the category
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[2]/span/span[1]/span"))
				.click();
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[2]/span/span[1]/span"))
				.sendKeys(Keys.DOWN);
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[2]/span/span[1]/span"))
				.sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		// entering the program company
		driver.findElement(By.id("program_master_program_comp")).sendKeys("Demo Company899");
		Thread.sleep(1000);
		// entering the program owner
		driver.findElement(By.id("program_master_program_owner")).sendKeys("Pro User6");
		Thread.sleep(1000);
		// entering the description
		driver.findElement(By.id("program_master_desc")).sendKeys("demo program description.");
		Thread.sleep(1000);
		// entering the end date ...
		driver.findElement(By.id("program_master_end_at")).click();
		Thread.sleep(1000);
		// 19
		driver.findElement(By.xpath("//button[text()='28']")).click();
		// selecting the location
		driver.findElement(
				By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[8]/span/span[1]/span/ul/li/input"))
				.click();
		driver.findElement(
				By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[8]/span/span[1]/span/ul/li/input"))
				.sendKeys(Keys.DOWN);
		driver.findElement(
				By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[8]/span/span[1]/span/ul/li/input"))
				.sendKeys(Keys.ENTER);
		// selecting the form masters
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[9]/span/span[1]/span"))
				.click();
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[9]/span/span[1]/span"))
				.sendKeys(Keys.DOWN);
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[9]/span/span[1]/span"))
				.sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		// uploading img
		driver.findElement(By.id("logo_url")).sendKeys("C:\\Users\\admin\\Downloads\\logourl.jpg");
		Thread.sleep(2000);
		// save
		driver.findElement(By.xpath("//input[@value='Save']")).click();
		Thread.sleep(2000);
		// driver.close();
	}
}