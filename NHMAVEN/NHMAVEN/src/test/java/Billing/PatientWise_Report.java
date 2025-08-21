package Billing;

//d
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class PatientWise_Report {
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
		Actions action = new Actions(driver);
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("admin-billing-tab"))).build().perform();
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("revenue_report"))).click().build().perform();
		Thread.sleep(1000);
		// entering the patient id and searching
		driver.findElement(By.id("q_patient_master_ptnt_rgstrtn_id_cont")).sendKeys("RDAA1677059229574");
		Thread.sleep(1000);
		// selecting the date
		driver.findElement(By.id("from-date")).click();
		driver.findElement(By.xpath("//div[@class='selects-container']/div[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li/span[text()='October']")).click();
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//button[text()='1']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// to date
		driver.findElement(By.id("to-date")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//td[contains(@class,'is-today')])[1]/button")).click();
		Thread.sleep(1000);
		// clicking on the search
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/form/div/div[3]/div[1]/input")).click();
		Thread.sleep(2000);
		// clicking on the download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(3000);
		// clicking on the reset button
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(1000);

		// searching through name
		driver.findElement(By.id("q_patient_master_frst_nm_cont")).sendKeys("test");
		Thread.sleep(1000);
		// selecting the date
		driver.findElement(By.id("from-date")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//button[text()='1']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// to date
		driver.findElement(By.id("to-date")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		WebElement button = driver.findElement(By.xpath("(//td[contains(@class,'is-today')])[2]/button"));
		button.click();
		Thread.sleep(1000);
		// clicking on the search
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/form/div/div[3]/div[1]/input")).click();
		Thread.sleep(1000);
		// clicking on the download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(2000);
		// clicking on the reset button
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(3000);
		// service
		driver.findElement(
				By.xpath("/html/body/main/div/div[2]/div/form/div/div[1]/div[6]/span/span[1]/span/ul/li/input"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Pharmacy']")).click();
		Thread.sleep(1000);
		// from date
		driver.findElement(By.id("from-date")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//div[@class='selects-container']/div)[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li/span[text()='October']")).click(); // 2020
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//button[text()='1']")).click(); // 01
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// to date
		driver.findElement(By.id("to-date")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//button[text()='1'])[2]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// search
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/form/div/div[3]/div[1]/input")).click();
		Thread.sleep(2000);
		// download
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/form/div/div[3]/div[2]/a/i")).click();
		Thread.sleep(1000);
		// reset
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/form/div/div[3]/div[1]/a")).click();
		Thread.sleep(2000);
		driver.navigate().refresh();

		// searching through category & service
		driver.findElement(
				By.xpath("/html/body/main/div/div[2]/div/form/div/div[1]/div[5]/span/span[1]/span/ul/li/input"))
				.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(
				By.xpath("/html/body/main/div/div[2]/div/form/div/div[1]/div[5]/span/span[1]/span/ul/li/input"))
				.sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(
				By.xpath("/html/body/main/div/div[2]/div/form/div/div[1]/div[6]/span/span[1]/span/ul/li/input"))
				.sendKeys("doctor" + Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// selecting the date
		driver.findElement(By.id("from-date")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//button[text()='1']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// to date
		driver.findElement(By.id("to-date")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//td[contains(@class,'is-today')])[2]/button")).click();
		Thread.sleep(1000);
		// clicking on the search
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/form/div/div[3]/div[1]/input")).click();
		Thread.sleep(1000);
		// clicking on the download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(2000);
		// clicking on the reset button
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(3000);
		driver.quit();
	}
}
