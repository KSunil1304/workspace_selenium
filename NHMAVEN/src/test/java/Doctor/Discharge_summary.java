package Doctor;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
//line-151,171 change dates
import org.testng.annotations.Test;

public class Discharge_summary {
	WebDriver driver;

	@Test(priority = 0)
	public void assignroom() throws Exception {
//		Thread.sleep(1000);
//		driver.findElement(By.id("frst_nm")).sendKeys("Testdischargesummary" + Keys.ENTER);
//		Thread.sleep(2000);
//		// clicking on the name
//		driver.findElement(By.xpath("//a[text()='Test Dischargesummary']")).click();
//		Thread.sleep(2000);
//		// close for pending amount
//		if (driver.findElement(By.xpath("/html/body/main/div/div[2]/div[21]/div/div[1]/span/i")).isDisplayed()) {
//			driver.findElement(By.xpath("/html/body/main/div/div[2]/div[21]/div/div[1]/span/i")).click();
//			Thread.sleep(1000);
//			driver.findElement(By.id("admin-billing-tab")).click();
//			// clicking on the delete
//			driver.findElement(By.xpath("/html/body/header/div[1]/nav[2]/div/ul/li[7]/a")).click();
//			Thread.sleep(1000);
//		} else {
//			// clicking on the delete
//			driver.findElement(By.xpath("/html/body/header/div[1]/nav[2]/div/ul/li[7]/a")).click();
//			Thread.sleep(1000);
//		}
//
//		/*
//		 * else if(driver.findElement(By.id("admin-billing-tab")).isDisplayed()) {
//		 * driver.findElement(By.id("admin-billing-tab")).click(); }
//		 */
//
//		// deleteing
//		driver.findElement(By.xpath("//button[text()='Confirm!']")).click();
//		Thread.sleep(3000);

		// add patient
		driver.findElement(By.xpath("/html/body/header/nav/ul/span[1]/li[1]/div/a/img")).click();
		Thread.sleep(2000);
		// driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[1]/div[2]/span/span[1]/span"))
				.sendKeys(Keys.DOWN);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[1]/div[2]/span/span[1]/span"))
				.sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("first_name")).sendKeys("Test");
		driver.findElement(By.id("lst_name")).sendKeys("Dischargesummary");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the age
		driver.findElement(
				By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[2]/div[5]/div[1]/span/span[1]/span"))
				.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys("21");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys("Apr"); // april
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys("1980");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// country code
		driver.findElement(
				By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[3]/div[2]/span/span[1]/span/span[1]"))
				.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='+91']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("nmbr")).sendKeys("8790098666");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("email")).sendKeys("demooppatient@gmail.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//				// fathername
//				driver.findElement(By.id("name")).sendKeys("test father");
//				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("address-line1")).sendKeys("Hyderabad");
		driver.findElement(By.name("adrs_line2")).sendKeys("Hyderabad");
		driver.findElement(By.id("landmark")).sendKeys("Ameerpet");
		// landmark
		driver.findElement(
				By.cssSelector("input#patient_master_patient_questnr_value_details_attributes_0_result_value"))
				.sendKeys("test landmark");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// district
		driver.findElement(
				By.cssSelector("input#patient_master_patient_questnr_value_details_attributes_1_result_value"))
				.sendKeys("test disctrict");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// pincode
		driver.findElement(
				By.cssSelector("input#patient_master_patient_questnr_value_details_attributes_2_result_value"))
				.sendKeys("500012");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// aadhar card
		driver.findElement(
				By.cssSelector("input#patient_master_patient_questnr_value_details_attributes_4_result_value"))
				.sendKeys("123456789012");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// abha card- yes
		WebElement abac = driver.findElement(By.xpath("(//label[text()='Yes'])[1]"));
		abac.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// ayushmanbharatcard
		WebElement abc = driver.findElement(By.xpath("(//label[text()='No'])[2]"));
		abc.click();
		Thread.sleep(2000);
//				// state
//				driver.findElement(By.xpath("(//span[@class='selection'])[6]")).click();
//				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//				driver.findElement(By.xpath("//li[text()=' Andhra Pradesh']")).click();
//				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//				// country
//				driver.findElement(By.xpath("(//span[@class='selection'])[7]")).click();
//				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//				driver.findElement(By.xpath(" //li[text()='India']")).click();
//				Thread.sleep(1000);
//				// referred by
//				driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[10]/div[2]/a")).click();
//				Thread.sleep(1000);
//				driver.findElement(By.xpath("/html/body/main/div/form/div[3]/div/div[2]/div/div[1]/div/div[3]/div/div"))
//						.click();
//				Thread.sleep(1000);
//				// submit
//				driver.findElement(By.xpath("(//div[@class='modal-footer'])[1]/span")).click();
//				Thread.sleep(1000);
//				// profile picture
//				driver.findElement(By.id("patient_master_patient_questnr_value_details_attributes_4_result_value"))
//						.sendKeys("C:\\Users\\Lenovo\\Pictures\\Screenshots\\Screenshot (1).png");
//				Thread.sleep(1000);
//				// id
//				driver.findElement(By.id("patient_master_patient_questnr_value_details_attributes_5_result_value"))
//						.sendKeys("C:\\Users\\Lenovo\\Pictures\\Screenshots\\Screenshot (2).png");
//				Thread.sleep(1000);
		// height
		driver.findElement(By.cssSelector("input#Cms_")).sendKeys("180");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// weight
		driver.findElement(By.xpath("//input[@placeholder='kgs']")).sendKeys("70");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// submit
		driver.findElement(By.id("update_submit")).click();
		Thread.sleep(3000);

//		// clicking on the edit profile
//		driver.findElement(By.xpath("(//div[@class='nav-wrapper'])[2]/ul/li[6]/a/i")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.cssSelector("input#nmbr")).clear();
//		Thread.sleep(1000);
//		driver.findElement(By.cssSelector("input#nmbr")).sendKeys("8888139999");
//		Thread.sleep(1000);
//		// clicking on the dropdown
//		driver.findElement(By.xpath("(//span[@class='selection'])[6]")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
//		driver.findElement(By.xpath("//li[text()='NanoHealth-HYD']")).click();
//		Thread.sleep(1000);
//		// submit
//		driver.findElement(By.cssSelector("input#update_submit")).click();
//		Thread.sleep(2000);

		// clicking on the advance
		driver.findElement(
				By.xpath("//div[@class='invoice_container patientLoadBalance']/a[contains(text(),'Advance: ')]"))
				.click();
		Thread.sleep(2000);
		// entering amount
		driver.findElement(By.cssSelector("input#load_amount")).sendKeys("10000");
		Thread.sleep(1000);
		WebElement other = driver.findElement(By.xpath("//label[text()='Other']"));
		other.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// selecting phonepe
		driver.findElement(By.xpath("//li[text()='PhonePe']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering other transaction id
		driver.findElement(By.cssSelector("input#other_txn_id")).sendKeys("123456");
		Thread.sleep(1000);
		// clicking on the save
		driver.findElement(By.cssSelector("input#save")).click();
		Thread.sleep(2000);

		// clicking on the ipprocedures
//		Actions action = new Actions(driver);
//		action.moveToElement(driver.findElement(By.xpath("//div[@class='upld_dropdown_ip']"))).build().perform();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
//		action.moveToElement(driver.findElement(By.xpath("(//div[@class='upld_dropdown_ip']/div/a)[1]"))).click()
//				.build().perform();
//		Thread.sleep(2000);
		driver.findElement(By.cssSelector("a.btn-loader.btn.ip_srvc_btn")).click();
		Thread.sleep(2000);

		// self
		WebElement self = driver.findElement(By.xpath("//label[text()='Self']"));
		self.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//span[@class='selection'])[3]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='Single Room']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//span[@class='selection'])[4]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='Dr. NH Doctor']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// selecting the surgery
		WebElement mgnt = driver.findElement(By.xpath("//label[text()='Medical Management']"));
		mgnt.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//span[@class='selection'])[7]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='NH_IP Ward']")).click();
		Thread.sleep(2000);
		// submit
		driver.findElement(By.cssSelector("input#update_submit")).click();
		Thread.sleep(3000);
		driver.navigate().refresh();
		Thread.sleep(3000);
		// booking on the ipprocedure
		driver.findElement(By.xpath("//div[@class='bkng_services_prfl']/div/a[7]/img")).click();
		Thread.sleep(2000);

		/*
		 * Robot robot1 = new Robot(); for(int i=0; i<=1; i++) {
		 * robot1.keyPress(KeyEvent.VK_ALT); robot1.keyPress(KeyEvent.VK_LEFT);
		 * robot1.keyRelease(KeyEvent.VK_LEFT); robot1.keyRelease(KeyEvent.VK_ALT);
		 * Thread.sleep(1000); } driver.navigate().refresh(); Thread.sleep(2000);
		 */
		// clicking on the ipprocedures
		// Actions action2 = new Actions(driver);
		// action2.moveToElement(driver.findElement(By.xpath("//div[@class='upld_dropdown_ip']"))).build().perform();
		// driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// action2.moveToElement(driver.findElement(By.xpath("(//div[@class='upld_dropdown_ip']/div/a)[1]"))).click().build().perform();
		// Thread.sleep(2000);
		// adding procedures
		driver.findElement(By.xpath("(//i[text()='add'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//i[text()='add'])[2]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//i[text()='add'])[4]")).click();
		Thread.sleep(2000);
		// remove
		driver.findElement(By.xpath("(//i[text()='remove'])[6]")).click();
		Thread.sleep(2000);
		// checkout
		driver.findElement(By.xpath("//a[text()='Checkout']")).click();
		Thread.sleep(2000);
		// admission date
		driver.findElement(By.id("in_patient_detail_admission_dt")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//td[@class='is-today']")).click();
		Thread.sleep(1000);
		// admission time
		driver.findElement(By.name("in_patient_detail[admission_time]")).click();
		Thread.sleep(1000);
		// 11
		driver.findElement(By.xpath("(//div[@class='timepicker-dial timepicker-hours'])[2]/div[11]")).click();
		Thread.sleep(1000);
		// am
		driver.findElement(By.xpath("(//div[@class='timepicker-span-am-pm'])[2]/div[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// 30mins
		driver.findElement(By.xpath("//div[@class='timepicker-dial timepicker-minutes']/div[7]")).click();
		Thread.sleep(2000);
		// ok
		driver.findElement(By.xpath("(//div[@class='confirmation-btns'])[2]/button[1]")).click();
		Thread.sleep(1000);
		// discharge date
		driver.findElement(By.id("in_patient_detail_planned_discharge_dt")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='28'])[1]")).click();
		Thread.sleep(1000);
		// discharge time
		driver.findElement(By.id("discharge_time")).click();
		Thread.sleep(1000);
		// 6
		driver.findElement(By.xpath("(//div[@class='timepicker-dial timepicker-hours'])[4]/div[6]")).click();
		Thread.sleep(1000);
		// PM
		driver.findElement(By.xpath("(//div[@class='timepicker-span-am-pm'])[5]/div[2]")).click();
		Thread.sleep(1000);
		// 30mins
		driver.findElement(By.xpath("(//div[@class='timepicker-dial timepicker-minutes'])[2]/div[7]")).click();
		Thread.sleep(2000);
		// ok
		driver.findElement(By.xpath("(//div[@class='confirmation-btns'])[5]/button[2]")).click();
		Thread.sleep(2000);
		// conitnue
		driver.findElement(By.id("continue-btn")).click();
		Thread.sleep(2000);
		Robot robot11 = new Robot();
		for (int i = 0; i <= 2; i++) {
			robot11.keyPress(KeyEvent.VK_CONTROL);
			robot11.keyPress(KeyEvent.VK_SUBTRACT);
			robot11.keyRelease(KeyEvent.VK_SUBTRACT);
			robot11.keyRelease(KeyEvent.VK_CONTROL);
		}
		Thread.sleep(1000);
		// driver.findElement(By.xpath("(//a[text()='Dr. sn eha'])[1]")).click();
		// Thread.sleep(1000);
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		Robot robot4 = new Robot();
		robot4.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(1000);
		// continue
		driver.findElement(By.id("continue-team")).click();
		Thread.sleep(2000);
		// submit
		driver.findElement(By.id("btn-loader")).click();
		Thread.sleep(2000);
		Robot robot12 = new Robot();
		for (int i = 0; i <= 2; i++) {
			robot12.keyPress(KeyEvent.VK_CONTROL);
			robot12.keyPress(KeyEvent.VK_ADD);
			robot12.keyRelease(KeyEvent.VK_ADD);
			robot12.keyRelease(KeyEvent.VK_CONTROL);
		}
		Thread.sleep(2000);
		// mouse hovering to the ip card - icon
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("(//span[@class='ip_card ip_ico'])[2]"))).build().perform();
		Thread.sleep(2000);
		// clicking on the plus - add services
		driver.findElement(By.xpath("//div[@class='right']/a/i")).click();
		Thread.sleep(2000);
		// clicking on the dropdown
		driver.findElement(By.xpath("(//span[@class='selection'])[3]")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//li[text()='Room & Nursing']")).click();
		Thread.sleep(2000);
		// clicking on the dropdown
		driver.findElement(By.xpath("(//span[@class='selection'])[4]")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//li[text()='Room']")).click();
		Thread.sleep(3000);
		// clicking on the dropdown
		driver.findElement(By.xpath("(//span[@class='selection'])[7]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Test room']")).click();
		Thread.sleep(3000);
		// clicking on the dropdown
		// driver.findElement(By.xpath("(//span[@class='selection'])[8]")).click();
		// Thread.sleep(1000);
		// driver.findElement(By.xpath("//li[text()='101']")).click();
		// Thread.sleep(3000);
		// selecting the bed
		WebElement a = driver.findElement(By.xpath("//li[text()='101A']"));
		a.click();
//		Robot robot15 = new Robot();
//		robot15.keyPress(KeyEvent.VK_DOWN);
//		Thread.sleep(1000);
//		robot15.keyPress(KeyEvent.VK_ENTER);
//		Thread.sleep(1000);
		// clicking on the dropdown
		// driver.findElement(By.xpath("(//span[@class='selection'])[9]")).click();
		// Thread.sleep(1000);
//		WebElement bed = driver.findElement(By.xpath("//li[text()='101A']"));
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("arguments[0].click();", bed);
		Thread.sleep(3000);
		// selecting the date
		driver.findElement(By.id("in_patient_detail_admission_dt")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]/button")).click();
		Thread.sleep(1000);

		// clicking on the time - admission time
//		driver.findElement(By.id("admission_time")).click();
//		Thread.sleep(1000);

		// days
		driver.findElement(By.id("in_patient_detail_admitted_days")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.id("in_patient_detail_admitted_days")).sendKeys("3");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.id("in_patient_detail_admitted_days")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		Robot robot14 = new Robot();
		robot14.keyPress(KeyEvent.VK_TAB);
		Thread.sleep(2000);
		// clicking on the assign button
		driver.findElement(By.xpath("//input[@value='Assign']")).click();
		Thread.sleep(3000);
		// clicking on the submit button
		driver.findElement(By.id("btn-loader")).click();
		Thread.sleep(3000);

		Robot robot3 = new Robot();
		robot3.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		// radio - cash
		WebElement cash = driver.findElement(By.xpath("//label[text()='Redeem']"));
		cash.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		// entering the amount
//		driver.findElement(By.id("advance_field")).sendKeys("10000");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
//		// receipt comments icon
//		driver.findElement(
//				By.xpath("/html/body/main/div[1]/div[2]/div/div/div/form/div[6]/div[2]/div[4]/span[3]/span[1]/i"))
//				.click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		driver.findElement(By.id("payment_cmnt")).sendKeys("test payment comment");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		driver.findElement(By.xpath("/html/body/main/div[1]/div[2]/div/div/div/div[4]/div/div[3]/div/a")).click();
//		Thread.sleep(1000);
		// submit
		driver.findElement(By.id("bookNowBtn")).click();
		Thread.sleep(2000);
		// invoice ip
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[1]/div[1]/div/div[1]/a/img")).click();
		Thread.sleep(2000);
		// receipt
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[6]/div[2]/div[2]/a")).click();
		Thread.sleep(2000);
		// total advane
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[6]/div[3]/div[1]/strong/span/a/img"))
				.click();
		Thread.sleep(2000);
		// print
		driver.findElement(By.xpath("(//i[text()='print'])[1]")).click();
		Thread.sleep(2000);
		// share invoice
		driver.findElement(By.xpath("(//a[text()='Share Invoice'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("emails")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("phone")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("emails")).sendKeys("sunil.kommayella@nanohealth.in");
		Thread.sleep(2000);
		// submit
		driver.findElement(By.xpath("/html/body/main/div/div[12]/div/div[2]/form/div[2]/input")).click();
		Thread.sleep(18000);
		// clicking on the patient name
		driver.findElement(By.xpath("//a[text()='Test Dischargesummary']")).click();
		Thread.sleep(2000);
		// mouse hovering to the assign room
		Actions action1 = new Actions(driver);
		action1.moveToElement(driver.findElement(By.xpath("//div[@class='bkng_services_prfl']/div/a[8]"))).build()
				.perform();
		Thread.sleep(2000);

//		WebElement pp = driver.findElement(By.xpath("//a[text()='Demo Dischargesummary']"));
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("arguments[0].click();", pp);
//		Thread.sleep(2000);
//		// assign room
//		driver.findElement(By.xpath("//div[@class='bkng_services_prfl']/div/a[7]")).click();
//		Thread.sleep(2000);
//		// selecting the room
//		driver.findElement(By.xpath("//li[text()='108']")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		driver.findElement(By.xpath("//li[text()='108B']")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.id("in_patient_detail_admitted_days")).clear();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		driver.findElement(By.id("in_patient_detail_admitted_days")).sendKeys("1");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		// clicking on the total price
//		driver.findElement(By.id("total_price")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		// assign
//		driver.findElement(
//				By.xpath("/html/body/main/div/div[2]/div[24]/div/div[2]/div/div/div[3]/form/div/div[9]/input")).click();
//		Thread.sleep(3000);
//		// mouse - hovering to the assign room
//		Actions action1 = new Actions(driver);
//		action1.moveToElement(driver.findElement(By.xpath("//div[@class='bkng_services_prfl']/div/a[7]"))).build()
//				.perform();
//		Thread.sleep(2000);

//		// hover the mouse on Appointments
//		Actions action3 = new Actions(driver);
//		Thread.sleep(1000);
//		action3.moveToElement(driver.findElement(By.id("admin-apmnts"))).build().perform();
//		Thread.sleep(1000);
//		action3.moveToElement(driver.findElement(By.id("admin-rooms"))).click().build().perform();
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		driver.findElement(By.xpath("//li[text()='Single Room']")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		driver.findElement(By.xpath("(//span[@class='selection'])[2]")).click();
//		driver.findElement(By.xpath("//li[text()='108']")).click();
//		Thread.sleep(2000);
//		// search
//		driver.findElement(
//				By.xpath("/html/body/main/div/div[2]/div/div[1]/div/div/form/div/div/div[3]/div/div[1]/div/input"))
//				.click();
//		Thread.sleep(2000);
//		Robot robot5 = new Robot();
//		robot5.keyPress(KeyEvent.VK_PAGE_DOWN);
//		Thread.sleep(2000);
//		robot5.keyPress(KeyEvent.VK_PAGE_UP);
//		Thread.sleep(2000);
//		// reset
//		driver.findElement(By.xpath("//a[text()='Reset']")).click();
//		Thread.sleep(2000);

		// clicking on the cm icon
		driver.findElement(By.xpath("(//div[@class='profile-img'])[1]/img")).click();
		Thread.sleep(2000);
		// clicking on sign out
		driver.findElement(By.xpath("(//i[@class='fa fa-sign-out'])[1]")).click();
		Thread.sleep(5000);
		// navigate to
		driver.navigate().to("https://customer.nanohealthplan.com/users/sign_in");
		// driver.navigate().to("https://nhtestserver.ap-south-1.elasticbeanstalk.com/users/sign_in");
		Thread.sleep(1000);
		// clicking on the login
		// driver.findElement(By.xpath("//a[text()='Login']")).click();
		// Thread.sleep(3000);
		// entering the credentials
		driver.findElement(By.id("user_login")).clear();
		Thread.sleep(1000);
		driver.findElement(By.id("user_login")).sendKeys("dr@yourclinic.com");
		Thread.sleep(1000);
		driver.findElement(By.id("user_password")).clear();
		Thread.sleep(1000);
		driver.findElement(By.id("user_password")).sendKeys("Demo@123");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@value='Sign In']")).click();
		Thread.sleep(2000);
		// clicking on the search
		// driver.findElement(By.id("frst_nm")).sendKeys("8114774321" + Keys.ENTER);
		// Thread.sleep(2000);
		// mouse-hover on the ip patients
		Actions action13 = new Actions(driver);
		action13.moveToElement(driver.findElement(By.id("doctor-iplist"))).build().perform();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		action13.moveToElement(driver.findElement(By.xpath("(//li[@id='doctor-ip-hospital'])[2]/a"))).click().build()
				.perform();
		Thread.sleep(2000);
		// clicking on the patient name
		driver.findElement(By.xpath("//a[text()='Test Dischargesummary']")).click();
		Thread.sleep(2000);
		// clicking on the discharge summary
		String parentwind = driver.getWindowHandle();
		driver.findElement(By.xpath("//a[text()='Discharge Summary']")).click();
		Thread.sleep(3000);
		Set<String> childwind = driver.getWindowHandles();
		for (String handle : childwind) {
			if (!handle.equals(parentwind)) {
				// driver.switchTo().window(parentwind);
				Thread.sleep(2000);
			}
		}

	}

	@Test(priority = 1)
	public void dissum() throws Exception {
		// provisional diagnosis
		driver.findElement(By
				.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[1]/div[1]/div/div[2]/textarea"))
				.sendKeys("test demo");
		Thread.sleep(1000);
		// comorbidity
		driver.findElement(By.id("doctor_visit_comorbidity")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("doctor_visit_comorbidity")).sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// duration
		driver.findElement(By.xpath("(//input[@name='doctor_visit[comorbidity][][dur]'])[1]")).sendKeys("2");
		Thread.sleep(1000);

		// clicking on the notes
		driver.findElement(By.xpath("(//i[text()='arrow_drop_down_circle'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		// entering the notes
		driver.findElement(By.xpath("(//input[@name='doctor_visit[comorbidity][][note]'])[1]")).sendKeys("test1");
		Thread.sleep(1000);
		// clicking on the notes again to close
		driver.findElement(By.xpath("(//i[text()='arrow_drop_down_circle'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("doctor_visit_comorbidity")).click();
		Thread.sleep(2000);
		Robot robot = new Robot();
		for (int i = 0; i <= 2; i++) {
			robot.keyPress(KeyEvent.VK_RIGHT);
			Thread.sleep(1000);
		}
		for (int i = 0; i <= 2; i++) {
			robot.keyPress(KeyEvent.VK_LEFT);
			Thread.sleep(1000);
		}
		robot.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(1000);
		// duration
		driver.findElement(By.xpath("(//input[@name='doctor_visit[comorbidity][][dur]'])[2]")).sendKeys("2");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the dropdown
		driver.findElement(By.xpath(
				"/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[1]/div[2]/div/div[1]/div[2]/div[4]/span/span[1]/span/span[1]"))
				.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// years
		driver.findElement(By.xpath("//li[text()='Years']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the notes
		driver.findElement(By.xpath("(//i[text()='arrow_drop_down_circle'])[2]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the notes
		driver.findElement(By.xpath("(//input[@name='doctor_visit[comorbidity][][note]'])[2]")).sendKeys("test2");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the notes again to close
		driver.findElement(By.xpath("(//i[text()='arrow_drop_down_circle'])[2]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// comorbidity
		driver.findElement(By.id("doctor_visit_comorbidity")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("doctor_visit_comorbidity")).sendKeys("oral");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("doctor_visit_comorbidity")).sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// duration
		driver.findElement(By.xpath("(//input[@name='doctor_visit[comorbidity][][dur]'])[3]")).sendKeys("2");
		Thread.sleep(1000);
		// removing last added comorbidity
		driver.findElement(By.xpath(
				"/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[1]/div[2]/div/div[1]/div[3]/div[6]/div/i"))
				.click();
		Thread.sleep(2000);
	}

	@Test(priority = 2)
	public void Patienthistory() throws Exception {
		// entering the pat.his.
		driver.findElement(
				By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[3]/div/div[2]/textarea"))
				.sendKeys("demo");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(
				By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[3]/div/div[2]/textarea"))
				.sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(
				By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[3]/div/div[2]/textarea"))
				.sendKeys("demo1");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(
				By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[3]/div/div[2]/textarea"))
				.sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(
				By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[3]/div/div[2]/textarea"))
				.sendKeys("demo2");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(
				By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[3]/div/div[2]/textarea"))
				.sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(
				By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[3]/div/div[2]/textarea"))
				.sendKeys("demo3");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Robot robot = new Robot();
		for (int i = 0; i <= 2; i++) {
			robot.keyPress(KeyEvent.VK_UP);
			Thread.sleep(1000);
		}
	}

	@Test(priority = 3)
	public void screensizereduce() throws Exception {
		Robot robot = new Robot();
		for (int i = 0; i <= 2; i++) {
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_SUBTRACT);
			robot.keyRelease(KeyEvent.VK_SUBTRACT);
			robot.keyRelease(KeyEvent.VK_CONTROL);
		}
	}

	@Test(priority = 4)
	public void Complanints() throws Exception {
		Thread.sleep(2000);
		// adding reason
		driver.findElement(By.id("doctor_visit_complaints")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("doctor_visit_complaints")).sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// duration
		driver.findElement(By.xpath("(//input[@name='doctor_visit[complaints][][dur]'])[1]")).sendKeys("2");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// dropdwon
		driver.findElement(By.xpath(
				"/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[4]/div/div[1]/div/div[4]/span/span[1]/span/span[1]"))
				.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// years
		driver.findElement(By.xpath("//li[text()='Years']")).click();
		Thread.sleep(1000);
		// adding reason
		driver.findElement(By.id("doctor_visit_complaints")).click();
		Thread.sleep(2000);
		Robot robot = new Robot();
		for (int i = 0; i <= 2; i++) {
			robot.keyPress(KeyEvent.VK_RIGHT);
			Thread.sleep(1000);
		}
		for (int i = 0; i <= 2; i++) {
			robot.keyPress(KeyEvent.VK_LEFT);
			Thread.sleep(1000);
		}
		robot.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(1000);
		// duration
		driver.findElement(By.xpath("(//input[@name='doctor_visit[complaints][][dur]'])[2]")).sendKeys("2");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// dropdwon
		driver.findElement(By.xpath(
				"/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[4]/div/div[1]/div[2]/div[4]/span/span[1]/span/span[1]"))
				.click();
		Thread.sleep(1000);
		// years
		driver.findElement(By.xpath("//li[text()='Years']")).click();
		Thread.sleep(2000);
		// adding reason
		driver.findElement(By.id("doctor_visit_complaints")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("doctor_visit_complaints")).sendKeys("pain");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("doctor_visit_complaints")).sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// duration
		driver.findElement(By.xpath("(//input[@name='doctor_visit[complaints][][dur]'])[3]")).sendKeys("200");
		Thread.sleep(1000);
		// removing last one
		driver.findElement(By.xpath(
				"/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[4]/div/div[1]/div[3]/div[5]/div/i"))
				.click();
		Thread.sleep(2000);
	}

	@Test(priority = 5)
	public void medications() throws Exception {
		// hsptl.course
		driver.findElement(
				By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[5]/div/div[2]/textarea"))
				.sendKeys("test course");
		Thread.sleep(2000);
		Robot robot = new Robot();
		for (int i = 0; i <= 0; i++) {
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_SUBTRACT);
			robot.keyRelease(KeyEvent.VK_SUBTRACT);
			robot.keyRelease(KeyEvent.VK_CONTROL);
		}
	}

	@Test(priority = 6)
	public void medicationduringhospitialized() throws Exception {
		// clicking on the add plus
		driver.findElement(By.xpath("(//i[text()='add'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath(
				"/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[6]/div/div[2]/div/div[1]/div/div/div[2]/div/input[1]"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath(
				"/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[6]/div/div[2]/div/div[1]/div/div/div[14]/div/ul/li[1]/div/div[2]/a"))
				.click();
		Thread.sleep(2000);
		Robot robot = new Robot();
		for (int i = 0; i <= 0; i++) {
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_SUBTRACT);
			robot.keyRelease(KeyEvent.VK_SUBTRACT);
			robot.keyRelease(KeyEvent.VK_CONTROL);
		}
		// clicking on the add plus
		driver.findElement(By.xpath("(//i[text()='add'])[1]")).click();
		Thread.sleep(1000);
		// clicking on another medicine
		driver.findElement(By.xpath(
				"/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[6]/div/div[2]/div/div[1]/div[2]/div/div[2]/div/input[1]"))
				.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath(
				"/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[6]/div/div[2]/div/div[1]/div[2]/div/div[14]/div/ul/li[1]/div/div[2]/a"))
				.click();
		Thread.sleep(1000);
		// condition on discharge
		driver.findElement(
				By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[7]/div/div[2]/textarea"))
				.sendKeys("good");
		Thread.sleep(1000);
		Robot robot1 = new Robot();
		robot1.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		// vitals
		// bp
		driver.findElement(By.id("bp-s")).sendKeys("128");
		driver.findElement(By.id("bp-d")).sendKeys("80");
		// pulse
		driver.findElement(
				By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[10]/div[2]/div/input[2]"))
				.sendKeys("100");
		// height
		driver.findElement(
				By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[10]/div[3]/div/input[2]"))
				.sendKeys("180");
		// weight
		driver.findElement(
				By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[10]/div[4]/div/input[2]"))
				.sendKeys("78");
		// temp
		driver.findElement(
				By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[10]/div[5]/div/input[2]"))
				.sendKeys("102");
		// sp02
		driver.findElement(
				By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[10]/div[6]/div/input[2]"))
				.sendKeys("50");
		Thread.sleep(1000);
		// advice on discharge
		driver.findElement(
				By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[19]/div/div[2]/textarea"))
				.sendKeys("Test advice");
		Thread.sleep(2000);
	}

	@Test(priority = 7)
	public void medicationondischarge() throws Exception {
		// medicine()
		Robot robot = new Robot();
		for (int i = 0; i <= 1; i++) {
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_ADD);
			robot.keyRelease(KeyEvent.VK_ADD);
			robot.keyRelease(KeyEvent.VK_CONTROL);

		}
		Thread.sleep(2000);
		robot.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[20]/div/div[2]/div/div[1]/div/div/div[1]/div/img")).click();
		// Thread.sleep(2000);
		// driver.findElement(By.id("brand_master_brand_name")).sendKeys("Demobrand01");
		// Thread.sleep(1000);
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/b/b/div[5]/form/div/div[2]/div[1]/input")).click();
		// Thread.sleep(1000);
		// driver.findElement(By.xpath("(//li//span[text()='Tablet'])[1]")).click();
		// Thread.sleep(1000);
		// driver.findElement(By.id("brand_master_brand_desc")).sendKeys("test
		// demobrand0");
		// Thread.sleep(2000);
		// driver.findElement(By.xpath("(//input[@name='commit'])[1]")).click();
		// Thread.sleep(2000);
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[20]/div/div[2]/div/div[1]/div/div/div[3]/div[1]/div[1]/div/input")).click();
		// Robot robot2 = new Robot();
		// for(int i=0; i<=2; i++) {
		// robot2.keyPress(KeyEvent.VK_DOWN);
		// Thread.sleep(1000);
		// }
		// robot2.keyPress(KeyEvent.VK_ENTER);
		// Thread.sleep(2000);
		// route
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[20]/div/div[2]/div/div[1]/div/div/div[4]/div/span/span[1]/span")).click();
		// Thread.sleep(2000);
		// driver.findElement(By.xpath("//li[text()='Oral']")).click();
		// Thread.sleep(2000);
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[20]/div/div[2]/div/div[1]/div/div/div[5]/div/span/span[1]/span")).click();
		// Thread.sleep(2000);
		// driver.findElement(By.xpath("//li[text()='After Food']")).click();
		// Thread.sleep(2000);
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[20]/div/div[2]/div/div[1]/div/div/div[6]/div/input")).sendKeys("d");
		// Thread.sleep(2000);
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[20]/div/div[2]/div/div[1]/div/div/div[6]/div/input")).sendKeys(Keys.DOWN);
		// Thread.sleep(2000);
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[20]/div/div[2]/div/div[1]/div/div/div[6]/div/input")).sendKeys(Keys.ENTER);
		// Thread.sleep(2000);
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[20]/div/div[2]/div/div[1]/div/div/div[7]/div/input")).sendKeys("20");
		// Thread.sleep(2000);
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[20]/div/div[2]/div/div[1]/div/div/div[8]/div/span/span[1]/span/span[1]")).click();
		// Thread.sleep(2000);
		// driver.findElement(By.xpath("//li[text()='Week']")).click();
		// Thread.sleep(2000);
		driver.findElement(By.xpath(
				"/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[20]/div/div[2]/div/div[1]/div/div/div[2]/div/input[1]"))
				.click();
		Thread.sleep(2000);
		Robot robot1 = new Robot();
		robot1.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(2000);
		// notes clicking
		driver.findElement(By.xpath("(//a[@class='show_note show_note_0']/img)[1]")).click();
		Thread.sleep(1000);

		// salt details
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[20]/div/div[2]/div/div[1]/div/div/div[13]/div/input")).sendKeys("TSD");
		// Thread.sleep(1000);
		// notes
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[20]/div/div[2]/div/div[1]/div/div/div[14]/div/input")).sendKeys("notes1");
		// driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// notes clicking again to close
		driver.findElement(By.xpath("(//a[@class='show_note show_note_0']/img)[2]")).click();
		Thread.sleep(1000);
		// adding another medicine
		driver.findElement(By.xpath("(//i[text()='add'])[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath(
				"/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[20]/div/div[2]/div/div[1]/div[2]/div/div[2]/div/input[1]"))
				.click();
		Thread.sleep(1000);
		Robot robot3 = new Robot();
		robot3.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(1000);
		// notes
		driver.findElement(By.xpath(
				"/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[20]/div/div[2]/div/div[1]/div[2]/div/div[10]/a/img[1]"))
				.click();
		Thread.sleep(1000);
		// notes clicking again to close
		driver.findElement(By.xpath(
				"/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[20]/div/div[2]/div/div[1]/div[2]/div/div[10]/a/img[2]"))
				.click();
		Thread.sleep(1000);
		// adding another medicine
		driver.findElement(By.xpath(
				"/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[20]/div/div[2]/div/div[1]/div[3]/div/div[2]/div/input[1]"))
				.click();
		Thread.sleep(5000);
		Robot robot4 = new Robot();
		for (int i = 0; i <= 2; i++) {
			robot4.keyPress(KeyEvent.VK_RIGHT);
			Thread.sleep(1000);
		}
		Robot robot5 = new Robot();
		for (int i = 0; i <= 2; i++) {
			robot5.keyPress(KeyEvent.VK_LEFT);
			Thread.sleep(1000);
		}
		robot5.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(1000);

		// removing last added medicine
		driver.findElement(By.xpath("(//i[@class='fa fa-times-circle'])[5]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//i[@class='fa fa-times-circle'])[4]")).click();
		Thread.sleep(1000);
		Robot robot6 = new Robot();
		robot6.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);

	}

	@Test(enabled = false)
	public void notes() throws Exception {
		// clicking on the plus
		driver.findElement(By.xpath("(//i[text()='add'])[3]")).click();
		Thread.sleep(1000);
		// entering note 1
		driver.findElement(By.xpath("(//input[@class='bip_input new_lifestyle_text'])[1]")).sendKeys("notes1");
		Thread.sleep(1000);
		// clicking on the plus
		driver.findElement(By.xpath("(//i[text()='add'])[3]")).click();
		Thread.sleep(1000);
		// entering note 2
		driver.findElement(By.xpath("(//input[@class='bip_input new_lifestyle_text'])[2]")).sendKeys("notes2");
		Thread.sleep(1000);
		// clicking on the plus
		driver.findElement(By.xpath("(//i[text()='add'])[3]")).click();
		Thread.sleep(1000);
		// entering note 3
		driver.findElement(By.xpath("(//input[@class='bip_input new_lifestyle_text'])[3]")).sendKeys("notes3");
		Thread.sleep(1000);
		// removing note 3
		driver.findElement(By.xpath("(//i[text()='remove'])[3]")).click();
		Thread.sleep(1000);
	}

	@Test(priority = 8)
	public void labsandprocedures() throws Exception {
		// PROCEDURES
		Robot robot6 = new Robot();
		robot6.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		driver.findElement(By.id("packages_input")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("packages_input")).sendKeys("covid");
		Thread.sleep(1000);
		Robot robot2 = new Robot();
		robot2.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(1000);
		driver.findElement(By.id("packages_input")).click();
		Thread.sleep(2000);
		Robot robot3 = new Robot();
		robot3.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(1000);
		driver.findElement(By.xpath("//a[text()='Diabetes Prevention Program']")).click();
		Thread.sleep(2000);
		Robot robot4 = new Robot();
		robot4.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(1000);
		// removing
		driver.findElement(By.xpath(
				"/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[22]/div[2]/div/div[1]/div/div[4]/i"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath(
				"/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[22]/div[2]/div/div[1]/div/div[3]/i"))
				.click();
		Thread.sleep(1000);
		// clicking on the labs
		driver.findElement(By.id("recommended_lab_input_helper")).click();
		Thread.sleep(1000);
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(1000);
		driver.findElement(By.xpath("//a[text()='FBS']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//a[text()='Lipid Profile']")).click();
		Thread.sleep(1000);
		// clicking on the labs
		driver.findElement(By.id("recommended_lab_input_helper")).click();
		Thread.sleep(1000);
		Robot robot1 = new Robot();
		robot1.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(1000);
		// removing
		driver.findElement(By.xpath(
				"/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[22]/div[1]/div/div[1]/div/div[4]/i"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath(
				"/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[22]/div[1]/div/div[1]/div/div[3]/i"))
				.click();
		Thread.sleep(1000);
		// clicking on the request
		driver.findElement(By.xpath("//a[text()='Request']")).click();
		Thread.sleep(1000);
		// request
		driver.findElement(By.id("requestLabs")).click();
		Thread.sleep(2000);
		Robot robot5 = new Robot();
		robot5.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);

		// next visit type
		WebElement video = driver.findElement(By.xpath("//label[text()='Tele-consultation']"));
		video.click();
		Thread.sleep(2000);
		// next visit duration
		driver.findElement(By.id("doctor_visit_nxt_vst_dur")).sendKeys("20");
		Thread.sleep(1000);
		// comments
		driver.findElement(By.id("prescriptionComments")).sendKeys("test comments");
		Thread.sleep(2000);
		// save as draft
		driver.findElement(By.xpath("(//input[@name='create'])[1]")).click();
		Thread.sleep(2000);

		// clicking on the dis summary again
		driver.findElement(By.xpath("//a[text()='Discharge Summary']")).click();
		Thread.sleep(2000);

		// page down
		Robot robot7 = new Robot();
		for (int i = 0; i <= 1; i++) {
			robot7.keyPress(KeyEvent.VK_PAGE_DOWN);
			Thread.sleep(1000);
		}

		// clicking on the save
		driver.findElement(By.xpath("(//input[@name='create'])[2]")).click();
		Thread.sleep(3000);
		// page down
		Robot robot17 = new Robot();
		for (int i = 0; i <= 1; i++) {
			robot17.keyPress(KeyEvent.VK_PAGE_DOWN);
			Thread.sleep(1000);
		}

	}

	@Test(priority = 9)
	public void sharing() throws Exception {
		// without header & footer pdf
		driver.findElement(By.xpath("//a[@data-tooltip='Print Without Header & Footer']")).click();
		Thread.sleep(2000);
		// with header & footer pdf
		String parentwind = driver.getWindowHandle();
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div[2]/a[2]/img")).click();
		Thread.sleep(2000);
		Set<String> childwind = driver.getWindowHandles();
		for (String handle : childwind) {
			if (!handle.equals(parentwind)) {
				Thread.sleep(1000);
				driver.switchTo().window(parentwind);
				Thread.sleep(2000);
			}
		}
		Thread.sleep(1000);
		// sharing
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div[2]/a[3]/img")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("emails")).clear();
		driver.findElement(By.id("phone")).clear();
		Thread.sleep(1000);
		driver.findElement(By.id("emails")).sendKeys("sunil.kommayella@nanohealth.in");
		Thread.sleep(1000);
		// submit
		driver.findElement(By.xpath("(//input[@name='commit'])[2]")).click();
		Thread.sleep(18000);
		// edit
		driver.findElement(By.xpath("//a[text()='Edit']")).click();
		Thread.sleep(2000);
		// pagedown
		Robot robot = new Robot();
		for (int i = 0; i <= 1; i++) {
			robot.keyPress(KeyEvent.VK_PAGE_DOWN);
			Thread.sleep(1000);
		}
		// next visit duration
		driver.findElement(By.id("doctor_visit_nxt_vst_dur")).clear();
		Thread.sleep(1000);
		driver.findElement(By.id("doctor_visit_nxt_vst_dur")).sendKeys("30");
		Thread.sleep(2000);
		// clicking on the save
		driver.findElement(By.id("saveBtn")).click();
		Thread.sleep(3000);

		// without header & footer pdf
		driver.findElement(By.xpath("//a[@data-tooltip='Print Without Header & Footer']")).click();
		Thread.sleep(2000);
		// with header & footer pdf
		String parentwind1 = driver.getWindowHandle();
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div[2]/a[2]/img")).click();
		Thread.sleep(2000);
		Set<String> childwind1 = driver.getWindowHandles();
		for (String handle : childwind1) {
			if (!handle.equals(parentwind1)) {
				Thread.sleep(1000);
				driver.switchTo().window(parentwind1);
				Thread.sleep(2000);
			}
		}
		Thread.sleep(1000);
		// sharing
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div[2]/a[3]/img")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("emails")).clear();
		driver.findElement(By.id("phone")).clear();
		Thread.sleep(1000);
		driver.findElement(By.id("emails")).sendKeys("sunil.kommayella@nanohealth.in");
		Thread.sleep(1000);
		// submit
		driver.findElement(By.xpath("(//input[@name='commit'])[2]")).click();
		Thread.sleep(10000);
		Robot robot2 = new Robot();
		robot2.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		// close
		driver.findElement(By.xpath("//a[text()='Close']")).click();
		Thread.sleep(3000);

//		// history
//		driver.findElement(By.id("patientHistoryBtn")).click();
//		Thread.sleep(1000);
//		// clicking on the dischare summary
//		//driver.findElement(By.xpath("(//span[text()='Discharge Summary'])[1]")).click();
//		//Thread.sleep(2000);
//		String parentwind1String = driver.getWindowHandle();
//		driver.findElement(By.xpath("//ul[@class='collapsible outer_collapsible last_collapsible']/li[1]/div/a[1]/img"))
//				.click();
//		Thread.sleep(2000);
//		Set<String> childwind1Strings = driver.getWindowHandles();
//		for (String handle : childwind1Strings) {
//			if (!handle.equals(parentwind1String)) {
//				Thread.sleep(1000);
//				driver.switchTo().window(parentwind1String);
//				Thread.sleep(2000);
//			}
//		}
//		// without header & footer
//		driver.findElement(By.xpath("//ul[@class='collapsible outer_collapsible last_collapsible']/li[1]/div/a[2]/img"))
//				.click();
//		Thread.sleep(2000);
//		// share
//		driver.findElement(By.xpath("//ul[@class='collapsible outer_collapsible last_collapsible']/li[1]/div/a[3]/img"))
//				.click();
//		Thread.sleep(2000);
//		driver.findElement(By.id("emails")).clear();
//		driver.findElement(By.id("phone")).clear();
//		Thread.sleep(1000);
//		driver.findElement(By.id("emails")).sendKeys("sunil.kommayella@nanohealth.in");
//		Thread.sleep(1000);
//		// submit
//		driver.findElement(By.xpath("/html/body/main/div[1]/div[2]/div[25]/div/div[2]/form/div[2]/input")).click();
//		Thread.sleep(5000);
		// clicking on the profile
		driver.findElement(By.xpath("(//div[@class='profile-img'])/img[1]")).click();
		Thread.sleep(1000);
		// signout
		driver.findElement(By.xpath("(//i[@class='fa fa-sign-out'])[1]")).click();
		Thread.sleep(3000);
		driver.navigate().to("https://customer.nanohealthplan.com/users/sign_in");
		// driver.navigate().to("https://nhtestserver.ap-south-1.elasticbeanstalk.com/users/sign_in");
		Thread.sleep(2000);
		driver.findElement(By.id("user_login")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("user_login")).sendKeys("sunilcm@gmail.com");
		driver.findElement(By.id("user_password")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("user_password")).sendKeys("Demo@1234");
		// driver.findElement(By.xpath("/html/body/main/div[2]/div/div/div[2]/form/div[2]/i[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.name("commit")).click();
		Thread.sleep(1000);
		// selecting Role clicking on Clinic manager Role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[2]/div/div/div/div[2]")).click();
		Thread.sleep(2000);
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.id("admin-reports"))).build().perform();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		action.moveToElement(driver.findElement(By.id("admin-list-patients"))).click().build().perform();
		Thread.sleep(3000);
		// clicking on the patient name
		driver.findElement(By.xpath("//a[text()='Test Dischargesummary']")).click();
		Thread.sleep(2000);
		// clicking on the history
		driver.findElement(By.id("patientHistoryBtn")).click();
		Thread.sleep(1000);
		Robot robot4 = new Robot();
		robot4.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		// clicking on the discharge summary
		driver.findElement(By.xpath("//div[@class='row']/span[text()='Discharge Summary']")).click();
		Thread.sleep(2000);
		// clicking on the print header & footer
		driver.findElement(By.xpath("(//a[@data-tooltip='Print With Header & Footer'])[1]")).click();
		Thread.sleep(2000);
		Thread.sleep(1000);
		Robot robot14 = new Robot();
		robot14.keyPress(KeyEvent.VK_CONTROL);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		robot4.keyPress(KeyEvent.VK_W);
		Thread.sleep(1000);
		// clicking on the print without header & footer
		driver.findElement(By.xpath("(//a[@data-tooltip='Print Without Header & Footer'])[1]")).click();
		Thread.sleep(2000);
		// share invoice
		driver.findElement(By.xpath("(//a[@data-tooltip='Share Prescription'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("emails")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("phone")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("emails")).sendKeys("sunil.kommayella@nanohealth.in");
		Thread.sleep(1000);
		// submit
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div[25]/div/div[2]/form/div[2]/input")).click();
		Thread.sleep(15000);

//		// clicking on the discharge
//		driver.findElement(By.xpath("//div[@class='bkng_services_prfl']/div/a[15]/img")).click();
//		Thread.sleep(1000);
//		// ratings
//		WebElement rate = driver.findElement(By.xpath("//label[text()='5']"));
//		rate.click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		// submit
//		driver.findElement(By.id("update_submit")).click();
//		Thread.sleep(5000);
//		// driver.quit();
	}

	@BeforeClass
	public void login() throws Exception {
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "\\driver\\chromedriver120.exe");
		ChromeOptions co = new ChromeOptions();
		co.addArguments("--remote-allow-origins=*");
		driver = new ChromeDriver(co);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://customer.nanohealthplan.com/users/sign_in");
		// driver.get("https://nhtestserver.ap-south-1.elasticbeanstalk.com/users/sign_in");

		driver.manage().window().maximize();
		driver.findElement(By.id("user_login")).sendKeys("sunilcm@gmail.com");
		driver.findElement(By.id("user_password")).sendKeys("Demo@1234");
		// driver.findElement(By.xpath("/html/body/main/div[2]/div/div/div[2]/form/div[2]/i[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.name("commit")).click();
		Thread.sleep(1000);
		// selecting Role clicking on Clinic manager Role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[10]/div/div/div/div[2]")).click();
		Thread.sleep(2000);
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_WINDOWS);
		robot.keyPress(KeyEvent.VK_ALT);
		robot.keyPress(KeyEvent.VK_R);
		robot.keyRelease(KeyEvent.VK_WINDOWS);
		robot.keyRelease(KeyEvent.VK_ALT);
		robot.keyRelease(KeyEvent.VK_R);
	}

	@AfterClass
	public void quit() {
	}
}
