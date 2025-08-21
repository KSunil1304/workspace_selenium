package Billing;

//d
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class DueAmount_Report {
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
		Thread.sleep(1000);
		// hover the mouse on Reports
		Actions action3 = new Actions(driver);
		Thread.sleep(1000);
		action3.moveToElement(driver.findElement(By.id("admin-billing-tab"))).build().perform();
		Thread.sleep(1000);
		action3.moveToElement(driver.findElement(By.id("dueAmount_report"))).click().build().perform();
		Thread.sleep(1000);
		// entering the pat.id
		driver.findElement(By.id("q_patient_master_ptnt_rgstrtn_id_cont")).sendKeys("RDAA1677059229574");
		Thread.sleep(1000);
		// from date
		driver.findElement(By.id("from-date")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//button[text()='1']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// to date
		driver.findElement(By.id("to-date")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//td[contains(@class,'is-today')])[2]/button")).click();
		Thread.sleep(1000);
		// clicking on the search button
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(2000);
		// clicking on the download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(2000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);

		// name
		driver.findElement(By.id("q_patient_master_frst_nm_cont")).sendKeys("cucum");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// from date
		driver.findElement(By.id("from-date")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//button[text()='1']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// to date
		driver.findElement(By.id("to-date")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//td[contains(@class,'is-today')])[2]/button")).click();
		Thread.sleep(1000);
		// clicking on the search button
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(2000);
		// clicking on the download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(2000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);

		// name & service
		driver.findElement(By.id("q_patient_master_frst_nm_cont")).sendKeys("test");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// service
		driver.findElement(
				By.xpath("/html/body/main/div/div[2]/div/form/div/div/div[4]/span/span[1]/span/ul/li/input ")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='Dietician Consultation']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// from date
		driver.findElement(By.id("from-date")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//button[text()='1']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// to date
		driver.findElement(By.id("to-date")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//td[contains(@class,'is-today')])[2]/button")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the search button
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(2000);
		// clicking on the download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(2000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);
		driver.quit();

	}
}