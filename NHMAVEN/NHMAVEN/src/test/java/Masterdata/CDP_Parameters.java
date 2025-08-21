package Masterdata;

//done
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class CDP_Parameters {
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
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.xpath("//a[text()='Master Data']"))).click().build().perform();
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[1]/div[3]/a")).click();
		Thread.sleep(1000);
		// clicking on the add new program icon
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/form/div/div/div[4]/a/i")).click();
		Thread.sleep(1000);
		// clicking on the parameter
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[1]/span/span[1]/span"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Aadhar card']")).click();
		Thread.sleep(1000);
		// entering the value
		driver.findElement(By.id("care_delivery_program_parameter_detail_parameter_value")).sendKeys("demo value");
		Thread.sleep(1000);
		// clicking on the service type
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[3]/span/span[1]/span"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Package']")).click();
		Thread.sleep(1000);
		// entering the string input
		driver.findElement(By.id("care_delivery_program_parameter_detail_str_val")).sendKeys("Demo Input");
		Thread.sleep(1000);
		// entering the normal input
		driver.findElement(By.id("care_delivery_program_parameter_detail_int_val")).sendKeys("5");
		Thread.sleep(1000);
		// selecting the date
		driver.findElement(By.id("care_delivery_program_parameter_detail_date_val")).sendKeys("20-01-2023");
		Thread.sleep(1000);
		// save
		driver.findElement(By.xpath("//input[@value='Save']")).click();
		Thread.sleep(1000);
		// reset
		// driver.findElement(By.id("btnClear")).click();
		Thread.sleep(3000);
		driver.close();

	}
}