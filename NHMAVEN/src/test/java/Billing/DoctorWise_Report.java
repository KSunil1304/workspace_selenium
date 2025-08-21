package Billing;

//d
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class DoctorWise_Report {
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
		action.moveToElement(driver.findElement(By.id("admin-billing-tab"))).build().perform();
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("doctorWise_report"))).click().build().perform();
		Thread.sleep(1000);
		// clinic name
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/form/div/div/div[2]/span/span[1]/span/span[1]"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='NanoHealth-IP+OP']")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/form/div/div/div[5]/input")).click();
		Thread.sleep(5000);
		// download
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/form/div/div/div[5]/div/a/i")).click();
		Thread.sleep(1000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(1000);
		// removing the doctor consultation
		driver.findElement(
				By.xpath("/html/body/main/div/div[2]/div/form/div/div/div[1]/span/span[1]/span/ul/li[1]/span")).click();
		Thread.sleep(2000);

		// service
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/form/div/div/div[1]/span/span[1]/span/ul/li[2]/input")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Dietician Consultation']")).click();
		Thread.sleep(1000);
		// doc.name
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/form/div/div/div[3]/span/span[1]/span/span[1]"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Dr. NH Doctor']")).click();
		Thread.sleep(1000);
		// month
		driver.findElement(By.id("month")).click();
		Thread.sleep(1000);
		// selecting last month
		driver.findElement(By.xpath("/html/body/div[30]/div/div[2]/div[1]/div[1]/div/div[1]/input")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li//span[text()='May']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='1']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='Ok']")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/form/div/div/div[5]/input")).click();
		Thread.sleep(5000);
		// download
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/form/div/div/div[5]/div/a/i")).click();
		Thread.sleep(1000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(1000);

	}
}