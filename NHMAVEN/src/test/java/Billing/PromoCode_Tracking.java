package Billing;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class PromoCode_Tracking {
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
		Thread.sleep(1000);
		// hover the mouse on Reports
		Actions action4 = new Actions(driver);
		Thread.sleep(1000);
		action4.moveToElement(driver.findElement(By.id("admin-billing-tab"))).build().perform();
		Thread.sleep(1000);
		action4.moveToElement(driver.findElement(By.id("promo_code_tracking-headers"))).click().build().perform();
		Thread.sleep(1000);
		// clicking on the program
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='NanoHealth-HYD'])[1]")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(1000);
		// download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(2000);
		// clicking on the reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);

		// selecting the date
		driver.findElement(By.id("q_applied_date_gteq")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//button[text()='1']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// to date
		driver.findElement(By.id("q_applied_date_lteq")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//td[contains(@class,'is-today')])[2]/button")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(1000);
		// download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(2000);
		// clicking on the reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);

		// searching through name
		driver.findElement(By.id("q_patient_master_frst_nm_cont")).sendKeys("test");
		Thread.sleep(1000);
		// program
		driver.findElement(
				By.xpath("/html/body/main/div/div[2]/div/div[1]/form/div[1]/div[3]/span/span[1]/span/ul/li/input"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='NanoHealth-HYD']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// selecting the date
		driver.findElement(By.id("q_applied_date_gteq")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//button[text()='1']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// to date
		driver.findElement(By.id("q_applied_date_lteq")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//td[contains(@class,'is-today')])[2]/button")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// promocode selection
		driver.findElement(By.xpath("(//span[@class='selection'])[2]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='All']")).click();
		// archieve
		driver.findElement(By.xpath("(//span[@class='selection'])[3]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='No']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// active
		driver.findElement(By.xpath("(//span[@class='selection'])[4]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='Yes']")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(1000);
		// download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(2000);
		// clicking on the reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(5000);
		// promo code search
		driver.findElement(
				By.xpath("/html/body/main/div/div[2]/div/div[1]/form/div[2]/div[1]/span/span[1]/span/ul/li/input"))
				.sendKeys("87900");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// selecting the date
		driver.findElement(By.id("q_applied_date_gteq")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//button[text()='1']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// to date
		driver.findElement(By.id("q_applied_date_lteq")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//td[contains(@class,'is-today')])[2]/button")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// search
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(2000);
		// download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(2000);
		// clicking on the reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);

	}
}