package Billing;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Billing_TestNG {
	WebDriver driver;
	JavascriptExecutor js;

	@Test(enabled = false)
	public void Dialyreport() throws Exception {
		// hover the mouse on Reports
		Actions action = new Actions(driver);
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("admin-billing-tab"))).click().build().perform();
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("daywise_report"))).click().build().perform();
		Thread.sleep(1000);
		// selecting the clinic name
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//li[text()='NanoHealth_OPD'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// selecting the date
//		driver.findElement(By.id("from-date")).click();
//		driver.findElement(By.xpath("//div[@class='selects-container']/div[1]")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("//li/span[text()='January']")).click();

		driver.findElement(By.id("from-date")).click();
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//button[text()='1']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// to date
		driver.findElement(By.id("to-date")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//td[@class='is-today'])[2]")).click();
		Thread.sleep(1000);
		// clicking on the search button
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(3000);
		// selecting the clinic name
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//li[text()='NanoHealth_OPD'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the specialization
		driver.findElement(By.xpath("(//span[@class='selection'])[2]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// selecting the fam.medicine
		driver.findElement(By.xpath("(//li[text()='Internal Medicine'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// selecting the date
		driver.findElement(By.id("from-date")).click();
		driver.findElement(By.xpath("//div[@class='selects-container']/div[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li/span[text()='January']")).click();
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//button[text()='1']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// to date
		driver.findElement(By.id("to-date")).click();
		Thread.sleep(1000);
		WebElement tdy = driver.findElement(By.xpath("(//td[@class='is-today'])[1]"));
		tdy.click();
		Thread.sleep(1000);
		// clicking on the search button
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(3000);
		// clicking on the reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(3000);
		// clicking on the doctor
		driver.findElement(By.xpath("(//span[@class='selection'])[3]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//li[text()='NanoHealth_OPD'])[1]")).click();
		Thread.sleep(1000);
		// selecting the date
		driver.findElement(By.id("from-date")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//button[text()='1']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// to date
		driver.findElement(By.id("to-date")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//td[@class='is-today'])[2]")).click();

		// WebElement today =
		// driver.findElement(By.xpath("(//td[@class='is-today'])[2]"));
		// JavascriptExecutor js = (JavascriptExecutor) driver;
		// js.executeScript("arguments[0].click();", today);

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the search button
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(3000);
		// clicking on the reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);

		// clicking on the receipts
		WebElement receipts = driver.findElement(By.xpath("//label[text()='Receipts']"));
		receipts.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//li[text()='NanoHealth_OPD'])[1]")).click();
		Thread.sleep(1000);
		// from-date
		driver.findElement(By.id("from-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='1']")).click();
		Thread.sleep(1000);
		// to-date
		driver.findElement(By.id("to-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[2]")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(2000);
		// clicking on the receipts
		WebElement receipts1 = driver.findElement(By.xpath("//label[text()='Receipts']"));
		receipts1.click();
		Thread.sleep(1000);
		// download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(2000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);
		// clicking on the receipts
		WebElement receipts3 = driver.findElement(By.xpath("//label[text()='Receipts']"));
		receipts3.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//span[@class='selection'])[3]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//li[text()='NanoHealth_OPD'])[1]")).click();
		Thread.sleep(1000);
		// from-date
		driver.findElement(By.id("from-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='1']")).click();
		Thread.sleep(1000);
		// to-date
		driver.findElement(By.id("to-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[2]")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(2000);
		// clicking on the receipts
		WebElement receipts4 = driver.findElement(By.xpath("//label[text()='Receipts']"));
		receipts4.click();
		Thread.sleep(1000);
		// download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(2000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);

	}

	@Test(priority = 0)
	public void Patientwisereport() throws Exception {

		// hover the mouse on Reports
		Actions action = new Actions(driver);
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("admin-billing-tab"))).click().build().perform();
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("revenue_report"))).click().build().perform();
		Thread.sleep(1000);
		// searching through name
		driver.findElement(By.id("q_patient_master_frst_nm_cont")).sendKeys("cucum");
		Thread.sleep(1000);
		// selecting the date
		driver.findElement(By.id("from-date")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//button[text()='1']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// to date
		driver.findElement(By.id("to-date")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//td[@class='is-today'])[2]")).click();
		Thread.sleep(1000);
		// clicking on the search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(1000);
		// clicking on the download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(2000);
		// clicking on the reset button
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(3000);
		// service
		driver.findElement(By.xpath("(//label[text()='Service'])[1]/following-sibling::span[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Pharmacy']")).click();
		Thread.sleep(1000);
		// from date
		driver.findElement(By.id("from-date")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		driver.findElement(By.xpath("(//div[@class='selects-container']/div)[1]")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		driver.findElement(By.xpath("//li/span[text()='January']")).click(); // 2020
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//button[text()='1']")).click(); // 01
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// to date
		driver.findElement(By.id("to-date")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//td[@class='is-today'])[2]/button")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(2000);
		// download
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/form/div/div[3]/div[2]/a/i")).click();
		Thread.sleep(1000);
		// reset
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/form/div/div[3]/div[1]/a")).click();
		Thread.sleep(2000);
		driver.navigate().refresh();

		// searching through category & service
		driver.findElement(By.xpath("(//label[text()='Service'])[1]/following-sibling::span[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[contains(text(),'Doctor Consultation')])[1]")).click();
		Thread.sleep(2000);
//		driver.findElement(
//				By.xpath("/html/body/main/div/div[2]/div/form/div/div[1]/div[5]/span/span[1]/span/ul/li/input"))
//				.sendKeys(Keys.ENTER);
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		driver.findElement(
//				By.xpath("/html/body/main/div/div[2]/div/form/div/div[1]/div[6]/span/span[1]/span/ul/li/input"))
//				.sendKeys("doctor" + Keys.ENTER);
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// selecting the date
		driver.findElement(By.id("from-date")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//button[text()='1']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// to date
		driver.findElement(By.id("to-date")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//td[@class='is-today'])[2]/button")).click();
		Thread.sleep(1000);
		// clicking on the search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(3000);
		// clicking on the appointment id
		driver.findElement(By.xpath("(//a[@class='btn-loader show_apmnts show-highlight'])[1]")).click();
		Thread.sleep(3000);
		// closing the popup
		driver.findElement(By.xpath("(//div[@id='modalApmntShow'])[1]/div[1]/div[1]/span/i[1]")).click();
		Thread.sleep(3000);
		// clicking on the reset button
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(3000);
	}

	@Test(enabled = false)
	public void Monthlyreport() throws Exception {

		Thread.sleep(1000);
		// hover the mouse on Reports
		Actions action1 = new Actions(driver);
		Thread.sleep(1000);
		action1.moveToElement(driver.findElement(By.id("admin-billing-tab"))).click().build().perform();
		Thread.sleep(1000);
		action1.moveToElement(driver.findElement(By.id("monthwise_report"))).click().build().perform();
		Thread.sleep(1000);
		// selecting the clinic name
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/center/form/div[2]/div/div[1]/span/span[1]/span/span[1]")).click();
		// selecting the clinic name
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//li[text()='NanoHealth_OPD'])[1]")).click();
		// clicking on the search button
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(3000);
		// clicking on the download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(2000);
		// clicking on the reset btn
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(3000);

		// specialization
		driver.findElement(By.xpath("(//span[@class='selection'])[2]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//li[text()='Cardiology'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// selecting the date
		driver.findElement(By.id("from-date")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//button[text()='1']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// to date
		driver.findElement(By.id("to-date")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//td[@class='is-today'])[2]/button")).click();
		Thread.sleep(1000);
		// clicking on search
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/center/form/div[2]/div/div[6]/input")).click();
		Thread.sleep(1000);
		// clicking on the download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(2000);
		// clicking on the reset btn
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(3000);

		// clinic name
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//li[text()='NanoHealth_OPD'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// doctor name
		driver.findElement(By.xpath("(//span[@class='selection'])[3]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='NH']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// selecting the date
		driver.findElement(By.id("from-date")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//button[text()='1']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// to date
		driver.findElement(By.id("to-date")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//td[@class='is-today'])[2]/button")).click();
		Thread.sleep(1000);
		// clicking on search
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/center/form/div[2]/div/div[6]/input")).click();
		Thread.sleep(2000);
		// clicking on the download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(2000);
		// clicking on the reset btn
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(3000);

		// clicking on the receipts
		WebElement receipts = driver.findElement(By.xpath("//label[text()='Receipts']"));
		receipts.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//li[text()='NanoHealth_OPD'])[1]")).click();
		Thread.sleep(1000);
		// from-date
		driver.findElement(By.id("from-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='1']")).click();
		Thread.sleep(1000);
		// to-date
		driver.findElement(By.id("to-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[2]/button")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(2000);
		// clicking on the receipts
		WebElement receipts1 = driver.findElement(By.xpath("//label[text()='Receipts']"));
		receipts1.click();
		Thread.sleep(1000);
		// download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(2000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);
		// clicking on the receipts
		WebElement receipts3 = driver.findElement(By.xpath("//label[text()='Receipts']"));
		receipts3.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//span[@class='selection'])[3]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//li[text()='NanoHealth_OPD'])[1]")).click();
		Thread.sleep(1000);
		// from-date
		driver.findElement(By.id("from-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='1']")).click();
		Thread.sleep(1000);
		// to-date
		driver.findElement(By.id("to-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[2]/button")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(2000);
		// clicking on the receipts
		WebElement receipts4 = driver.findElement(By.xpath("//label[text()='Receipts']"));
		receipts4.click();
		Thread.sleep(1000);
		// download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(2000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);

	}

	@Test(priority = 1)
	public void Doctorwisereport() throws Exception {

		// hover the mouse on Reports
		Actions action = new Actions(driver);
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("admin-billing-tab"))).click().build().perform();
		Thread.sleep(3000);
		action.moveToElement(driver.findElement(By.id("doctorWise_report"))).click().build().perform();
		Thread.sleep(10000);
		// doctor name
		driver.findElement(By.xpath("(//label[text()='Clinic Name'])[1]/preceding-sibling::span")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='NanoHealth_OPD'])[1]")).click();
		Thread.sleep(1000);
		// selecting doctor name
		driver.findElement(By.xpath("(//label[text()='Doctor Name'])[1]/preceding-sibling::span")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='Dr. Doctor One'])[1]")).click();
		Thread.sleep(3000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(1000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(7000);
		// removing the doctor consultation
		driver.findElement(
				By.xpath("/html/body/main/div/div[2]/div/form/div/div/div[1]/span/span[1]/span/ul/li[1]/span")).click();
		Thread.sleep(2000);

		// service
		driver.findElement(By.xpath("(//li[text()='Pharmacy'])[1]")).click();
		Thread.sleep(1000);
		// month
		driver.findElement(By.id("month")).click();
		Thread.sleep(1000);
		// selecting last month
		driver.findElement(By.xpath("(//button[@class='month-prev'])[1]")).click();
		Thread.sleep(1000);
//		driver.findElement(By.xpath("//li//span[text()='January']")).click();
//		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='1']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='Ok']")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(7000);
		try {
			driver.findElement(By.xpath("//i[text()='file_download']")).click();

		} catch (Exception e) {
			// TODO: handle exception
		}
		Thread.sleep(3000);
//		// reset
//		driver.findElement(By.xpath("//a[text()='Reset']")).click();
//		Thread.sleep(10000);

	}

	@Test(priority = 2)
	public void Dueamountreport() throws Exception {

		Thread.sleep(1000);
		// hover the mouse on Reports
		Actions action3 = new Actions(driver);
		Thread.sleep(1000);
		action3.moveToElement(driver.findElement(By.id("admin-billing-tab"))).click().build().perform();
		Thread.sleep(1000);
		action3.moveToElement(driver.findElement(By.id("dueAmount_report"))).click().build().perform();
		Thread.sleep(1000);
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
		driver.findElement(By.xpath("(//td[@class='is-today'])[2]/button")).click();
		Thread.sleep(1000);
		// clicking on the search button
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(3000);
		// clicking on the pending amount
		driver.findElement(By.xpath("(//tr[@role='row'])[2]/td[9]/a[1]")).click();
		Thread.sleep(3000);
		Actions action31 = new Actions(driver);
		Thread.sleep(1000);
		action31.moveToElement(driver.findElement(By.id("admin-billing-tab"))).click().build().perform();
		Thread.sleep(1000);
		action31.moveToElement(driver.findElement(By.id("dueAmount_report"))).click().build().perform();
		Thread.sleep(1000);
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
		driver.findElement(By.xpath("(//td[@class='is-today'])[2]/button")).click();
		Thread.sleep(1000);
		// clicking on the search button
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the invoice id
		driver.findElement(By.xpath("(//tr[@role='row'])[2]/td[3]/a[1]")).click();
		Thread.sleep(3000);
//		// reset
//		driver.findElement(By.xpath("//a[text()='Reset']")).click();
//		Thread.sleep(2000);
		Actions action311 = new Actions(driver);
		Thread.sleep(1000);
		action311.moveToElement(driver.findElement(By.id("admin-billing-tab"))).click().build().perform();
		Thread.sleep(1000);
		action311.moveToElement(driver.findElement(By.id("dueAmount_report"))).click().build().perform();
		Thread.sleep(1000);
		// name & service
		driver.findElement(By.id("q_patient_master_frst_nm_cont")).sendKeys("test");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// service
		driver.findElement(By.xpath("(//label[text()='Service'])[1]/following-sibling::span[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//li[contains(text(),'Lab')])")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// from date
		driver.findElement(By.id("from-date")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//button[text()='1']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// to date
		driver.findElement(By.id("to-date")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//td[@class='is-today'])[2]/button")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the search button
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(2000);
		// clicking on the download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(2000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);
	}

	@Test(priority = 3)
	public void IPReport() throws Exception {
		// clicking on the brand logo
		driver.findElement(By.xpath("(//a[@class='brand-logo'])[1]/img[1]")).click();
		Thread.sleep(3000);
		// selecting CDP
		// selecting the NanoHealth CDP
		driver.findElement(By.xpath("(//a[text()='nanohealthplan'])[1]")).click();
		Thread.sleep(3000);
		// selecting ip hospital
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[4]/div/div/div/div[2]")).click();
		Thread.sleep(3000);
		// hover the mouse on Reports
		Actions action4 = new Actions(driver);
		Thread.sleep(1000);
		action4.moveToElement(driver.findElement(By.id("admin-billing-tab"))).click().build().perform();
		Thread.sleep(1000);
		action4.moveToElement(driver.findElement(By.cssSelector("a#ip_report"))).click().build().perform();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//label[text()='Type'])[1]/following-sibling::span[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='Admission'])[1]")).click();
		Thread.sleep(1000);
		// from-date
		driver.findElement(By.cssSelector("input#from-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='1'])[1]")).click();
		Thread.sleep(1000);
		// to-date
		driver.findElement(By.cssSelector("input#to-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[2]")).click();
		Thread.sleep(2000);
		// search
		WebDriverWait search = new WebDriverWait(driver, Duration.ofSeconds(30));
		search.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("(//input[@value='Search'])[1]"))))
				.click();
		Thread.sleep(3000);
		// download
		WebDriverWait download = new WebDriverWait(driver, Duration.ofSeconds(30));
		download.until(ExpectedConditions
				.visibilityOf(driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[1]/i[1]")))).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
		Thread.sleep(2000);

		driver.findElement(By.cssSelector("input#q_frst_nm_cont")).sendKeys("Cucum");
		Thread.sleep(2000);
		// from-date
		driver.findElement(By.cssSelector("input#from-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='1'])[1]")).click();
		Thread.sleep(1000);
		// to-date
		driver.findElement(By.cssSelector("input#to-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[2]")).click();
		Thread.sleep(2000);
		// search
		WebDriverWait search1 = new WebDriverWait(driver, Duration.ofSeconds(30));
		search1.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("(//input[@value='Search'])[1]"))))
				.click();
		Thread.sleep(3000);
//		// download
//		WebDriverWait download1 = new WebDriverWait(driver, Duration.ofSeconds(30));
//		download1.until(ExpectedConditions
//				.visibilityOf(driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[1]/i[1]")))).click();
//		Thread.sleep(3000);
		// clicking on the ip no
		driver.findElement(By.xpath("(//table[@id='example'])[1]/tbody/tr[1]/td[2]/a[1]")).click();
		Thread.sleep(3000);
		// qr-code
		driver.findElement(By.xpath("(//div[@id='ip_forms_modal'])[1]/div/div[1]/a/img[1]")).click();
		Thread.sleep(2000);
		// closing ip form popup
		driver.findElement(By.xpath("(//div[@id='ip_forms_modal'])[1]/div/div[1]/span/i[1]")).click();
		Thread.sleep(3000);
		// clicking on the ip invoiceid
		driver.findElement(By.xpath("(//tr[@role='row'])[2]/td[11]/a[1]")).click();
		Thread.sleep(3000);
		driver.navigate().back();
		Thread.sleep(2000);
		driver.navigate().refresh();
		Thread.sleep(2000);
		// reset
		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
		Thread.sleep(2000);

		driver.findElement(By.xpath("(//label[text()='Type'])[1]/following-sibling::span[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='Discharge'])[1]")).click();
		Thread.sleep(1000);
		// from-date
		driver.findElement(By.cssSelector("input#from-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='1'])[1]")).click();
		Thread.sleep(1000);
		// to-date
		driver.findElement(By.cssSelector("input#to-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[2]")).click();
		Thread.sleep(2000);
		// search
		WebDriverWait search2 = new WebDriverWait(driver, Duration.ofSeconds(30));
		search2.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("(//input[@value='Search'])[1]"))))
				.click();
		Thread.sleep(3000);
		// download
		WebDriverWait download2 = new WebDriverWait(driver, Duration.ofSeconds(30));
		download2.until(ExpectedConditions
				.visibilityOf(driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[1]/i[1]")))).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
		Thread.sleep(2000);

		driver.findElement(By.cssSelector("input#q_frst_nm_cont")).sendKeys("Cucum");
		Thread.sleep(2000);
		// from-date
		driver.findElement(By.cssSelector("input#from-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='1'])[1]")).click();
		Thread.sleep(1000);
		// to-date
		driver.findElement(By.cssSelector("input#to-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[2]")).click();
		Thread.sleep(2000);
		// search
		WebDriverWait search3 = new WebDriverWait(driver, Duration.ofSeconds(30));
		search3.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("(//input[@value='Search'])[1]"))))
				.click();
		Thread.sleep(3000);
		// download
		WebDriverWait download4 = new WebDriverWait(driver, Duration.ofSeconds(30));
		download4.until(ExpectedConditions
				.visibilityOf(driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[1]/i[1]")))).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
		Thread.sleep(2000);
		// clicking on the brand logo
		driver.findElement(By.xpath("(//a[@class='brand-logo'])[1]/img[1]")).click();
		Thread.sleep(3000);
		// selecting CDP
		// selecting the NanoHealth CDP
		driver.findElement(By.xpath("(//a[text()='nanohealthplan'])[1]")).click();
		Thread.sleep(3000);
		// selecting OP hospital
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[3]/div/div/div/div[2]")).click();
		Thread.sleep(3000);
	}

	@Test(priority = 3)
	public void OPReport() throws Exception {
		// hover the mouse on Reports
		Actions action4 = new Actions(driver);
		Thread.sleep(1000);
		action4.moveToElement(driver.findElement(By.id("admin-billing-tab"))).click().build().perform();
		Thread.sleep(1000);
		action4.moveToElement(driver.findElement(By.cssSelector("a#op_report"))).click().build().perform();
		Thread.sleep(2000);
		// from-date
		driver.findElement(By.cssSelector("input#from-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='1'])[1]")).click();
		Thread.sleep(1000);
		// to-date
		driver.findElement(By.cssSelector("input#to-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[2]")).click();
		Thread.sleep(2000);
		// search
		WebDriverWait search = new WebDriverWait(driver, Duration.ofSeconds(30));
		search.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("(//input[@value='Search'])[1]"))))
				.click();
		Thread.sleep(3000);
		// download
		WebDriverWait download = new WebDriverWait(driver, Duration.ofSeconds(30));
		download.until(
				ExpectedConditions.visibilityOf(driver.findElement(By.xpath("(//a[@data-tooltip='Download'])/i[1]"))))
				.click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
		Thread.sleep(3000);

		driver.findElement(By.cssSelector("input#q_frst_nm_cont")).sendKeys("Cucum");
		Thread.sleep(2000);
		// fromdate
		driver.findElement(By.cssSelector("input#from-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='1'])[1]")).click();
		Thread.sleep(1000);
		// search
		WebDriverWait search1 = new WebDriverWait(driver, Duration.ofSeconds(30));
		search1.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("(//input[@value='Search'])[1]"))))
				.click();
		Thread.sleep(3000);
		// download
		WebDriverWait download1 = new WebDriverWait(driver, Duration.ofSeconds(30));
		download1.until(
				ExpectedConditions.visibilityOf(driver.findElement(By.xpath("(//a[@data-tooltip='Download'])/i[1]"))))
				.click();
		Thread.sleep(3000);
		// clicking on the op no
		driver.findElement(By.xpath("(//table[@id='example'])[1]/tbody/tr[1]/td[2]/a[1]")).click();
		Thread.sleep(3000);
		// print-invoice
		driver.findElement(By.xpath("(//a[@data-tooltip='Print Invoice'])[1]/img[1]")).click();
		Thread.sleep(2000);
		// clicking on the appoinment id
		driver.findElement(By.xpath("(//a[@class='btn-loader show_apmnts show-highlight'])[1]")).click();
		Thread.sleep(3000);
		// closing popup
		driver.findElement(By.xpath("(//div[@id='modalApmntShow'])[1]/div[1]/div/span/i[1]")).click();
		Thread.sleep(3000);
		// clicking on the op no
		driver.findElement(By.xpath("(//table[@id='example'])[1]/tbody/tr[1]/td[2]/a[1]")).click();
		Thread.sleep(3000);
		// clicking on the invoice id
		driver.findElement(By.xpath(
				"(//table[@class='table nh_table striped responsive-table'])[1]/tbody[1]/tr[1]/td[7]/a[1]/img[1]"))
				.click();
		Thread.sleep(3000);

		driver.navigate().back();
		Thread.sleep(2000);
		driver.navigate().refresh();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input#q_frst_nm_cont")).sendKeys("Cucum");
		Thread.sleep(2000);
		// fromdate
		driver.findElement(By.cssSelector("input#from-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='1'])[1]")).click();
		Thread.sleep(1000);
		// search
		WebDriverWait search11 = new WebDriverWait(driver, Duration.ofSeconds(30));
		search11.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("(//input[@value='Search'])[1]"))))
				.click();
		Thread.sleep(3000);
		// clicking on the due amount
		driver.findElement(By.xpath("(//span[contains(text(), '₹')])[1]")).click();
		Thread.sleep(3000);
		// clicking on the pending amount
		driver.findElement(By.xpath("(//div[@id='due-modal'])[1]/div[1]/div[2]/div[1]/a[1]")).click();
		Thread.sleep(3000);
		driver.navigate().back();
		Thread.sleep(2000);
		// closing the due amount modal popup
		driver.findElement(By.xpath("(//div[@id='due-modal'])[1]/div[1]/div[1]/span/i[1]")).click();
		Thread.sleep(3000);

	}

	@Test(priority = 4)
	public void Deletedinvoicereport() throws Exception {
		// hover the mouse on Reports
		Actions action4 = new Actions(driver);
		Thread.sleep(1000);
		action4.moveToElement(driver.findElement(By.id("admin-billing-tab"))).click().build().perform();
		Thread.sleep(1000);
		action4.moveToElement(driver.findElement(By.cssSelector("a#archivedInvoice_report"))).click().build().perform();
		Thread.sleep(1000);
		// from-date
		driver.findElement(By.cssSelector("input#from-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[@class='month-prev'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='1'])[1]")).click();
		Thread.sleep(1000);
		// to-date
		driver.findElement(By.cssSelector("input#to-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[2]")).click();
		Thread.sleep(2000);
		// search
		WebDriverWait search = new WebDriverWait(driver, Duration.ofSeconds(30));
		search.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("(//input[@value='Search'])[1]"))))
				.click();
		// driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the invoice id
		driver.findElement(By.xpath("(//a[contains(text(),'OP-')])[1]")).click();
		Thread.sleep(3000);
		driver.navigate().back();
		Thread.sleep(2000);
		// reset
		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
		Thread.sleep(3000);

		driver.findElement(By.cssSelector("input#q_sale_order_header_patient_master_frst_nm_cont")).sendKeys("Cucum");
		Thread.sleep(2000);
		// search
		WebDriverWait search1 = new WebDriverWait(driver, Duration.ofSeconds(30));
		search1.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("(//input[@value='Search'])[1]"))))
				.click();
		// driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
		Thread.sleep(3000);
	}

	@Test(priority = 5)
	public void GSTreport() throws Exception {
		// hover the mouse on Reports
		Actions action4 = new Actions(driver);
		Thread.sleep(1000);
		action4.moveToElement(driver.findElement(By.id("admin-billing-tab"))).click().build().perform();
		Thread.sleep(1000);
		action4.moveToElement(driver.findElement(By.cssSelector("a#gstInvoice_report"))).click().build().perform();
		Thread.sleep(3000);
		// from-date
		driver.findElement(By.cssSelector("input#from-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[@class='month-prev'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='1'])[1]")).click();
		Thread.sleep(1000);
		// to-date
		driver.findElement(By.cssSelector("input#to-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[2]")).click();
		Thread.sleep(2000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(5000);
		// download
		driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[1]/i[1]")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
		Thread.sleep(3000);
		// removing - NanoHealth_OPD
		driver.findElement(By.xpath("(//span[text()='×'])[1]")).click();
		Thread.sleep(2000);
		// selecting - NanoHealth_IPD
		driver.findElement(By.xpath("(//li[text()='NanoHealth_IPD'])[1]")).click();
		Thread.sleep(2000);
		// from-date
		driver.findElement(By.cssSelector("input#from-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='1'])[1]")).click();
		Thread.sleep(1000);
		// to-date
		driver.findElement(By.cssSelector("input#to-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[2]")).click();
		Thread.sleep(2000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(5000);
		// download
		driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[1]/i[1]")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
		Thread.sleep(3000);
	}

	@Test(priority = 6)
	public void Discountreport() throws Exception {
		// hover the mouse on Reports
		Actions action4 = new Actions(driver);
		Thread.sleep(1000);
		action4.moveToElement(driver.findElement(By.id("admin-billing-tab"))).click().build().perform();
		Thread.sleep(1000);
		action4.moveToElement(driver.findElement(By.cssSelector("a#discount_report"))).click().build().perform();
		Thread.sleep(1000);
		// fromdate
		driver.findElement(By.cssSelector("input#from-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[@class='month-prev'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='1'])[1]")).click();
		Thread.sleep(1000);
		// todate
		driver.findElement(By.cssSelector("input#to-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[2]")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// download
		driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[1]/i[1]")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
		Thread.sleep(2000);
		// searching with name
		driver.findElement(By.cssSelector("input#q_patient_master_frst_nm_cont")).sendKeys("Cucum");
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// mosue hover on patients name
		Actions name = new Actions(driver);
		name.moveToElement(driver.findElement(By.xpath("(//td[@class='patient_card'])[1]/div/a[1]"))).build().perform();
		Thread.sleep(2000);
		// clicking on the apt id
		driver.findElement(By.xpath("(//table[@id='example'])[1]/tbody/tr[1]/td[4]/a[1]")).click();
		Thread.sleep(2000);
		// closing
		driver.findElement(By.xpath("(//div[@id='modalApmntShow'])[1]/div[1]//span/i[1]")).click();
		Thread.sleep(2000);
		// mouse hover on amount
		Actions amt = new Actions(driver);
		amt.moveToElement(driver.findElement(By.xpath("(//table[@id='example'])[1]/tbody/tr[1]/td[8]/div[1]"))).build()
				.perform();
		Thread.sleep(2000);
		// clicking on the invoice id
		driver.findElement(By.xpath("(//a[contains(text(),'OP-')])[1]")).click();
		Thread.sleep(3000);
		driver.navigate().back();
		Thread.sleep(2000);
	}

	@Test(enabled = false)
	public void Insurance() throws Exception {
		// hover the mouse on Reports
		Actions action4 = new Actions(driver);
		Thread.sleep(1000);
		action4.moveToElement(driver.findElement(By.id("admin-billing-tab"))).click().build().perform();
		Thread.sleep(1000);
		action4.moveToElement(driver.findElement(By.cssSelector("a#insuranceClaim_report"))).click().build().perform();
		Thread.sleep(1000);
		// fromdate
		driver.findElement(By.cssSelector("input#from-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='1'])[1]")).click();
		Thread.sleep(1000);
		// todate
		driver.findElement(By.cssSelector("input#to-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[2]")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
//		// clicking on the registration
//		driver.findElement(By.xpath("(//a[text()=' Registration'])[1]")).click();
//		Thread.sleep(3000);
//		driver.navigate().to("https://customer.nanohealthplan.com/insurance_claim_details");
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("(//a[text()='Settle'])[1]")).click();
//		Thread.sleep(2000);
//		driver.findElement(By.cssSelector("input#settled_date")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.cssSelector("input#settled_amt")).sendKeys("10");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
//		driver.findElement(By.cssSelector("input#received_amt")).sendKeys("10");
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("(//span[@class='selection'])[3]")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("(//li[text()='Bank Transaction(RTGS/NEFT)'])[1]")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.cssSelector("input#txn_id")).sendKeys("123456");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
//		driver.findElement(By.cssSelector("input#deductions")).sendKeys("10");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
//		driver.findElement(By.cssSelector("input#tds")).sendKeys("10");
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("(//input[@value='Submit'])[1]")).click();
//		Thread.sleep(2000);
		// reset
		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
		Thread.sleep(2000);

		// searching with name
		driver.findElement(By.cssSelector("input#q_sale_order_header_patient_master_frst_nm_cont")).sendKeys("Cucum");
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(2000);
		// reset
		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
		Thread.sleep(2000);
//		//mouse hover on the pat name
//		Actions patname = new Actions(driver);
//		patname.moveToElement(driver.findElement(By.xpath("(//table[@id='example'])[1]/tbody[1]/tr[1]/td[3]/div[1]"))).build().perform();
//		Thread.sleep(2000);
//		//clicking on the op num
//		driver.findElement(By.xpath("(//table[@id='example'])[1]/tbody[1]/tr[1]/td[2]/a[1]")).click();
//		Thread.sleep(2000);
	}

	@Test(priority = 7)
	public void Refundreport() throws Exception {

		// hover the mouse on Reports
		Actions action4 = new Actions(driver);
		Thread.sleep(1000);
		action4.moveToElement(driver.findElement(By.id("admin-billing-tab"))).click().build().perform();
		Thread.sleep(1000);
		for (int i = 0; i <= 4; i++) {
			driver.findElement(By.cssSelector("a#discount_report")).sendKeys(Keys.DOWN);
			Thread.sleep(1000);
		}
		action4.moveToElement(driver.findElement(By.id("refund_report"))).click().build().perform();
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("from-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[@class='month-prev'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='1']")).click();
		Thread.sleep(1000);
		// to date
		driver.findElement(By.id("to-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[2]/button")).click();
		Thread.sleep(2000);
		// clicking on the search btn
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(5000);
		// clicking on the apt id
		driver.findElement(By.xpath("(//a[@class='btn-loader show_apmnts show-highlight'])[1]")).click();
		Thread.sleep(3000);
		// closing popup
		driver.findElement(By.xpath("(//div[@id='modalApmntShow'])[1]/div[1]/div[1]/span/i[1]")).click();
		Thread.sleep(2000);
		// clicking on the invoiceid
		driver.findElement(By.xpath("(//a[contains(text(),'OP-')])[1]")).click();
		Thread.sleep(3000);
		driver.navigate().back();
		Thread.sleep(2000);
		// clicking on the download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(3000);
		// clicking on the receipt id
		driver.findElement(By.xpath("(//a[contains(text(),'R-')])[1]")).click();
		Thread.sleep(2000);
//		driver.findElement(By.xpath("//a[text()='Reset']")).click();
//		Thread.sleep(2000);

	}

	@Test(priority = 7)
	public void Promocodetracking() throws Exception {

		// hover the mouse on Reports
		Actions action4 = new Actions(driver);
		Thread.sleep(1000);
		action4.moveToElement(driver.findElement(By.id("admin-billing-tab"))).click().build().perform();
		Thread.sleep(1000);
		for (int i = 0; i <= 4; i++) {
			driver.findElement(By.cssSelector("a#discount_report")).sendKeys(Keys.DOWN);
			Thread.sleep(1000);
		}
		action4.moveToElement(driver.findElement(By.id("promo_code_tracking-headers"))).click().build().perform();
		Thread.sleep(1000);
		// clicking on the program
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='NanoHealth Program1'])[1]")).click();
		Thread.sleep(1000);
		// selecting the date
		driver.findElement(By.id("q_applied_date_gteq")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//button[text()='1'][1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// to date
		driver.findElement(By.id("q_applied_date_lteq")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//td[@class='is-today'])[2]/button")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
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
		driver.findElement(By.xpath("//button[text()='1'][1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// to date
		driver.findElement(By.id("q_applied_date_lteq")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//td[@class='is-today'])[2]/button")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(1000);
		// download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(2000);
		// clicking on the reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);
	}

	@Test(enabled = false)
	public void Insuranceclaims() throws Exception {

		Thread.sleep(1000);
		// hover the mouse on Reports
		Actions action = new Actions(driver);
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("admin-billing-tab"))).click().build().perform();
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("insClaims_report"))).click().build().perform();
		Thread.sleep(1000);
		// patient name
		driver.findElement(By.id("q_patient_master_frst_nm_or_patient_master_lst_nm_eq")).sendKeys("sneha");
		Thread.sleep(2000);
		// search
		driver.findElement(By.xpath("//input[@value='Search']")).click();
		Thread.sleep(3000);
		// invoice
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div/table/tbody/tr/td[8]/a[1]/img")).click();
		Thread.sleep(3000);
		String parentwindow = driver.getWindowHandle();
		// health insurance claim sheet
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div/table/tbody/tr/td[8]/a[2]/img")).click();
		Thread.sleep(3000);
		Set<String> childwindow = driver.getWindowHandles();
		for (String handle : childwindow) {
			if (!childwindow.equals(parentwindow)) {
				driver.switchTo().window(parentwindow);
			}
		}
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/form/div/div/div[6]/a")).click();
		Thread.sleep(3000);
		driver.close();
	}

	@BeforeClass
	public void login() throws Exception {
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "\\driver\\chromedriver133.exe");
		ChromeOptions co = new ChromeOptions();
		co.addArguments("--remote-allow-origins=*");
		driver = new ChromeDriver(co);
		driver.get("https://customer.nanohealthplan.com/users/sign_in");
		// driver.get("https://nhtestserver.ap-south-1.elasticbeanstalk.com/users/sign_in");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("user_login")).sendKeys("Sunilk@nh.com");
		driver.findElement(By.id("user_password")).sendKeys("Chakra@1");
		driver.findElement(By.name("commit")).click();
		Thread.sleep(1000);
		// selecting the NanoHealth CDP
		driver.findElement(By.xpath("(//a[text()='nanohealthplan'])[1]")).click();
		Thread.sleep(3000);
		// selecting Role clicking on Clinic manager Role
		driver.findElement(By.xpath("//*[@id=\"account-selection\"]/div/div[2]/a[3]/div/div/div/div[2]")).click();
		Thread.sleep(1000);
	}

	@AfterClass
	public void close() {
		driver.close();
	}
}