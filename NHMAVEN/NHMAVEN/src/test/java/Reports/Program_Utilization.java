package Reports;

//wip
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class Program_Utilization {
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
		driver.findElement(By.xpath("//*[@id=\"account-selection\"]/div/div[2]/a[9]/div/div/div/div[2]")).click();
		Thread.sleep(3000);
		// hover the mouse on Reports
		Actions action = new Actions(driver);
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("admin-reports"))).build().perform();
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("admin-pckgUtilisation"))).click().build().perform();
		Thread.sleep(1000);
		// selecting the programe name
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div[1]/form/div/div/div[1]/span/span[1]/span")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='Health diet'])[1]")).click();
		Thread.sleep(1000);
		// selecting the from due date
		driver.findElement(By.id("q_schedule_date_time_gteq")).click();
		Thread.sleep(1000);
		// clicking on the month
		driver.findElement(By.xpath("(//div[@class='selects-container'])[1]/div[1]/input")).click();
		Thread.sleep(1000);
		// selecting month- october
		driver.findElement(By.xpath("//li/span[text()='October']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='1']")).click();
		Thread.sleep(1000);
		// selecting the status
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div[1]/form/div/div/div[4]/span/span[1]/span/span[1]"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='All']")).click();
		Thread.sleep(1000);
		// clicking on the search button
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div[1]/form/div/div/div[5]/input")).click();
		Thread.sleep(8000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);

		// selecting the programe name
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div[1]/form/div/div/div[1]/span/span[1]/span")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Diabetes Prevention Program']")).click();
		Thread.sleep(1000);
		// selecting the from due date
		driver.findElement(By.id("q_schedule_date_time_gteq")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='1']")).click();
		Thread.sleep(1000);
		// selecting the status
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div[1]/form/div/div/div[4]/span/span[1]/span/span[1]"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Done']")).click();
		Thread.sleep(1000);
		// clicking on the search button
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div[1]/form/div/div/div[5]/input")).click();
		Thread.sleep(8000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(3000);
		driver.quit();
	}
}