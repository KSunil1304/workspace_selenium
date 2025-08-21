package Reports;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.PageLoadStrategy;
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

public class Reports_TestNG {
	WebDriver driver;

	@Test(priority = 0)
	public void Formsreport() throws Exception {
		Thread.sleep(1000);
		// hover the mouse on Reports
		Actions action = new Actions(driver);
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("admin-reports"))).click().build().perform();
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("forms_report"))).click().build().perform();
		Thread.sleep(1000);
		// selecting the program and clicking on the search button
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='NanoHealth Program1'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
//		// reset
//		driver.findElement(By.xpath("//a[text()='Reset']")).click();
//		Thread.sleep(2000);
//		// selecting the program,selecting the Form and clicking on the search button
//		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("(//li[text()='NanoHealth Program1'])[1]")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("(//span[@class='selection'])[2]")).click();
//		Thread.sleep(1000);
//		// selected form = registration
//		driver.findElement(By.xpath("(//li[text()='Base OP Prescription'])[1]")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
//		Thread.sleep(5000);

		// clicking on the count number
		driver.findElement(By.xpath("(//table[@id='example'])[1]/tbody/tr[1]/td[4]/a[1]")).click();
		Thread.sleep(5000);
		// clicking on the download button
		driver.findElement(By.xpath("(//div[@id='patientHistoryModal'])[1]/div[1]/div[1]/span[1]/a/i[1]")).click();
		Thread.sleep(3000);
		// closing the popup
		driver.findElement(By.xpath("(//div[@id='patientHistoryModal'])[1]/div[1]/div[1]/span[2]/i[1]")).click();
		Thread.sleep(3000);

		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);
		// selecting the program,selecting the date and clicking on the search button
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='NanoHealth Program1'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("from-date")).click();
		Thread.sleep(1000);
		// date
		driver.findElement(By.xpath("//button[text()='1']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(10000);
		// clicking on the reset button
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(1000);
		// clicking on the user dropdown
		driver.findElement(By.xpath("(//span[@class='selection'])[3]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//li[text()='New'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the reset button
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(3000);
		// clicking on the user dropdown
		driver.findElement(By.xpath("(//span[@class='selection'])[3]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//li[text()='Existing'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the reset button
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(1000);
	}

	@Test(priority = 1)
	public void Pharmacy() throws Exception {
		// hover the mouse on Reports
		// DAILY REPORT
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.id("admin-reports"))).click().build().perform();
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("brand-sale-list"))).build().perform();
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("phrmcy_daywise_report"))).click().build().perform();
		Thread.sleep(1000);
		// selecting the pharmacy
		driver.findElement(By.xpath("(//label[text()='Pharmacy'])[1]/following-sibling::span[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='Test Pharmacy'])[1]")).click();
		Thread.sleep(1000);
		// selecting the from and to dates
		driver.findElement(By.cssSelector("input#from-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='1'])[1]")).click();
		Thread.sleep(1000);
//		//todate
//		driver.findElement(By.cssSelector("input#to-date")).click();
//		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// Downloading the report
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(3000);
		// clicking on the bookings radio button
		WebElement bookings = driver.findElement(By.xpath("(//label[text()='Bookings'])[1]"));
		bookings.click();
		Thread.sleep(1000);
		// Downloading the report
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(3000);
		// clicking on the profit radio button
		WebElement profit = driver.findElement(By.xpath("(//label[text()='Profit'])[1]"));
		profit.click();
		Thread.sleep(1000);
		// Downloading the report
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);

		// PATIENTWISE REPORT
		Actions action1 = new Actions(driver);
		action1.moveToElement(driver.findElement(By.id("admin-reports"))).click().build().perform();
		Thread.sleep(1000);
		action1.moveToElement(driver.findElement(By.id("brand-sale-list"))).build().perform();
		Thread.sleep(1000);
		action1.moveToElement(driver.findElement(By.id("phrmcy_revenue_report"))).click().build().perform();
		Thread.sleep(1000);
		// selecting the pharmacy
		driver.findElement(By.xpath("(//label[text()='Pharmacy'])[1]/following-sibling::span[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='Test Pharmacy'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("from-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='1']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);
		// selecting the pharmacy
		driver.findElement(By.xpath("(//label[text()='Pharmacy'])[1]/following-sibling::span[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='Test Pharmacy'])[1]")).click();
		Thread.sleep(1000);
		// entering the patient name
		driver.findElement(By.id("q_patient_master_frst_nm_cont")).sendKeys("test");
		Thread.sleep(1000);
		driver.findElement(By.id("from-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='1']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// Downloading the report
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);
		// clicking on the payment gateway
		driver.findElement(By.xpath("(//span[@class='selection'])[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Cash']")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("from-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//div[@class='selects-container']/div[1]/input")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[@class='month-prev'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='1'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);
		///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
		// clicking on the bookings
		WebElement book = driver.findElement(By.xpath("//label[text()='Bookings']"));
		book.click();
		Thread.sleep(1000);
		// fromdate
		driver.findElement(By.xpath("(//input[@id='from-date'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@class='selects-container']/div[1]/input")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[@class='month-prev'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='1']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the bookings
		WebElement book1 = driver.findElement(By.xpath("//label[text()='Bookings']"));
		book1.click();
		Thread.sleep(1000);
		// clicking on the download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);

		// MONTHLY WISE REPORT
		Actions action2 = new Actions(driver);
		action2.moveToElement(driver.findElement(By.id("admin-reports"))).click().build().perform();
		Thread.sleep(1000);
		action2.moveToElement(driver.findElement(By.id("brand-sale-list"))).build().perform();
		Thread.sleep(1000);
		action2.moveToElement(driver.findElement(By.id("phrmcy_monthwise_report"))).click().build().perform();
		Thread.sleep(2000);
		// selecting the pharmacy
		driver.findElement(By.xpath("(//label[text()='Pharmacy'])[1]/following-sibling::span[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='Test Pharmacy'])[1]")).click();
		Thread.sleep(1000);
		// selecting the date and clicking on the search button
		driver.findElement(By.id("from-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//tr[@class='mtz-monthpicker'])[1]/td[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// download
		driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[1]/i[1]")).click();
		Thread.sleep(3000);
//		// reset
//		driver.findElement(By.xpath("//a[text()='Reset']")).click();
//		Thread.sleep(2000);
		// clicking on the bookings
		WebElement bookings2 = driver.findElement(By.xpath("//label[text()='Bookings']"));
		bookings2.click();
		Thread.sleep(1000);
//		// selecting the date and clicking on the search button
//		driver.findElement(By.id("from-date")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("(//tr[@class='mtz-monthpicker'])[3]/td[2]")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
//		Thread.sleep(3000);
//
//		// clicking on the bookings
//		WebElement bookings1 = driver.findElement(By.xpath("//label[text()='Bookings']"));
//		bookings1.click();
//		Thread.sleep(1000);
		// download
		driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[1]/i[1]")).click();
		Thread.sleep(3000);
//		// reset
//		driver.findElement(By.xpath("//a[text()='Reset']")).click();
//		Thread.sleep(2000);
		// clicking on the profit
		WebElement profit2 = driver.findElement(By.xpath("//label[text()='Profit']"));
		profit2.click();
		Thread.sleep(1000);
//		// selecting the date and clicking on the search button
//		driver.findElement(By.id("from-date")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("(//tr[@class='mtz-monthpicker'])[3]/td[1]")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
//		Thread.sleep(3000);
//		// clicking on the bookings
//		WebElement bookings3 = driver.findElement(By.xpath("//label[text()='Profit']"));
//		bookings3.click();
//		Thread.sleep(1000);
//		// reset
//		driver.findElement(By.xpath("//a[text()='Reset']")).click();
//		Thread.sleep(2000);
		// download
		driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[1]/i[1]")).click();
		Thread.sleep(3000);
		// BRANDWISE REPORT
		Actions action3 = new Actions(driver);
		action3.moveToElement(driver.findElement(By.id("admin-reports"))).click().build().perform();
		Thread.sleep(1000);
		action3.moveToElement(driver.findElement(By.id("brand-sale-list"))).build().perform();
		Thread.sleep(1000);
		action3.moveToElement(driver.findElement(By.id("phrmcy_brndwise_report"))).click().build().perform();
		Thread.sleep(2000);

		// selecting the date and clicking on the search
		driver.findElement(By.id("from-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='1']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);
		// selecting the batch
		driver.findElement(By.xpath("(//span[@class='selection'])[2]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='All']")).click();
		// driver.findElement(By.xpath("//li[text()='1234']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(2000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);

	}

	@Test(enabled = false)
	public void Patients() throws Exception {
		// from the patient
		// mouse-hovering to the reports
		Actions reports = new Actions(driver);
		reports.moveToElement(driver.findElement(By.cssSelector("a#admin-reports"))).click().build().perform();
		Thread.sleep(1000);
		// clicking on the patients
		reports.moveToElement(driver.findElement(By.xpath("(//a[@id='admin-list-patients'])[1]"))).click().build()
				.perform();
		Thread.sleep(10000);
		// clicking on the filter
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		// wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.cssSelector("span#filter_ico>img")))).click();
		driver.findElement(By.cssSelector("span#filter_ico>img")).click();
		Thread.sleep(3000);
		// searching with program+startdate+enddate
		driver.findElement(By.xpath("(//span[@class='selection'])[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='NanoHealth Program1'])[1]")).click();
		Thread.sleep(1000);
		// startdate
		driver.findElement(By.cssSelector("input#q_created_at_gteq")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='1']")).click();
		Thread.sleep(1000);
		// enddate
		driver.findElement(By.cssSelector("input#q_created_at_lteq")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[2]/button")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(5000);
		// download
//		driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[2]")).click();
//		Thread.sleep(3000);
		// clicking on the filter
		driver.findElement(By.cssSelector("span#filter_ico>img")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
		Thread.sleep(5000);
		// clicking on the filter img icon
		driver.findElement(By.cssSelector("span#filter_ico>img")).click();
		Thread.sleep(2000);
		// clicking on the ops status
		driver.findElement(By.xpath("(//span[@class='selection'])[3]")).click();
		Thread.sleep(1000);
		// selecting IP
		driver.findElement(By.xpath("(//li[text()='IP'])[1]")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(5000);
		// download
//		driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[2]")).click();
//		Thread.sleep(3000);
		// clicking on the filter
		driver.findElement(By.cssSelector("span#filter_ico>img")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
		Thread.sleep(5000);
		// clicking on the filter img icon
		driver.findElement(By.cssSelector("span#filter_ico>img")).click();
		Thread.sleep(2000);
		// clicking on the disease
		driver.findElement(By.xpath("(//span[@class='selection'])[5]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='Hypertension (BP)'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(5000);
		// download
//		driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[2]")).click();
//		Thread.sleep(3000);
		// clicking on the filter
		driver.findElement(By.cssSelector("span#filter_ico>img")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
		Thread.sleep(5000);
		// clicking on the filter img icon
		driver.findElement(By.cssSelector("span#filter_ico>img")).click();
		Thread.sleep(2000);

		// clicking on the filter img icon
		driver.findElement(By.cssSelector("span#filter_ico>img")).click();
		Thread.sleep(2000);
		// clicking on the groups
		driver.findElement(By.xpath("//a[text()='Groups']")).click();
		Thread.sleep(1000);
		// searching group name
		driver.findElement(By.id("q_group_name_cont")).sendKeys("test");
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);

		// clicking on the banner logo
		driver.findElement(By.xpath("(//a[@class='brand-logo'])[1]")).click();
		Thread.sleep(2000);
		// clicking on the clinic manager ip ward
		driver.findElement(By.xpath("(//div[@class='col s3 m2'])[4]")).click();
		Thread.sleep(2000);
		// hover the mouse on Reports
		Actions reports2 = new Actions(driver);
		Thread.sleep(1000);
		reports2.moveToElement(driver.findElement(By.id("admin-reports"))).build().perform();
		Thread.sleep(1000);
		reports2.moveToElement(driver.findElement(By.id("admin-list-patients"))).click().build().perform();
		Thread.sleep(10000);
		// clicking on the ip icon
		driver.findElement(By.xpath("(//a[@data-tooltip='IP Patients'])[1]")).click();
		Thread.sleep(5000);
		// mouse hovering to the ipicon
		Actions ip = new Actions(driver);
		ip.moveToElement(driver.findElement(By.xpath("(//span[@class='ip_card ip_ico'])[1]"))).build().perform();
		Thread.sleep(2000);
		// clicking on the banner logo
		driver.findElement(By.xpath("(//a[@class='brand-logo'])[1]")).click();
		Thread.sleep(2000);
		// clicking on the clinic manager ip ward
		driver.findElement(By.xpath("(//div[@class='col s3 m2'])[3]")).click();
		Thread.sleep(2000);

	}

	@Test(enabled = false)
	public void Recommendations1() throws Exception {
		// hover the mouse on Reports
		Actions action = new Actions(driver);
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("admin-reports"))).click().build().perform();
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("admin-recommendations"))).click().build().perform();
		Thread.sleep(5000);
		// searching with name
		driver.findElement(By.cssSelector("input#q_patient_master_frst_nm_or_patient_master_lst_nm_cont"))
				.sendKeys("Sunil");
		Thread.sleep(1000);
		// removing pending
		driver.findElement(By.xpath("(//span[@class='select2-selection__choice__remove'])[1]")).click();
		Thread.sleep(1000);
		// selecting all
		driver.findElement(By.xpath("(//li[text()='All'])[1]")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(8000);
		// mouse - hover on the i-icon
		Actions i = new Actions(driver);
		i.moveToElement(driver.findElement(By.xpath("(//div[@id='rec_table'])[1]/div/table/tbody/tr[1]/td[5]/a/i")))
				.build().perform();
		Thread.sleep(2000);

		// clicking on the patient engagement
		driver.findElement(By.xpath("(//div[@id='rec_table'])[1]/div/table/tbody/tr[1]/td[10]/a[2]/img")).click();
		Thread.sleep(2000);
		// selecting others
		driver.findElement(By.xpath("(//li[text()='Other'])[1]")).click();
		Thread.sleep(1000);
		// clicking on the recommendation status
		driver.findElement(By.xpath(
				"(//div[@id='patient-engagement-modal'])[1]/div/div[2]/div[1]/form/div[2]/div[1]/div/span/span[1]"))
				.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//li[text()='Done'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// description
		driver.findElement(By.cssSelector("textarea#patient_engagement_detail_notes")).sendKeys("Test description");
		Thread.sleep(1000);
		// submit
		driver.findElement(By.cssSelector("input#engmtSubmitBtn")).click();
		Thread.sleep(3000);
		// clicking on the status again to make sure dropdown is not showing status
		// after done
		driver.findElement(By.xpath(
				"(//div[@id='patient-engagement-modal'])[1]/div/div[2]/div[1]/form/div[2]/div[1]/div/span/span[1]"))
				.click();
		Thread.sleep(2000);
		// closing the popup
		driver.findElement(By.cssSelector("span#patient-engagement-modal-closeBtn>i")).click();
		Thread.sleep(2000);

		// reset
		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
		Thread.sleep(3000);

		// removing pending
		driver.findElement(By.xpath("(//span[@class='select2-selection__choice__remove'])[1]")).click();
		Thread.sleep(1000);
		// selecting all
		driver.findElement(By.xpath("(//li[text()='All'])[1]")).click();
		Thread.sleep(1000);
		// selecting the from & to dates
		driver.findElement(By.cssSelector("input#q_start_date_gteq")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#q_start_date_lteq")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
		Thread.sleep(3000);

		// next engagement date
		driver.findElement(By.cssSelector("input#q_patient_engagement_details_prfrd_followup_date_time_gteq")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='28'])[1]")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
		Thread.sleep(3000);
	}

	@Test(enabled = false)
	public void Programutilization() throws Exception {
		// hover the mouse on Reports
		Actions action = new Actions(driver);
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("admin-reports"))).click().build().perform();
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("admin-pckgUtilisation"))).click().build().perform();
		Thread.sleep(1000);
		// selecting the programe name
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div[1]/form/div/div/div[1]/span/span[1]/span")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='Sneha OP Test'])[1]")).click();
		Thread.sleep(1000);
		// selecting the from due date
		driver.findElement(By.id("q_schedule_date_time_gteq")).click();
		Thread.sleep(1000);
		// clicking on the month
		driver.findElement(By.xpath("(//div[@class='selects-container'])[1]/div[1]/input")).click();
		Thread.sleep(1000);
		// selecting prev.month-
		driver.findElement(By.xpath("(//button[@class='month-prev'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='1']")).click();
		Thread.sleep(1000);
//		// selecting the status
//		driver.findElement(By.xpath("/html/body/main/div/div[2]/div[1]/form/div/div/div[4]/span/span[1]/span/span[1]"))
//				.click();
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("//li[text()='All']")).click();
//		Thread.sleep(1000);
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
	}

	@Test(priority = 2)
	public void Carts() throws Exception {
		Thread.sleep(2000);
		// hover the mouse on Reports
		Actions action = new Actions(driver);
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("admin-reports"))).click().build().perform();
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("admin-carts"))).click().build().perform();
		Thread.sleep(1000);
		// entering the name
		driver.findElement(By.id("q_patient_master_frst_nm_or_patient_master_lst_nm_cont")).sendKeys("Test");
		Thread.sleep(1000);
//		// from-date
//		driver.findElement(By.id("q_created_at_gteq")).click();
//		Thread.sleep(1000);
//		// 20
//		driver.findElement(By.xpath("//button[text()='1']")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.id("q_created_at_lteq")).click();
//		Thread.sleep(1000);
//		// 25
//		driver.findElement(By.xpath("(//td[contains(@class,'is-today')])[2]/button")).click();
//		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);
//		// searching through phone
//		driver.findElement(By.id("q_patient_master_nmbr_cont")).sendKeys("8790098500");
//		Thread.sleep(1000);
		// from-date
		driver.findElement(By.id("q_created_at_gteq")).click();
		Thread.sleep(1000);
		// 20
		driver.findElement(By.xpath("//button[text()='1']")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("q_created_at_lteq")).click();
		Thread.sleep(1000);
		// 25
		driver.findElement(By.xpath("(//td[contains(@class,'is-today')])[2]/button")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);
		// clicking on the view
		driver.findElement(By.xpath("(//a[text()='View'])[1]")).click();
		Thread.sleep(2000);
		// closing
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[1]/span/i")).click();
		Thread.sleep(2000);

	}

	@Test(priority = 6)
	public void Referrals() throws Exception {
		// hover the mouse on Reports
		Actions action = new Actions(driver);
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("admin-reports"))).click().build().perform();
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("admin-referrals"))).click().build().perform();
		Thread.sleep(1000);
//		// search
//		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.xpath("//i[text()='file_download']")).click();
//		Thread.sleep(3000);
//		// reset
//		driver.findElement(By.xpath("//a[text()='Reset']")).click();
//		Thread.sleep(2000);
		// entering the patient name
		driver.findElement(By.id("q_patient_master_frst_nm_or_patient_master_lst_nm_cont")).sendKeys("test");
		// selecting the referral type
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		Thread.sleep(1000);
		// selecting the referral type
		driver.findElement(By.xpath("//li[text()='Self']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(5000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);
		// selecting the date
		driver.findElement(By.id("q_referred_date_gteq")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='1']")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("q_referred_date_lteq")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[contains(@class,'is-today')])[2]/button")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(5000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);
	}

	@Test(priority = 7)
	public void Leads() throws Exception {
		Robot robot1 = new Robot();
		robot1.keyPress(KeyEvent.VK_CONTROL);
		robot1.keyPress(KeyEvent.VK_SUBTRACT);
		robot1.keyRelease(KeyEvent.VK_SUBTRACT);
		robot1.keyRelease(KeyEvent.VK_CONTROL);
		Thread.sleep(1000);
		// hover the mouse on Reports
		Actions action = new Actions(driver);
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("admin-reports"))).click().build().perform();
		Thread.sleep(2000);
		driver.findElement(By.id("admin-leads")).click();
		Thread.sleep(2000);
		// entering the name
		driver.findElement(By.id("q_frst_nm_or_lst_nm_eq")).sendKeys("test");
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);
		// mobile number
		driver.findElement(By.id("q_nmbr_eq")).sendKeys("9200000000");
		Thread.sleep(1000);
		// clicking on the search
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/form/div/div/div[4]/input")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);
		// entering the email
		driver.findElement(By.id("q_email_eq")).sendKeys("demo123@gmail.com");
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);
//		Robot robot2 = new Robot();
//		robot2.keyPress(KeyEvent.VK_CONTROL);
//		robot2.keyPress(KeyEvent.VK_ADD);
//		robot2.keyRelease(KeyEvent.VK_ADD);
//		robot2.keyRelease(KeyEvent.VK_CONTROL);
//		Thread.sleep(1000);
	}

	@Test(priority = 8)
	public void Consultations() throws Exception {
		Robot robot1 = new Robot();
		robot1.keyPress(KeyEvent.VK_CONTROL);
		robot1.keyPress(KeyEvent.VK_SUBTRACT);
		robot1.keyRelease(KeyEvent.VK_SUBTRACT);
		robot1.keyRelease(KeyEvent.VK_CONTROL);
		Thread.sleep(1000);
		// hover the mouse on Reports
		Actions action = new Actions(driver);
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("admin-reports"))).click().build().perform();
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("videoCall"))).click().build().perform();
		Thread.sleep(1000);
		// selecting the date
		driver.findElement(By.id("from-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//div[@class='selects-container']/div[1]/input")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[@class='month-prev'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='1']")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("to-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[contains(@class,'is-today')])[1]/button")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(2000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);

		// doctor wise searching
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/form/div/div/div[2]/span/span[1]/span")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='Dr. Doctor One'])[1]")).click();
		Thread.sleep(1000);
		// consulted type
		driver.findElement(By.xpath("(//span[@class='selection'])[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Video']")).click();
		Thread.sleep(1000);
		// selecting the date
		driver.findElement(By.id("from-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='1']")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("to-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[contains(@class,'is-today')])[1]/button")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(1000);
		// download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(2000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);
		for (int i = 0; i <= 1; i++) {
			Robot robot2 = new Robot();
			robot2.keyPress(KeyEvent.VK_CONTROL);
			robot2.keyPress(KeyEvent.VK_ADD);
			robot2.keyRelease(KeyEvent.VK_ADD);
			robot2.keyRelease(KeyEvent.VK_CONTROL);
			Thread.sleep(1000);
		}
	}

	@Test(priority = 9)
	public void Corporates() throws Exception {
		Robot robot = new Robot();
		for (int i = 0; i < 1; i++) {
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_ADD);
			robot.keyRelease(KeyEvent.VK_ADD);
			robot.keyRelease(KeyEvent.VK_CONTROL);
		}
		// hover the mouse on Reports
		Actions action = new Actions(driver);
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("admin-reports"))).click().build().perform();
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("corprate-list"))).click().build().perform();
		Thread.sleep(1000);
		// clicking on the add button
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(1000);
		// entering the corporate name
		driver.findElement(By.id("corp_master_corp_name")).sendKeys("Cucumber corporate");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the drop down
		driver.findElement(By.xpath("(//span[@class='selection'])[2]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='NanoHealth-HYD']")).click();
		Thread.sleep(1000);
		// clicking on the save
		driver.findElement(By.xpath("(//input[@value='Save'])[1]")).click();
		Thread.sleep(2000);
		driver.navigate().refresh();
		Thread.sleep(1000);
		// clicking on the dropdown
		driver.findElement(By.xpath("//span[@class='selection']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Cucumber corporate']")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("//input[@value='Search']")).click();
		Thread.sleep(2000);
		// mouse hovering to the active/inactive
		Actions action1 = new Actions(driver);
		action1.moveToElement(driver.findElement(By.xpath("//td[@class='ip_modal']/a[4]"))).build().perform();
		Thread.sleep(1000);
		action1.moveToElement(driver.findElement(By.xpath("//td[@class='ip_modal']/a[4]"))).click().build().perform();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//a[text()='Yes']")).click();
		Thread.sleep(1000);
		driver.navigate().refresh();
		// clicking on the inactive
		driver.findElement(By.xpath("//a[text()='Inactive']")).click();
		Thread.sleep(1000);
		// mouse hovering to the active
		Actions action2 = new Actions(driver);
		action2.moveToElement(driver.findElement(By.xpath("(//tbody[@id='saved-corps'])[2]/tr/td[5]/a/img"))).build()
				.perform();
		Thread.sleep(1000);
		action2.moveToElement(driver.findElement(By.xpath("(//tbody[@id='saved-corps'])[2]/tr/td[5]/a/img"))).click()
				.build().perform();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//a[text()='Yes']")).click();
		Thread.sleep(1000);
		driver.navigate().refresh();
		// clicking on the dropdown
		driver.findElement(By.xpath("//span[@class='selection']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Cucumber corporate']")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("//input[@value='Search']")).click();
		Thread.sleep(2000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);

	}

	@Test(priority = 10)
	public void ReportsBreakupamount() throws Exception {
		Robot robot1 = new Robot();
		for (int i = 0; i < 2; i++) {
			robot1.keyPress(KeyEvent.VK_CONTROL);
			robot1.keyPress(KeyEvent.VK_ADD);
			robot1.keyRelease(KeyEvent.VK_SUBTRACT);
			robot1.keyRelease(KeyEvent.VK_ADD);
			Thread.sleep(1000);
		}
		// hover the mouse on Reports
//		Actions action = new Actions(driver);
//		Thread.sleep(1000);
//		action.moveToElement(driver.findElement(By.id("admin-reports"))).click().build().perform();
//		Thread.sleep(2000);
		// from-date
		driver.findElement(By.id("from-date")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//button[text()='1'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Thread.sleep(1000);
		// to-date
		driver.findElement(By.id("to-date")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//td[contains(@class,'is-today')])[2]/button")).click();
		Thread.sleep(1000);
		// submit
		driver.findElement(By.id("submitBtn")).click();
		Thread.sleep(5000);
		WebDriverWait number = new WebDriverWait(driver, Duration.ofSeconds(30));
		number.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//div[@class=' number'][1]"))))
				.click();
		Thread.sleep(10000);
		// clicking on the download button
		driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[1]/i[1]")).click();
		Thread.sleep(3000);

		// cash
		driver.findElement(By.xpath("(//img[@class='responsive-img profile'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"modal_service_billing\"]/div/div[1]/span/i")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@class=' number']")).click();
		Thread.sleep(2000);
		if (driver.findElement(By.xpath("(//img[@class='responsive-img profile'])[2]")).isDisplayed()) {
			driver.findElement(By.xpath("(//img[@class='responsive-img profile'])[2]")).click();
			Thread.sleep(3000);
			// clicking on the download
			driver.findElement(By.xpath("//i[text()='file_download']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//*[@id=\"modal_service_billing\"]/div/div[1]/span/i")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//div[@class=' number']")).click();
			Thread.sleep(2000);
		} else {
			driver.findElement(By.xpath("//*[@id=\"modal_service_billing\"]/div/div[1]/span/i")).click();
			Thread.sleep(2000);
		}
		if (driver.findElement(By.xpath("(//img[@class='responsive-img profile'])[3]")).isDisplayed()) {
			driver.findElement(By.xpath("(//img[@class='responsive-img profile'])[3]")).click();
			Thread.sleep(3000);
			// clicking on the download
			driver.findElement(By.xpath("//i[text()='file_download']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//*[@id=\"modal_service_billing\"]/div/div[1]/span/i")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//div[@class=' number']")).click();
			Thread.sleep(2000);
		} else {
			// closing the popup
			driver.findElement(By.xpath("(//div[@id='modal_service_billing'])[1]/div[1]/div[1]/span[1]/i[1]")).click();
			Thread.sleep(2000);
		}
//		if (driver.findElement(By.xpath("(//img[@class='responsive-img profile'])[4]")).isDisplayed()) {
//			driver.findElement(By.xpath("(//img[@class='responsive-img profile'])[4]")).click();
//			// clicking on the download
//			driver.findElement(By.xpath("//i[text()='file_download']")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//*[@id=\"modal_service_billing\"]/div/div[1]/span/i")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//div[@class=' number']")).click();
//			Thread.sleep(2000);
//		} else {
//			driver.findElement(By.xpath("//*[@id=\"modal_service_billing\"]/div/div[1]/span/i")).click();
//			Thread.sleep(2000);
//		}
		// clicking on the close
		driver.findElement(By.xpath("(//div[@id='modal_service_billing'])[1]/div[1]/div[1]/span[1]/i[1]")).click();
		Thread.sleep(2000);
		// clicking on the consultations
		driver.findElement(By.xpath("(//div[@id='appointments'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(2000);
		// clicking on the close
		driver.findElement(By.xpath("(//div[@id='modal_service_billing'])[1]/div[1]/div[1]/span/i[1]")).click();
		Thread.sleep(2000);
		// clicking on the diagnostics-pathology
		driver.findElement(By.xpath("(//div[@id='lab-orders'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(2000);
		// clicking on the close
		driver.findElement(By.xpath("(//div[@id='modal_service_billing'])[1]/div[1]/div[1]/span/i[1]")).click();
		Thread.sleep(2000);
		// clicking on the diagnostics-radiology
		driver.findElement(By.xpath("(//div[@id='lab-orders'])[2]")).click();
		Thread.sleep(3000);
		// clicking on the download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(2000);
		// clicking on the close
		driver.findElement(By.xpath("(//div[@id='modal_service_billing'])[1]/div[1]/div[1]/span/i[1]")).click();
		Thread.sleep(2000);
		// clicking on the medicine
		driver.findElement(By.xpath("(//div[@id='prescription-orders'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(2000);
		// clicking on the close
		driver.findElement(By.xpath("(//div[@id='modal_service_billing'])[1]/div[1]/div[1]/span/i[1]")).click();
		Thread.sleep(2000);
		// clicking on the program
		driver.findElement(By.xpath("(//div[@id='prescription-orders'])[2]")).click();
		Thread.sleep(3000);
		// clicking on the download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(2000);
		// clicking on the close
		driver.findElement(By.xpath("(//div[@id='modal_service_billing'])[1]/div[1]/div[1]/span/i[1]")).click();
		Thread.sleep(2000);
		// devices
		driver.findElement(By.xpath("(//div[@id='prescription-orders'])[3]")).click();
		Thread.sleep(3000);
		// clicking on the download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(3000);
		// clicking on the close
		driver.findElement(By.xpath("(//div[@id='modal_service_billing'])[1]/div[1]/div[1]/span/i[1]")).click();
		Thread.sleep(2000);
		// clicking on the vaccines
		driver.findElement(By.xpath("(//div[@id='appointments'])[2]")).click();
		Thread.sleep(3000);
		// clicking on the download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(2000);
		// clicking on the close
		driver.findElement(By.xpath("(//div[@id='modal_service_billing'])[1]/div[1]/div[1]/span/i[1]")).click();
		Thread.sleep(2000);
		// clicking on the opprocedures
		driver.findElement(By.xpath("(//div[@id='appointments'])[3]")).click();
		Thread.sleep(3000);
		// clicking on the download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(2000);
		// clicking on the close
		driver.findElement(By.xpath("(//div[@id='modal_service_billing'])[1]/div[1]/div[1]/span/i[1]")).click();
		Thread.sleep(2000);
		// clicking on the home care
		driver.findElement(By.xpath("(//div[@id='appointments'])[4]")).click();
		Thread.sleep(3000);
		// clicking on the download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(2000);
		// clicking on the close
		driver.findElement(By.xpath("(//div[@id='modal_service_billing'])[1]/div[1]/div[1]/span/i[1]")).click();
		Thread.sleep(2000);
		// clicking on the ambulance
		driver.findElement(By.xpath("(//div[@id='appointments'])[5]")).click();
		Thread.sleep(3000);
		// clicking on the download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(2000);
		// clicking on the close
		driver.findElement(By.xpath("(//div[@id='modal_service_billing'])[1]/div[1]/div[1]/span/i[1]")).click();
		Thread.sleep(2000);
		// clicking on the advance
		driver.findElement(By.xpath("(//div[@id='advance'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(2000);
		// clicking on the close
		driver.findElement(By.xpath("(//div[@id='modal_service_billing'])[1]/div[1]/div[1]/span/i[1]")).click();
		Thread.sleep(2000);
	}

	@Test(enabled = false)
	public void MyActivity() throws Exception {
		Thread.sleep(2000);
		// hover the mouse on Reports
		Actions action = new Actions(driver);
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("admin-reports"))).click().build().perform();
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("admin-activity"))).click().build().perform();
		Thread.sleep(1000);
		// from-date
		driver.findElement(By.id("q_apmnt_date_gteq")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//button[text()='1']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// to-date
		driver.findElement(By.id("q_apmnt_date_lteq")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//td[contains(@class,'is-today')])[2]/button")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);
		// programs
		driver.findElement(By.id("prgm_cnt")).click();
		Thread.sleep(3000);
		// carts
		driver.findElement(By.id("cart_cnt")).click();
		Thread.sleep(3000);
		// recommendations
		driver.findElement(By.id("rec_cnt")).click();
		Thread.sleep(3000);
		// patient
		driver.findElement(By.id("ptnt_cnt")).click();
		Thread.sleep(3000);
	}

	@Test(priority = 12)
	public void DashboardFilters() throws Exception {
		// clicking on the filter from clinic manager dashboard
		driver.findElement(By.cssSelector("span#header_filter_ico>img")).click();
		Thread.sleep(3000);
//		// searching with patient id
//		driver.findElement(By.cssSelector("input#q_ptnt_rgstrtn_id_cont")).sendKeys("NHIN1697786754321");
//		Thread.sleep(2000);
//		// search
//		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
//		Thread.sleep(5000);
//		// download
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
//		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[2]"))))
//				.click();
//		// driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[2]")).click();
//		Thread.sleep(2000);
//		// clicking on the dashboard
//		driver.findElement(By.xpath("//ul[@class='row ']/li[1]/a[1]")).click();
//		Thread.sleep(2000);
//		// clicking on the filter
//		driver.findElement(By.cssSelector("span#header_filter_ico>img")).click();
//		Thread.sleep(5000);
		// searching with patient name
		driver.findElement(By.cssSelector("input#q_frst_nm_or_lst_nm_cont")).sendKeys("Sunil");
		Thread.sleep(2000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(5000);
		// download
		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait1.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[2]"))))
				.click();
		// driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[2]")).click();
		Thread.sleep(2000);
//		// clicking on the dashboard
//		driver.findElement(By.xpath("//ul[@class='row ']/li[1]/a[1]")).click();
//		Thread.sleep(2000);
//		// clicking on the filter
//		driver.findElement(By.cssSelector("span#header_filter_ico>img")).click();
//		Thread.sleep(3000);
//		// searching with mobile
//		driver.findElement(By.cssSelector("input#q_nmbr_cont")).sendKeys("8790098500");
//		Thread.sleep(2000);
//		// search
//		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
//		Thread.sleep(5000);
//		// download
//		WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(30));
//		wait2.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[2]"))))
//				.click();
//		// driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[2]")).click();
//		Thread.sleep(2000);
//		// clicking on the dashboard
//		driver.findElement(By.xpath("//ul[@class='row ']/li[1]/a[1]")).click();
//		Thread.sleep(2000);
//		// clicking on the filter
//		driver.findElement(By.cssSelector("span#header_filter_ico>img")).click();
//		Thread.sleep(3000);
//		// disease+program
//		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
//		driver.findElement(By.xpath("(//li[text()='Hypertension (BP)'])[1]")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
//		driver.findElement(By.xpath("(//span[@class='selection'])[3]")).click();
//		driver.findElement(By.xpath("(//span[@class='selection'])[3]")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
//		driver.findElement(By.xpath("(//li[text()='NanoHealth-HYD'])[1]")).click();
//		Thread.sleep(2000);
//		// search
//		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
//		Thread.sleep(5000);
//		// download
//		// download
//		WebDriverWait wait3 = new WebDriverWait(driver, Duration.ofSeconds(30));
//		wait3.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[2]"))))
//				.click();
		// driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[2]")).click();
		Thread.sleep(2000);
		// clicking on the dashboard
		driver.findElement(By.xpath("//ul[@class='row ']/li[1]/a[1]")).click();
		Thread.sleep(2000);
		// clicking on the filter
		driver.findElement(By.cssSelector("span#header_filter_ico>img")).click();
		Thread.sleep(3000);
		// service+source+startdate+enddate
		driver.findElement(By.xpath("(//span[@class='selection'])[6]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//li[text()='Lab'])[1]")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("(//span[@class='selection'])[7]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//li[text()='FBS'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// fromdate
		driver.findElement(By.cssSelector("input#q_created_at_gteq")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("//button[text()='1']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// enddate
		driver.findElement(By.cssSelector("input#q_created_at_lteq")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//td[@class='is-today'])[2]/button")).click();
		Thread.sleep(2000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(5000);
		// download
		WebDriverWait wait4 = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait4.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[2]"))))
				.click();
		// driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[2]")).click();
		Thread.sleep(2000);
		// clicking on the dashboard
		driver.findElement(By.xpath("//ul[@class='row ']/li[1]/a[1]")).click();
		Thread.sleep(2000);
		driver.close();
//		// clicking on the filter
//		driver.findElement(By.cssSelector("span#header_filter_ico>img")).click();
//		Thread.sleep(3000);
//		// blood group
//		driver.findElement(By.xpath("(//span[@class='selection'])[10]")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
//		driver.findElement(By.xpath("(//li[text()='O+'])[1]")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
//		Thread.sleep(2000);
//		// search
//		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
//		Thread.sleep(5000);
//		// download
//		WebDriverWait wait6 = new WebDriverWait(driver, Duration.ofSeconds(30));
//		wait6.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[2]"))))
//				.click();
//		// driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[2]")).click();
//		Thread.sleep(2000);
//		// clicking on the dashboard
//		driver.findElement(By.xpath("//ul[@class='row ']/li[1]/a[1]")).click();
//		Thread.sleep(2000);
//		// clicking on the filter
//		driver.findElement(By.cssSelector("span#header_filter_ico>img")).click();
//		Thread.sleep(3000);
//		// fromdate
//		driver.findElement(By.cssSelector("input#q_created_at_gteq")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
//		driver.findElement(By.xpath("//button[text()='1']")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
//		// enddate
//		driver.findElement(By.cssSelector("input#q_created_at_lteq")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
//		driver.findElement(By.xpath("(//td[@class='is-today'])[2]/button")).click();
//		Thread.sleep(2000);
//		// search
//		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
//		Thread.sleep(10000);
//		// download
//		WebDriverWait wait7 = new WebDriverWait(driver, Duration.ofSeconds(30));
//		wait7.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[2]"))))
//				.click();
//		// driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[2]")).click();
//		Thread.sleep(5000);
	}

	@Test(enabled = false)
	public void Patientpagefilters() throws Exception {

//		// from the patient
//		// mouse-hovering to the reports
//		Actions reports = new Actions(driver);
//		reports.moveToElement(driver.findElement(By.cssSelector("a#admin-reports"))).build().perform();
//		Thread.sleep(1000);
//		// clicking on the patients
//		reports.moveToElement(driver.findElement(By.xpath("(//a[@id='admin-list-patients'])[1]"))).click().build()
//				.perform();
//		Thread.sleep(10000);
//		// clicking on the filter
//		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
//		// wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.cssSelector("span#filter_ico>img")))).click();
//		driver.findElement(By.cssSelector("span#filter_ico>img")).click();
//		Thread.sleep(3000);
//		// searching with program+startdate+enddate
//		driver.findElement(By.xpath("(//span[@class='selection'])[2]")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("(//li[text()='NanoHealth-HYD'])[1]")).click();
//		Thread.sleep(1000);
//		// startdate
//		driver.findElement(By.cssSelector("input#q_created_at_gteq")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("//button[text()='1']")).click();
//		Thread.sleep(1000);
//		// enddate
//		driver.findElement(By.cssSelector("input#q_created_at_lteq")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("(//td[@class='is-today'])[2]/button")).click();
//		Thread.sleep(1000);
//		// search
//		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
//		Thread.sleep(5000);
//		// download
//		driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[2]")).click();
//		Thread.sleep(3000);
//		// clicking on the filter
//		driver.findElement(By.cssSelector("span#filter_ico>img")).click();
//		Thread.sleep(3000);
//		// reset
//		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
//		Thread.sleep(5000);

	}

	@Test(priority = 12)
	public void Masterdatafilters() throws Exception {
		// from the masterdata
		// mouse-hovering to the reports
		Actions md = new Actions(driver);
		md.moveToElement(driver.findElement(By.cssSelector("a#admin-reports"))).click().build().perform();
		Thread.sleep(1000);
		// clicking on the masterdata
		md.moveToElement(driver.findElement(By.xpath("(//a[text()='Master Data'])[1]"))).click().build().perform();
		Thread.sleep(5000);
		// clicking on the filter icon
		driver.findElement(By.cssSelector("span#header_filter_ico>img")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input#q_ptnt_rgstrtn_id_cont")).sendKeys("NHIN1697786754321");
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(8000);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// download
		driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[2]")).click();
		Thread.sleep(3000);
//		// mouse-hovering to the reports
//		Actions md1 = new Actions(driver);
//		md1.moveToElement(driver.findElement(By.cssSelector("a#admin-reports"))).build().perform();
//		Thread.sleep(1000);
//		// clicking on the masterdata
//		md1.moveToElement(driver.findElement(By.xpath("(//a[text()='Master Data'])[1]"))).click().build().perform();
//		Thread.sleep(3000);
//		// clicking on the filter icon
//		driver.findElement(By.cssSelector("span#header_filter_ico>img")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.cssSelector("input#q_frst_nm_or_lst_nm_cont")).sendKeys("sunil");
//		Thread.sleep(1000);
//		// search
//		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
//		Thread.sleep(8000);
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
//		// download
//		driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[2]")).click();
//		Thread.sleep(3000);
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// mouse-hovering to the reports
		Actions md2 = new Actions(driver);
		md2.moveToElement(driver.findElement(By.cssSelector("a#admin-reports"))).click().build().perform();
		Thread.sleep(1000);
		// clicking on the masterdata
		md2.moveToElement(driver.findElement(By.xpath("(//a[text()='Master Data'])[1]"))).click().build().perform();
		Thread.sleep(3000);
		// clicking on the filter icon
		driver.findElement(By.cssSelector("span#header_filter_ico>img")).click();
		Thread.sleep(3000);
		// searching with all appointments with date range
		// startdate
		driver.findElement(By.cssSelector("input#q_created_at_gteq")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='1']")).click();
		Thread.sleep(1000);
		// enddate
		driver.findElement(By.cssSelector("input#q_created_at_lteq")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[2]/button")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(5000);
		// download
		driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[2]")).click();
		Thread.sleep(3000);
//		// mouse-hovering to the reports
//		Actions md3 = new Actions(driver);
//		md3.moveToElement(driver.findElement(By.cssSelector("a#admin-reports"))).build().perform();
//		Thread.sleep(1000);
//		// clicking on the masterdata
//		md3.moveToElement(driver.findElement(By.xpath("(//a[text()='Master Data'])[1]"))).click().build().perform();
//		Thread.sleep(3000);
//		// clicking on the filter icon
//		driver.findElement(By.cssSelector("span#header_filter_ico>img")).click();
//		Thread.sleep(3000);
//		// searching with gender patients along with date range
//		driver.findElement(By.xpath("(//span[@class='selection'])[9]")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
//		driver.findElement(By.xpath("(//li[text()='M'])[1]")).click();
//		Thread.sleep(1000);
//		// startdate
//		driver.findElement(By.cssSelector("input#q_created_at_gteq")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("//button[text()='1']")).click();
//		Thread.sleep(1000);
//		// enddate
//		driver.findElement(By.cssSelector("input#q_created_at_lteq")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("(//td[@class='is-today'])[2]/button")).click();
//		Thread.sleep(1000);
//		// search
//		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
//		Thread.sleep(5000);
//		// download
//		driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[2]")).click();
//		Thread.sleep(3000);

//		// mouse-hovering to the reports
//		Actions md4 = new Actions(driver);
//		md4.moveToElement(driver.findElement(By.cssSelector("a#admin-reports"))).build().perform();
//		Thread.sleep(1000);
//		// clicking on the masterdata
//		md4.moveToElement(driver.findElement(By.xpath("(//a[text()='Master Data'])[1]"))).click().build().perform();
//		Thread.sleep(3000);
//		// clicking on the filter icon
//		driver.findElement(By.cssSelector("span#header_filter_ico>img")).click();
//		Thread.sleep(3000);

	}

	@BeforeClass
	public void login() throws Exception {
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "\\driver\\chromedriver133.exe");
		ChromeOptions co = new ChromeOptions();
		co.addArguments("--remote-allow-origins=*");
		driver = new ChromeDriver(co);
		co.setPageLoadStrategy(PageLoadStrategy.NONE);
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
//		Robot robot = new Robot();
//		robot.keyPress(KeyEvent.VK_WINDOWS);
//		robot.keyPress(KeyEvent.VK_ALT);
//		robot.keyPress(KeyEvent.VK_R);
//		robot.keyRelease(KeyEvent.VK_WINDOWS);
//		robot.keyRelease(KeyEvent.VK_ALT);
//		robot.keyRelease(KeyEvent.VK_R);
		Robot robot1 = new Robot();
		for (int i = 0; i < 2; i++) {
			robot1.keyPress(KeyEvent.VK_CONTROL);
			robot1.keyPress(KeyEvent.VK_SUBTRACT);
			robot1.keyRelease(KeyEvent.VK_SUBTRACT);
			robot1.keyRelease(KeyEvent.VK_CONTROL);
			Thread.sleep(1000);
		}

	}

	@AfterClass(enabled = false)
	public void close() throws Exception {
		driver.quit();
	}

}
