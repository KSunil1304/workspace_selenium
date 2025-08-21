package Bookings;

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
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class AllServicesBooking {
	WebDriver driver;
	WebDriverWait wait;

	@Test(priority = 0)

	public void Ambulance() throws Exception {
		Thread.sleep(2000);
		driver.findElement(By.id("frst_nm")).sendKeys("Demooppatient" + Keys.ENTER);
		Thread.sleep(2000);
		// clicking on the name
		driver.findElement(By.xpath("//a[text()='Demo Oppatient']")).click();
		Thread.sleep(2000);
		// close for pending amount
		if (driver.findElement(By.xpath("/html/body/main/div/div[2]/div[21]/div/div[1]/span/i")).isDisplayed()) {
			driver.findElement(By.xpath("/html/body/main/div/div[2]/div[21]/div/div[1]/span/i")).click();
			Thread.sleep(1000);
			driver.findElement(By.id("admin-billing-tab")).click();
			// clicking on the delete
			driver.findElement(By.xpath("/html/body/header/div[1]/nav[2]/div/ul/li[7]/a")).click();
			Thread.sleep(1000);
		} else {
			// clicking on the delete
			driver.findElement(By.xpath("/html/body/header/div[1]/nav[2]/div/ul/li[7]/a")).click();
			Thread.sleep(1000);
		}
		// deleteing
		driver.findElement(By.xpath("//button[text()='Confirm!']")).click();
		Thread.sleep(1000);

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
		driver.findElement(By.id("first_name")).sendKeys("Demo");
		driver.findElement(By.id("lst_name")).sendKeys("OPPatient");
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
//		// fathername
//		driver.findElement(By.id("name")).sendKeys("test father");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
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
		Thread.sleep(1000);
		// height
		driver.findElement(By.cssSelector("input#Cms_")).sendKeys("180");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// weight
		driver.findElement(By.xpath("//input[@placeholder='kgs']")).sendKeys("70");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Thread.sleep(2000);
//		// state
//		driver.findElement(By.xpath("(//span[@class='selection'])[6]")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		driver.findElement(By.xpath("//li[text()=' Andhra Pradesh']")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		// country
//		driver.findElement(By.xpath("(//span[@class='selection'])[7]")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		driver.findElement(By.xpath(" //li[text()='India']")).click();
//		Thread.sleep(1000);
//		// referred by
//		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[10]/div[2]/a")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("/html/body/main/div/form/div[3]/div/div[2]/div/div[1]/div/div[3]/div/div"))
//				.click();
//		Thread.sleep(1000);
//		// submit
//		driver.findElement(By.xpath("(//div[@class='modal-footer'])[1]/span")).click();
//		Thread.sleep(1000);
//		// profile picture
//		driver.findElement(By.id("patient_master_patient_questnr_value_details_attributes_4_result_value"))
//				.sendKeys("C:\\Users\\Lenovo\\Pictures\\Screenshots\\Screenshot (1).png");
//		Thread.sleep(1000);
//		// id
//		driver.findElement(By.id("patient_master_patient_questnr_value_details_attributes_5_result_value"))
//				.sendKeys("C:\\Users\\Lenovo\\Pictures\\Screenshots\\Screenshot (2).png");
//		Thread.sleep(1000);
		// submit
		driver.findElement(By.id("update_submit")).click();
		Thread.sleep(3000);

//		// clicking on the edit profile
//		driver.findElement(By.xpath("(//div[@class='nav-wrapper'])[2]/ul/li[6]/a/i")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.id("nmbr")).clear();
//		Thread.sleep(1000);
//		driver.findElement(By.id("nmbr")).sendKeys("8888811111");
//		Thread.sleep(1000);
//		// submit
//		driver.findElement(By.id("update_submit")).click();
//		Thread.sleep(2000);

		// clicking on the ambulance
		driver.findElement(By.cssSelector("div.bkng_services_prfl>div>a:nth-of-type(10)")).click();
		Thread.sleep(3000);
		// selecting the clinic
		driver.findElement(By.xpath("(//h6[text()='Clinic'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// selecting the address
		driver.findElement(By.xpath("(//div[@class='provider-addresses'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the home
		driver.findElement(By.xpath("(//h6[text()='Home'])[2]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// selecting the home
		driver.findElement(By.xpath("(//div[@class='provider-addresses'])[2]")).click();
		Thread.sleep(1000);

		// date-time-selection
		driver.findElement(By.cssSelector("input#appointment_tracking_apmnt_date")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("td.is-today")).click();
		Thread.sleep(1000);
		// slot-time
		driver.findElement(By.cssSelector("input#appointment_tracking_slot_time")).click();
		Thread.sleep(1000);
		// clicking on the ok
		driver.findElement(By.xpath("(//div[@class='confirmation-btns'])[2]/button[text()='Ok']")).click();
		Thread.sleep(1000);

		// continue
		driver.findElement(By.xpath("(//div[@class='step-actions'])[1]/div/div[2]/button[text()='Continue']")).click();
		Thread.sleep(2000);
		// entering the price
		driver.findElement(By.cssSelector("input#appointment_tracking_order_value")).sendKeys("1000");
		Thread.sleep(2000);
		// submit
		driver.findElement(By.id("btn-loader")).click();
		Thread.sleep(2000);
		Robot robot1 = new Robot();
		robot1.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		WebElement cash = driver.findElement(By.xpath("//label[text()='Cash']"));
		cash.click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#advance_field")).sendKeys("1000");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the comment
		driver.findElement(By.cssSelector("i#paymentComment")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// comment
		driver.findElement(By.cssSelector("textarea#payment_cmnt")).sendKeys("test receipt comment 1");
		Thread.sleep(1000);
		// submit
		driver.findElement(By.cssSelector("a.modal-close.btn.green.right.payCmntOk")).click();
		Thread.sleep(1000);
		// submit
		driver.findElement(By.cssSelector("button#bookNowBtn")).click();
		Thread.sleep(2000);
		// clicking on the appointment id
		driver.findElement(By.xpath("(//div[@class='row summary'])[1]/div[2]/a")).click();
		Thread.sleep(2000);
		Robot robot3 = new Robot();
		for (int i = 0; i < 4; i++) {
			robot3.keyPress(KeyEvent.VK_CONTROL);
			robot3.keyPress(KeyEvent.VK_SUBTRACT);
			robot3.keyRelease(KeyEvent.VK_SUBTRACT);
			robot3.keyRelease(KeyEvent.VK_CONTROL);
		}
		Thread.sleep(1000);
		// proforma invoice
		driver.findElement(By.xpath("(//div[@class='price-block'])[1]/div[1]/div[2]/a[2]")).click();
		Thread.sleep(1000);
		// clicking on the view
		driver.findElement(By.xpath("(//a[text()='View'])[1]")).click();
		Thread.sleep(4000);
		Robot robot4 = new Robot();
		for (int i = 0; i < 4; i++) {
			robot4.keyPress(KeyEvent.VK_CONTROL);
			robot4.keyPress(KeyEvent.VK_ADD);
			robot4.keyRelease(KeyEvent.VK_ADD);
			robot4.keyRelease(KeyEvent.VK_CONTROL);
		}
		Thread.sleep(1000);
		// closing the popup
		driver.findElement(By.cssSelector("div#modalApmntShow>div>div>span:nth-of-type(1)")).click();
		Thread.sleep(1000);
		// OP -Invoice pdf
		driver.findElement(By.cssSelector("a.tooltipped.service_wise_pdf>img")).click();
		Thread.sleep(2000);
		Robot robot2 = new Robot();
		robot2.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);
		// receipt download
		driver.findElement(By.xpath("//div[@class='card'][1]/div/div[5]/div[2]/div[2]/a")).click();
		Thread.sleep(1000);
		// pdf downloading
		driver.findElement(By.xpath("(//div[@class='price-details'])[2]/div[3]/div[1]/strong/span/a/img")).click();
		Thread.sleep(1000);
		// print
		driver.findElement(By.cssSelector("a.btn.green.right.tooltipped.service_wise_pdf")).click();
		Thread.sleep(2000);
		// share invoice
		driver.findElement(By.cssSelector("a.btn.green.right.btn-loader2.service_wise_pdf")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("emails")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("phone")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("phone")).sendKeys("8790098500");
		Thread.sleep(1000);
		// submit
		WebElement sub = driver.findElement(By.xpath("/html/body/main/div/div[12]/div/div[2]/form/div[2]/input"));
		sub.click();
		Thread.sleep(16000);
		// clicking on the patient name
		driver.findElement(By.xpath("//a[text()='Demo Oppatient']")).click();
		Thread.sleep(2000);
		// driver.navigate().to("https://customer.nanohealthplan.com/admin/reports?role=ClinicManager");
	}

	@Test(priority = 1)
	public void Homecareservices() throws Exception {
		// clicking on the homecareservices img icon
		driver.findElement(By.cssSelector("div.bkng_services_prfl>div>a:nth-of-type(11)>img")).click();
		Thread.sleep(3000);
		// adding the services
		driver.findElement(By.xpath("(//i[text()='add'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//i[text()='add'])[2]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//i[text()='add'])[3]")).click();
		Thread.sleep(2000);
		// removing last added
		driver.findElement(By.xpath("(//i[text()='remove'])[3]")).click();
		Thread.sleep(2000);
		// clicking on the checkout
		driver.findElement(By.xpath("//a[text()='Checkout']")).click();
		Thread.sleep(2000);
		// clicking on the addresss
		driver.findElement(By.xpath(
				"/html/body/main/div/div[3]/div/div/div[2]/form/ul/li[1]/div[2]/div[2]/div/div[2]/div/div/div/div[1]/div/div/div[2]"))
				.click();
		Thread.sleep(1000);
		// start date
		driver.findElement(By.cssSelector("input#appointment_tracking_apmnt_date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		// driver.findElement(By.xpath("//button[text()='21']")).click();
		Thread.sleep(1000);
		// start time
		driver.findElement(By.id("start_time")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//div[text()='11']")).click();
		Thread.sleep(1000);
		// am
		driver.findElement(By.xpath("/html/body/div[31]/div/div[1]/div/div[2]/div/div[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//div[text()='00']")).click(); // 00
		Thread.sleep(1000);
		// clicking on the ok
		driver.findElement(By.xpath("(//button[text()='Ok'])[1]")).click();
		Thread.sleep(1000);
		// end date
		driver.findElement(By.cssSelector("input#appointment_tracking_apmnt_end_date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click(); // 10
		Thread.sleep(1000);
		// end time
		driver.findElement(By.name("hc_end_time")).click();
		Thread.sleep(1000);
		// selecting time
		driver.findElement(By.xpath("(//div[text()='3'])[2]")).click(); // 4
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/div[32]/div/div[1]/div/div[2]/div/div[2]")).click(); // pm
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//div[text()='00'])[2]")).click(); // 00
		Thread.sleep(1000);
		// clicking on the ok
		driver.findElement(By.xpath("(//button[text()='Ok'])[2]")).click();
		Thread.sleep(1000);
		// clicking on the continue
//				driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div/div[2]/form/ul/li[2]/div[2]/div[3]/button"))
//						.click();
		driver.findElement(By.cssSelector("div.step-actions>button:nth-of-type(1)")).click();
		Thread.sleep(1000);
		// entering the age
		driver.findElement(By
				.xpath("/html/body/main/div/div[3]/div/div/div[2]/form/ul/li[3]/div[2]/div[2]/div[2]/div/div[2]/input"))
				.sendKeys("35");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the continue
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div/div[2]/form/ul/li[3]/div[2]/div[3]/button"))
				.click();
		Thread.sleep(2000);
		// selecting the time-slot
		driver.findElement(By.cssSelector("input#appointment_tracking_slot_time")).click();
		Thread.sleep(1000);
		// 6pm
		driver.findElement(By.xpath("(//div[@class='timepicker-canvas'])[3]/following-sibling::div[1]/div[6]")).click();
		Thread.sleep(1000);
		// 30mins
		driver.findElement(By.xpath("(//div[@class='timepicker-canvas'])[3]/following-sibling::div[2]/div[7]")).click();
		Thread.sleep(1000);
		// PM
		driver.findElement(By.xpath("(//div[@class='timepicker-span-am-pm'])[3]/div[2]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// ok
		driver.findElement(By.xpath("(//div[@class='confirmation-btns'])[3]/button[2]")).click();
		Thread.sleep(1000);
		// clicking on the submit
		driver.findElement(By.cssSelector("button#bookNowBtn")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//i[@class='fa fa-comment pointer'])[1]")).click();
		Thread.sleep(1000);
		// reset
		driver.findElement(By.xpath("(//input[@id='btnCmntClear'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// entering comment
		driver.findElement(By.xpath("(//textarea[@class='materialize-textarea'])[1]"))
				.sendKeys("Home care services comment 1");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// submit
		driver.findElement(By.xpath("(//div[@class='modal-footer'])[1]/div/input[1]")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("(//i[@class='fa fa-comment pointer'])[2]")).click();
		Thread.sleep(1000);
		// reset
		driver.findElement(By.xpath("(//input[@id='btnCmntClear'])[2]")).click();
		Thread.sleep(1000);
		// entering comment
		driver.findElement(By.xpath("(//textarea[@class='materialize-textarea'])[2]"))
				.sendKeys("Home care services comment 2");
		Thread.sleep(1000);
		// submit
		driver.findElement(By.xpath("(//input[@value='Submit'])[2]")).click();
		Thread.sleep(1000);
//		Robot robot = new Robot();
//		robot.keyPress(KeyEvent.VK_PAGE_DOWN);
//		Thread.sleep(1000);
		// editing the amount for service
		driver.findElement(By.xpath("(//i[@class='fa fa-pencil'])[3]")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#net_pay")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.cssSelector("input#net_pay")).sendKeys("300");
		Thread.sleep(1000);
		// submit
		driver.findElement(By.xpath("/html/body/main/div[1]/div[2]/div/div/div/div[9]/div/div[2]/form/div/span/input"))
				.click();
		Thread.sleep(2000);
		// deleting the second service
		driver.findElement(By.xpath("(//i[@class='fa fa-trash-o'])[2]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='Confirm!']")).click();
		Thread.sleep(1000);
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);

		// clicking on the cash r.btn
		WebElement cash = driver.findElement(By.xpath("//label[text()='Cash']"));
		cash.click();
		Thread.sleep(1000);
		// entering the amount
		driver.findElement(By.cssSelector("input#advance_field")).sendKeys("300");
		Thread.sleep(2000);
		// clicking on the comment
		driver.findElement(By.cssSelector("i#paymentComment")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// comment
		driver.findElement(By.cssSelector("textarea#payment_cmnt")).sendKeys("test receipt comment 1");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// submit
		driver.findElement(By.cssSelector("a.modal-close.btn.green.right.payCmntOk")).click();
		Thread.sleep(1000);
		// clicking on the submit
		driver.findElement(By.cssSelector("button#bookNowBtn")).click();
		Thread.sleep(2000);
		// clicking on the datewise
		driver.findElement(By.cssSelector("input#date_wise_btn")).click();
		Thread.sleep(1000);
		// clicking on the service wise
		driver.findElement(By.cssSelector("input#service_wise_btn")).click();
		Thread.sleep(1000);
		// OP invoice pdf
		driver.findElement(By.cssSelector("a.tooltipped.service_wise_pdf>img")).click();
		Thread.sleep(2000);
		Robot robot2 = new Robot();
		robot2.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		// clicking on the receipt id
		driver.findElement(By.xpath("//div[@class='card'][1]/div/div[5]/div[2]/div[2]/a")).click();
		Thread.sleep(2000);
		// clicking on the total receipt
		driver.findElement(By.xpath("(//div[@class='price-details'])[2]/div[3]/div[1]/strong/span/a/img")).click();
		Thread.sleep(2000);
		// clicking on the print
		driver.findElement(By.cssSelector("a.btn.green.right.tooltipped.service_wise_pdf")).click();
		Thread.sleep(2000);
		// clicking on the share invoice
		driver.findElement(By.cssSelector("a.btn.green.right.btn-loader2.service_wise_pdf")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("emails")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("phone")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("emails")).sendKeys("sunil.kommayella@nanohealth.in");
		Thread.sleep(1000);
		// submit
		WebElement submit1 = driver.findElement(By.xpath("/html/body/main/div/div[12]/div/div[2]/form/div[2]/input"));
		submit1.click();
		Thread.sleep(18000);
		// driver.navigate().to("https://customer.nanohealthplan.com/admin/reports?role=ClinicManager");
		// clicking on the patient name
		driver.findElement(By.xpath("//a[text()='Demo Oppatient']")).click();
		Thread.sleep(2000);
	}

	@Test(priority = 2)
	public void Diagnosticbooking() throws Exception {
		// clicking on the book diagonstic appointment
		driver.findElement(By.cssSelector("div.bkng_services_prfl>div>a:nth-of-type(4)>img")).click();
		Thread.sleep(2000);
		// clicking on the drop down
		driver.findElement(By.cssSelector("span.selection")).click();
		Thread.sleep(2000);
		// thyrocare
		driver.findElement(By.xpath("//li[text()='Thyrocare']")).click();
		Thread.sleep(8000);
		// clicking on the plus
		driver.findElement(By.xpath("(//a/i[text()='add'])[1]")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//a/i[text()='add'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//a/i[text()='add'])[1]")).click();
		Thread.sleep(2000); // removing last added
		driver.findElement(By.xpath("(//a/i[text()='remove'])[3]")).click();
		Thread.sleep(2000);
		// clicking on the checkout button
		driver.findElement(By.cssSelector("a.btn-loader.btn.checkout.btn-block")).click();
		Thread.sleep(2000);
		// selecting the type - Lab Visit
		driver.findElement(By.xpath("(//div[@class='icon'])[1]")).click();
		Thread.sleep(2000);
		// selecting the location - address
		driver.findElement(
				By.xpath("(//div[@id='lab_saved-addresses'])[1]//following-sibling::div/div/div/div/div/span[1]"))
				.click();
		Thread.sleep(2000);
		// clicking on the tomorrow
		driver.findElement(By.xpath("(//div[@class='row dates-container'])[1]/div[2]/div[1]")).click();
		Thread.sleep(1000);

		if (driver.findElement(By.xpath("(//div[@class='slots-container'])[1]/div[2]/div[2]/div/div[1]/span"))
				.isDisplayed()) {
			// afternoon slot
			driver.findElement(By.xpath("(//div[@class='slots-container'])[1]/div[2]/div[2]/div/div[1]/span")).click();
			Thread.sleep(1000);
		} else if (driver.findElement(By.xpath("(//div[@class='slots-container'])[1]/div[3]/div[2]/div/div[1]/span"))
				.isDisplayed()) {
			// evening slot
			driver.findElement(By.xpath("(//div[@class='slots-container'])[1]/div[3]/div[2]/div/div[1]/span")).click();
			Thread.sleep(1000);
		} else {
			// night slot
			driver.findElement(By.xpath("(//div[@class='slots-container'])[1]/div[4]/div[2]/div/div[1]/span")).click();
			Thread.sleep(1000);
		}
		Thread.sleep(1000);

		// selecting the time-slot
		driver.findElement(By.id("appointment_tracking_slot_time")).click();
		Thread.sleep(1000);
		// 6
		driver.findElement(By.xpath("(//div[@class='timepicker-canvas'])[1]/following-sibling::div[1]/div[6]")).click();
		Thread.sleep(1000);
		// 30
		driver.findElement(By.xpath("(//div[@class='timepicker-canvas'])[1]/following-sibling::div[2]/div[7]")).click();
		Thread.sleep(1000);
		// pm
		driver.findElement(By.xpath("(//div[@class='timepicker-span-am-pm'])[1]/div[2]")).click();
		Thread.sleep(1000);
		// ok
		driver.findElement(By.xpath("(//div[@class='confirmation-btns'])[1]/button[2]")).click();
		Thread.sleep(1000);
		// entering referred by
		driver.findElement(By.id("referred_by")).sendKeys("dr");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//div[text()='Dr.Sneha R , , ']")).click();
		Thread.sleep(1000);
		// entering the delivery charges
		driver.findElement(By.id("delivery_charges")).sendKeys("50");
		Thread.sleep(2000);
		// clicking on the check boxes
		WebElement cbox1 = driver.findElement(By.xpath("(//label[text()='Email'])[1]"));
		cbox1.click();
		WebElement cbox2 = driver.findElement(By.xpath("(//label[text()='SMS'])[1]"));
		cbox2.click();
		Thread.sleep(1000);
//				// selecting the slot time
//				driver.findElement(By.id("appointment_tracking_slot_time")).click();
//				Thread.sleep(1000);
//				// 6pm
//				driver.findElement(By.xpath("(//div[@class='timepicker-canvas'])[1]/following-sibling::div[1]/div[6]")).click();
//				Thread.sleep(1000);
//				// 30 mins
//				driver.findElement(By.xpath("(//div[@class='timepicker-canvas'])[1]/following-sibling::div[2]/div[7]")).click();
//				Thread.sleep(1000);
//				// ok
//				driver.findElement(By.xpath(
//						"(//div[@class='timepicker-plate'])[1]/following-sibling::div/button/following-sibling::div/button[2]"))
//						.click();
//				Thread.sleep(1000);

		// clicking on the submit
		driver.findElement(By.id("btn-loader")).click();
		Thread.sleep(2000);
		Robot robot5 = new Robot();
		robot5.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		WebElement link = driver.findElement(By.xpath("//label[text()='Send link']"));
		link.click();
		Thread.sleep(1000);
		// transaction id
		driver.findElement(By.cssSelector("input#link_txn_id")).sendKeys("123456");
		Thread.sleep(2000);
		// clicking on the submit
		driver.findElement(By.cssSelector("button#bookNowBtn")).click();
		Thread.sleep(2000);
		// OP invoice
		driver.findElement(By.cssSelector("a.tooltipped.service_wise_pdf>img")).click();
		Thread.sleep(2000);
		Robot robot4 = new Robot();
		robot4.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);
		// clicking on the receipt id
		driver.findElement(By.xpath("//div[@class='card'][1]/div/div[5]/div[2]/div[2]/a")).click();
		Thread.sleep(2000);
		// clicking on the total advance
		driver.findElement(By.xpath("(//div[@class='price-details'])[2]/div[3]/div[1]/strong/span/a/img")).click();
		Thread.sleep(2000);
		// clicking on the print
		driver.findElement(By.cssSelector("a.btn.green.right.tooltipped.service_wise_pdf")).click();
		Thread.sleep(2000);
		// clicking on the share invoice
		driver.findElement(By.cssSelector("a.btn.green.right.btn-loader2.service_wise_pdf")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("emails")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.id("phone")).clear();
		Thread.sleep(1000);
		driver.findElement(By.id("emails")).sendKeys("sunil.kommayella@nanohealth.in");
		Thread.sleep(1000);
		// clicking on the submit button
		driver.findElement(By.xpath("/html/body/main/div/div[12]/div/div[2]/form/div[2]/input")).click();
		Thread.sleep(18000);
		// driver.navigate().to("https://customer.nanohealthplan.com/admin/reports?role=ClinicManager");
		// clicking on the patient name
		driver.findElement(By.xpath("//a[text()='Demo Oppatient']")).click();
		Thread.sleep(2000);
	}

//	@Test(priority = 2)
//	public void Diagnostic() {
//		System.out.println("test");
//	}

	@Test(priority = 3)
	public void Dietician() throws Exception {
		// clicking on the book dietician
		driver.findElement(By.cssSelector("div.bkng_services_prfl>div>a:nth-of-type(3)>img")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the book appointment
		driver.findElement(By.cssSelector("a.modal-trigger.waves-effect.btn.green.right:nth-of-type(1)")).click();
		Thread.sleep(2000);
		// clicking on the video
		driver.findElement(By.xpath("(//div[@class='icon'])[2]")).click();
		Thread.sleep(2000);
		// clicking on the address
//						driver.findElement(By.xpath("(//div[@class='row address-box'])[2]/div[1]/div/div")).click();
//						Thread.sleep(2000);
		// clicking on the date and time
		driver.findElement(
				By.xpath("/html/body/main/div/div[3]/div/div/div[2]/form/ul/li[3]/div[2]/div[2]/div[1]/div[2]"))
				.click(); // 13-12-2022
		Thread.sleep(2000);
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);

		// clicking on the slot
		if (driver.findElement(By.xpath("(//div[@class='slots-container'])[1]/div[2]/div[2]/div/div/span[1]"))
				.isDisplayed()) {
			// afternoon slot
			driver.findElement(By.xpath("(//div[@class='slots-container'])[1]/div[2]/div[2]/div/div/span[1]")).click();
			Thread.sleep(1000);
		} else if (driver.findElement(By.xpath("(//div[@class='slots-container'])[1]/div[3]/div[2]/div/div/span[1]"))
				.isDisplayed()) {
			// evening slot
			driver.findElement(By.xpath("(//div[@class='slots-container'])[1]/div[3]/div[2]/div/div/span[1]")).click();
			Thread.sleep(1000);
		} else {
			// morning slot
			driver.findElement(By.xpath("(//div[@class='slots-container'])[1]/div[1]/div[2]/div/div/span[1]")).click();
			Thread.sleep(1000);
		}
		Thread.sleep(1000);
		// clicking on the slot time
		driver.findElement(By.id("appointment_tracking_slot_time")).click();
		Thread.sleep(1000);
		// 6
		driver.findElement(By.xpath("(//div[@class='timepicker-canvas'])[1]/following-sibling::div[1]/div[6]")).click();
		Thread.sleep(1000);
		// 30 mins
		driver.findElement(By.xpath("(//div[@class='timepicker-canvas'])[1]/following-sibling::div[2]/div[7]")).click();
		Thread.sleep(1000);
		// pm
		driver.findElement(By.xpath("(//div[@class='timepicker-span-am-pm'])[1]/div[2]")).click();
		Thread.sleep(1000);
		// ok
		driver.findElement(By.xpath("(//div[@class='confirmation-btns'])[1]/button[2]")).click();
		Thread.sleep(1000);

		// clicking on the reg.fees cbox
		WebElement cbox = driver.findElement(By.xpath("(//label[text()='50'])[1]"));
		cbox.click();
		Thread.sleep(1000);
		// clicking on the notify
		WebElement gmail = driver.findElement(By.xpath("(//label[text()='Email'])[1]"));
		gmail.click();
		Thread.sleep(1000);
		WebElement sms = driver.findElement(By.xpath("(//label[text()='SMS'])[1]"));
		sms.click();
		Thread.sleep(1000);
		// clicking on the submit
		driver.findElement(By.id("bookNowBtn")).click();
		Thread.sleep(2000);
		Robot robot1 = new Robot();
		robot1.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);
		WebElement other = driver.findElement(By.xpath("//label[text()='Other']"));
		other.click();
		Thread.sleep(2000);
		// phonepe
		driver.findElement(By.xpath("/html/body/span/span/span[2]/ul/li[4]/span/img")).click();
		Thread.sleep(1000);
		// transaction id
		driver.findElement(By.cssSelector("input#other_txn_id")).sendKeys("123456");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// entering the amount
		driver.findElement(By.cssSelector("input#advance_field")).sendKeys("250");
		Thread.sleep(2000);
		// clicking on the comment
		driver.findElement(By.cssSelector("i#paymentComment")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// comment
		driver.findElement(By.cssSelector("textarea#payment_cmnt")).sendKeys("test receipt comment");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// submit
		driver.findElement(By.xpath("(//a[text()='Ok'])[2]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the submit
		driver.findElement(By.cssSelector("button#bookNowBtn")).click();
		Thread.sleep(2000);
//		// clicking on the pay.bal
//		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[9]/span[2]/strong/a")).click();
//		Thread.sleep(2000);
//		WebElement cash1 = driver.findElement(By.xpath("//label[text()='Cash']"));
//		cash1.click();
//		Thread.sleep(2000);
//		// entering the amount
//		driver.findElement(By.id("advance_field")).sendKeys("50");
//		Thread.sleep(2000);
//		// clicking on the comment
//		driver.findElement(By.id("paymentComment")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		// comment
//		driver.findElement(By.id("payment_cmnt")).sendKeys("test receipt comment 2");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		// submit
//		driver.findElement(By.xpath("(//a[text()='Ok'])[2]")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		// clicking on the submit
//		driver.findElement(By.id("bookNowBtn")).click();
//		Thread.sleep(2000);
		// printing
		driver.findElement(By.cssSelector("a.tooltipped.service_wise_pdf>img")).click();
		Thread.sleep(2000);
		Robot robot4 = new Robot();
		robot4.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);
		// clicking on the receipt id
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[5]/div[2]/div[2]/a")).click();
		Thread.sleep(2000);
		// clicking on the receipt id 2
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[5]/div[3]/div[2]/a")).click();
		// Thread.sleep(2000);
		// clicking on the total receipt
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[5]/div[3]/div[1]/strong/span/a/img"))
				.click();
		Thread.sleep(2000);
		// clicking on the print
		driver.findElement(By.cssSelector("a.btn.green.right.tooltipped.service_wise_pdf")).click();
		Thread.sleep(1000);
		// clicking on the share invoice
		driver.findElement(By.cssSelector("a.btn.green.right.btn-loader2.service_wise_pdf")).click();
		driver.findElement(By.id("emails")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("phone")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("emails")).sendKeys("sunil.kommayella@nanohealth.in");
		Thread.sleep(1000);
		// clicking on the submit
		WebElement sub = driver.findElement(By.xpath("/html/body/main/div/div[12]/div/div[2]/form/div[2]/input"));
		sub.click();
		Thread.sleep(18000);
		// clicking on the patient name
		driver.findElement(By.xpath("//a[text()='Demo Oppatient']")).click();
		Thread.sleep(2000);
	}

	@Test(priority = 4)
	public void Pharmacyorder() throws Exception {
		// clicking on the book pharmacy order
		driver.findElement(By.cssSelector("div.bkng_services_prfl>div>a:nth-of-type(6)>img")).click();
		Thread.sleep(2000);
		// enterng the doctor name
		driver.findElement(By.cssSelector("input#prescription_sale_order_header_doctor_name")).sendKeys("sunil");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input#prescription_sale_order_header_doctor_name")).sendKeys(Keys.DOWN);
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input#prescription_sale_order_header_doctor_name")).sendKeys(Keys.ENTER);
		Thread.sleep(2000);
		// entering the brand name
		driver.findElement(By.id("prescription_sale_order_header_prescription_order_lines_attributes_0_brand_name"))
				.sendKeys("Dola");
		Thread.sleep(2000);
		Robot robot6 = new Robot();
		robot6.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(2000);
		// selecting the batch
		driver.findElement(By.xpath("(//li[@class='collection-item'])[2]/div/div[2]/a")).click();
		Thread.sleep(2000);
		// selecting the a2l
		// driver.findElement(By.xpath("/html/body/main/div[1]/div[2]/form/div[4]/div[3]/ul/li[1]/div/div[2]/a")).click();
		// Thread.sleep(2000);
//				// selecting the batch
//				driver.findElement(By.xpath("/html/body/main/div[1]/div[2]/form/div[4]/div[4]/ul/li[1]/div/div[2]/a")).click();
//				Thread.sleep(2000);
		// quantity
		driver.findElement(By.id("prescription_sale_order_header_prescription_order_lines_attributes_0_quantity"))
				.sendKeys("1");
		Thread.sleep(2000);
		// clicking on the add plus
		driver.findElement(By.cssSelector("a.btn-floating.red.medicine_add.add_fields>i")).click();
		Thread.sleep(1000);
//				driver.findElement(By.xpath("(//div[@class='input-field'])[12]/textarea")).sendKeys("Dolo");
//				Thread.sleep(1000);
//				Robot robot1 = new Robot();
//				robot1.keyPress(KeyEvent.VK_ENTER);
//				Thread.sleep(1000);
//				// qunatity
//				driver.findElement(By.xpath("(//div[@class=\"input-field\"])[15]/input")).sendKeys("2");
//				Thread.sleep(1000);
		// removing last added
		driver.findElement(By.xpath("(//a[@class='remove_fields dynamic'])[2]/i")).click();
		Thread.sleep(2000);
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		// clicking on the deliver
		driver.findElement(By.id("saveBtn")).click();
		Thread.sleep(2000);
		// refill date
		driver.findElement(By.cssSelector("input#refill-date")).click();
		Thread.sleep(1000);
		// 28
		driver.findElement(By.xpath("//button[text()='28']")).click();
		Thread.sleep(2000);
		// submit
		driver.findElement(By.cssSelector("input#refillButton")).click();
		Thread.sleep(2000);
		Robot robot1 = new Robot();
		robot1.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		// cash
		WebElement cash = driver.findElement(By.xpath("//label[text()='Cash']"));
		cash.click();
		Thread.sleep(1000);
		// amount entering
		driver.findElement(By.cssSelector("input#advance_field")).sendKeys("1");
		Thread.sleep(2000);
		// clicking on the comment
		driver.findElement(By.cssSelector("i#paymentComment")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// comment
		driver.findElement(By.cssSelector("textarea#payment_cmnt")).sendKeys("test receipt comment");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// submit
		driver.findElement(By.xpath("(//a[text()='Ok'])[2]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// submit
		driver.findElement(By.cssSelector("button#bookNowBtn")).click();
		Thread.sleep(2000);
		// printing
		driver.findElement(By.cssSelector("a.tooltipped.service_wise_pdf>img")).click();
		Thread.sleep(2000);
		Robot robot2 = new Robot();
		robot2.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		// clicking on the receipt id
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[5]/div[2]/div[2]/a")).click();
		Thread.sleep(2000);
		// print pdf
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[5]/div[3]/div[1]/strong/span/a")).click();
		Thread.sleep(2000);
		// print
		driver.findElement(By.cssSelector("a.btn.green.right.tooltipped.service_wise_pdf")).click();
		Thread.sleep(2000);
		// share invoice
		driver.findElement(By.cssSelector("a.btn.green.right.btn-loader2.service_wise_pdf")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("emails")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("phone")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("emails")).sendKeys("sunil.kommayella@nanohealth.in");
		Thread.sleep(1000);
		// submit
		WebElement sub = driver.findElement(By.xpath("/html/body/main/div/div[12]/div/div[2]/form/div[2]/input"));
		sub.click();
		Thread.sleep(18000);
		// driver.navigate().to("https://customer.nanohealthplan.com/admin/reports?role=ClinicManager");
		// clicking on the patient name
		driver.findElement(By.xpath("//a[text()='Demo Oppatient']")).click();
		Thread.sleep(2000);
	}

	@Test(priority = 5)
	public void Vaccine() throws Exception {
		// clicking on the booking vaccine appointment img icon
		driver.findElement(By.cssSelector("div.bkng_services_prfl>div>a:nth-of-type(7)>img")).click();
		Thread.sleep(2000);
		// clicking on the plus
		driver.findElement(By.xpath("(//a/i[text()='add'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//a/i[text()='add'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//a/i[text()='add'])[1]")).click();
		Thread.sleep(1000);
		// removing last added
		driver.findElement(By.xpath("(//i[text()='remove'])[6]")).click();
		Thread.sleep(2000);
		// checkout
		driver.findElement(By.cssSelector("a.waves-effect.btn.checkout.btn-block")).click();
		Thread.sleep(2000);
		// consent form agree
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/ul/li[1]/div[2]/div[2]/button"))
				.click();
		Thread.sleep(2000);
		// selecting the type - clinic
		driver.findElement(By.xpath("(//div[@class='icon'])[2]")).click();
		Thread.sleep(1000);
		// selecting the clinic-location
		driver.findElement(By.xpath(
				"/html/body/main/div/div[3]/div/div[2]/form/ul/li[3]/div[2]/div[2]/div/div[2]/div/div/div/div/div/div/div[2]"))
				.click();
		Thread.sleep(1000);
		// selecting tomorrow date
		driver.findElement(By.xpath("//div[@class='row dates-container']/div[2]")).click();
		Thread.sleep(2000);
		// slot time selection - 12;00 pm
		if (driver.findElement(By.xpath("//div[@class='slots-container']/div[2]/div[2]/div/div/span[1]"))
				.isDisplayed()) {
			// afternoon slot
			driver.findElement(By.xpath("//div[@class='slots-container']/div[2]/div[2]/div/div/span[1]")).click();
			Thread.sleep(1000);
		} else if (driver.findElement(By.xpath("//div[@class='slots-container']/div[1]/div[2]/div/div/span[1]"))
				.isDisplayed()) {
			// morning slot
			driver.findElement(By.xpath("//div[@class='slots-container']/div[1]/div[2]/div/div/span[1]")).click();
			Thread.sleep(1000);
		} else {
			// evening slot
			driver.findElement(By.xpath("//div[@class='slots-container']/div[3]/div[2]/div/div/span[1]")).click();
			Thread.sleep(1000);
		}
		Thread.sleep(1000);
		// clicking on the health coach
		driver.findElement(By.xpath(
				"/html/body/main/div/div[3]/div/div[2]/form/ul/li[5]/div[2]/div[2]/div[1]/span/span[1]/span/span[1]"))
				.click();
		Thread.sleep(1000);
		// selecting the healthcoach
		driver.findElement(By.xpath("//li[text()='Sneha R']")).click();
		Thread.sleep(1000);

		// clicking on the doctor
		WebElement doctor = driver.findElement(By.xpath("(//label[text()='Doctors'])[1]"));
		doctor.click();
		Thread.sleep(1000);
		// clicking on the dropdown
		driver.findElement(By.xpath("(//span[@class='selection'])[2]")).click();
		Thread.sleep(1000);

		// clicking on the healthcoach
		WebElement hc = driver.findElement(By.xpath("//label[text()='Health Coach']"));
		hc.click();
		Thread.sleep(1000);
		// continue
		driver.findElement(By.cssSelector("button.waves-effect.waves-dark.btn.green.date-continue.next-step")).click();
		Thread.sleep(2000);

		// clicking on the time
		driver.findElement(By.cssSelector("input#appointment_tracking_slot_time")).click();
		Thread.sleep(1000);
		// 6
		driver.findElement(By.xpath("//div[@class='timepicker-dial timepicker-hours']/div[6]")).click();
		Thread.sleep(1000);
		// 30
		driver.findElement(By.xpath("//div[@class='timepicker-dial timepicker-minutes']/div[7]")).click();
		Thread.sleep(1000);
		// ok
		driver.findElement(By.xpath("(//div[@class='confirmation-btns'])[1]/button[2]")).click();
		Thread.sleep(1000);
		// submit
		driver.findElement(By.cssSelector("input#btn-loader")).click();
		Thread.sleep(2000);

		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		// cash
		WebElement cash = driver.findElement(By.xpath("//label[text()='Cash']"));
		cash.click();
		Thread.sleep(1000);
		// entering the amount
		driver.findElement(By.cssSelector("input#advance_field")).sendKeys("1750");
		Thread.sleep(2000);
		// clicking on the comment
		driver.findElement(By.cssSelector("i#paymentComment")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// comment
		driver.findElement(By.cssSelector("textarea#payment_cmnt")).sendKeys("test receipt comment 1");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the ok
		driver.findElement(By.xpath("(//a[text()='Ok'])[2]")).click();
		Thread.sleep(1000);
		// submit
		driver.findElement(By.cssSelector("button#bookNowBtn")).click();
		Thread.sleep(2000);
		// printing
		driver.findElement(By.cssSelector("a.tooltipped.service_wise_pdf>img")).click();
		Thread.sleep(2000);
		Robot robot1 = new Robot();
		robot1.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		// receipt download
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[5]/div[2]/div[2]/a")).click();
		Thread.sleep(2000);
		// downloading the pdf
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[5]/div[3]/div[1]/strong/span/a/img"))
				.click();
		Thread.sleep(2000);
		// print
		driver.findElement(By.cssSelector("a.btn.green.right.tooltipped.service_wise_pdf")).click();
		Thread.sleep(3000);
		// share invoice
		driver.findElement(By.cssSelector("a.btn.green.right.btn-loader2.service_wise_pdf")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("emails")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("phone")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("emails")).sendKeys("sunil.kommayella@nanohealth.in");
		Thread.sleep(1000);
		// submit
		WebElement sub = driver.findElement(By.xpath("/html/body/main/div/div[12]/div/div[2]/form/div[2]/input"));
		sub.click();
		Thread.sleep(18000);
		// driver.navigate().to("https://customer.nanohealthplan.com/admin/reports?role=ClinicManager");
		// clicking on the patient name
		driver.findElement(By.xpath("//a[text()='Demo Oppatient']")).click();
		Thread.sleep(2000);
	}

	@Test(priority = 6)
	public void OPProcedures() throws Exception {
		// clicking on the book op procedures
		driver.findElement(By.cssSelector("div.bkng_services_prfl>div>a:nth-of-type(9)>img")).click();
		Thread.sleep(2000);
		// clicking on the add
		driver.findElement(By.xpath("(//i[text()='add'])[1]")).click();
		Thread.sleep(2000);
		// clicking on the add again
		driver.findElement(By.xpath("(//i[text()='add'])[2]")).click();
		Thread.sleep(2000);
		// removing
		driver.findElement(By.xpath("(//i[text()='remove'])[2]")).click();
		Thread.sleep(2000);
		// checkout
		driver.findElement(By.cssSelector("a.waves-effect.btn.checkout.btn-block")).click();
		Thread.sleep(2000);
		// start time
		driver.findElement(By.cssSelector("input#start_time")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//div[@class='timepicker-canvas'])[1]//following-sibling::div[1]/div[6]"))
				.click(); // 6
		Thread.sleep(1000);
		// end time
		driver.findElement(By.xpath("(//div[@class='timepicker-canvas'])[1]//following-sibling::div[2]/div[7]"))
				.click(); // 30mins
		Thread.sleep(1000);
		// ok
		driver.findElement(By.xpath("(//div[@class='confirmation-btns'])[1]/button[2]")).click();
		Thread.sleep(1000);
		// end time
		driver.findElement(By.cssSelector("input#end_time")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// start time
		driver.findElement(By.xpath("(//div[@class='timepicker-canvas'])[2]//following-sibling::div[1]/div[7]"))
				.click();
		Thread.sleep(1000);
		// end time
		driver.findElement(By.xpath("(//div[@class='timepicker-canvas'])[2]//following-sibling::div[2]/div[1]"))
				.click();
		Thread.sleep(1000);
		// ok
		driver.findElement(By.xpath("(//div[@class='confirmation-btns'])[2]/button[2]")).click();
		Thread.sleep(1000);

		// clicking on the procedure rooms
		driver.findElement(By.xpath("//span[@class='selection'][1]")).click();
		Thread.sleep(1000);
		// selecting the room
		driver.findElement(By.xpath("//li[text()='454']")).click();
		Thread.sleep(2000);
		// continue
		driver.findElement(By.cssSelector("button#continue-ot")).click();
		Thread.sleep(2000);
		// clicking on the nurse
		driver.findElement(By.xpath(
				"/html/body/main/div/div[4]/div[1]/div[2]/form/ul/li[2]/div[2]/div[1]/div/div[3]/span/span[1]/span/ul/li/input"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Sweta Pandey']")).click();
		Thread.sleep(1000);
		// clicking on the doctor
		driver.findElement(By.cssSelector("input#in_patient_detail_referred_by")).click();
		Thread.sleep(1000);
		// nh doctor
		driver.findElement(
				By.xpath("/html/body/main/div/div[4]/div[1]/div[2]/form/ul/li[2]/div[2]/div[3]/ul/li[2]/div/div[2]/a"))
				.click();
		Thread.sleep(1000);
		// supporting doctor
		driver.findElement(By.xpath(
				"/html/body/main/div/div[4]/div[1]/div[2]/form/ul/li[2]/div[2]/div[4]/div/div[3]/span/span[1]/span"))
				.click();
		Thread.sleep(1000);
		// dr harshita
		driver.findElement(By.xpath("//li[text()='Dr. Harshitha Jain K']")).click();
		Thread.sleep(1000);
		Robot robot = new Robot();
		for (int i = 0; i < 2; i++) {
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_SUBTRACT);
			robot.keyRelease(KeyEvent.VK_SUBTRACT);
			robot.keyPress(KeyEvent.VK_CONTROL);
		}
		// clicking on the counsellor
		driver.findElement(By.xpath(
				"/html/body/main/div/div[4]/div[1]/div[2]/form/ul/li[2]/div[2]/div[5]/div/div[3]/span/span[1]/span"))
				.click();
		Thread.sleep(1000);
		// selecting the counsellor
		driver.findElement(By.xpath("//li[text()='Anita Sharma']")).click();
		Thread.sleep(1000);
		// continue
		driver.findElement(By.cssSelector("button#continue-team")).click();
		Thread.sleep(2000);
		// nursing charge
		driver.findElement(By.cssSelector("input#in_patient_detail_nursing_chrge")).sendKeys("1");
		Thread.sleep(1000);
		// additional charge s
		driver.findElement(By.cssSelector("input#additional_charges")).sendKeys("1");
		Thread.sleep(1000);
		// submit
		driver.findElement(By.cssSelector("input#btn-loader")).click();
		Thread.sleep(2000);
		Robot robot2 = new Robot();
		robot2.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		// cash
		WebElement cash = driver.findElement(By.xpath("//label[text()='Cash']"));
		cash.click();
		Thread.sleep(1000);
		// entering amount
		driver.findElement(By.cssSelector("input#advance_field")).sendKeys("102");
		Thread.sleep(2000);
		// clicking on the comment
		driver.findElement(By.cssSelector("i#paymentComment")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// comment
		driver.findElement(By.cssSelector("textarea#payment_cmnt")).sendKeys("test receipt comment");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// submit
		driver.findElement(By.xpath("(//a[text()='Ok'])[2]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// submit
		driver.findElement(By.cssSelector("button#bookNowBtn")).click();
		Thread.sleep(2000);
		// printing
		driver.findElement(By.cssSelector("a.tooltipped.service_wise_pdf>img")).click();
		Thread.sleep(2000);
		Robot robot3 = new Robot();
		robot3.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);
		// receipt id
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[5]/div[2]/div[2]/a")).click();
		Thread.sleep(2000);
		// total receipt-advance
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[5]/div[3]/div[1]/strong/span/a/img"))
				.click();
		Thread.sleep(2000);
		// print
		driver.findElement(By.cssSelector("a.btn.green.right.tooltipped.service_wise_pdf")).click();
		Thread.sleep(2000);
		// share invoice
		driver.findElement(By.cssSelector("a.btn.green.right.btn-loader2.service_wise_pdf")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("emails")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("phone")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("emails")).sendKeys("sunil.kommayella@nanohealth.in");
		Thread.sleep(1000);
		// submit
		WebElement submit = driver.findElement(By.xpath("/html/body/main/div/div[12]/div/div[2]/form/div[2]/input"));
		submit.click();
		Thread.sleep(18000);
		// driver.navigate().to("https://customer.nanohealthplan.com/admin/reports?role=ClinicManager");
		// Thread.sleep(1000);
		// clicking on the assurance logo
		// driver.findElement(By.xpath("//a[@class='brand-logo']")).click();
		// Thread.sleep(2000);
		// clicking on the ip hospital
		// driver.findElement(By.xpath("(//div[@class='col s3 m2'])[2]")).click();
		// //this is ip+op.
		// Thread.sleep(2000);
		Robot robot1 = new Robot();
		for (int i = 0; i < 2; i++) {
			robot1.keyPress(KeyEvent.VK_CONTROL);
			robot1.keyPress(KeyEvent.VK_ADD);
			robot1.keyRelease(KeyEvent.VK_ADD);
			robot1.keyPress(KeyEvent.VK_CONTROL);
		}
		// clicking on the patient name
		driver.findElement(By.xpath("//a[text()='Demo Oppatient']")).click();
		Thread.sleep(2000);
	}

	@Test(priority = 7)
	public void Refund() throws Exception {
		Thread.sleep(1000);
		// clicking on the doctor appointment
		driver.findElement(By.cssSelector("div.bkng_services_prfl>div>a:nth-of-type(2)>img")).click();
		Thread.sleep(2000);
		// clicking on the book appointment
		driver.findElement(By.cssSelector("a.modal-trigger.btn.green.right.btn-loader:nth-of-type(1)")).click();
		Thread.sleep(2000);
		// selecting the type - video type
		driver.findElement(By.xpath("(//div[@class='icon'])[2]")).click();
		Thread.sleep(2000);
		// selecting the date and time - tomorrow
		driver.findElement(By.xpath("//div[@class='row dates-container']/div[2]")).click();
		Thread.sleep(2000);
		Robot robot11 = new Robot();
		for (int i = 0; i < 4; i++) {
			robot11.keyPress(KeyEvent.VK_CONTROL);
			robot11.keyPress(KeyEvent.VK_SUBTRACT);
			robot11.keyRelease(KeyEvent.VK_SUBTRACT);
			robot11.keyRelease(KeyEvent.VK_CONTROL);
		}
		Thread.sleep(2000);
		Robot robot1 = new Robot();
		robot1.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);
		if (driver.findElement(By.xpath("(//div[@class='slots'])[2]/div[1]/span")).isDisplayed()) {
			// afternoon slot
			driver.findElement(By.xpath("(//div[@class='slots'])[2]/div[1]/span")).click();
			Thread.sleep(2000);

		} else if (driver.findElement(By.xpath("(//div[@class='slots'])[3]/div[1]/span")).isDisplayed()) {
			// evening slot
			driver.findElement(By.xpath("(//div[@class='slots'])[3]/div[1]/span")).click();
			Thread.sleep(1000);

		} else {
			// morning slot
			driver.findElement(By.xpath("(//div[@class='slots'])[1]/div[1]/span")).click();
			Thread.sleep(1000);
		}
		Thread.sleep(1000);

		// clicking on the slot time
		driver.findElement(By.cssSelector("input#appointment_tracking_slot_time")).click();
		Thread.sleep(1000);
		// 6
		driver.findElement(By.xpath("//div[@class='timepicker-canvas']/following-sibling::div[1]/div[6]")).click();
		Thread.sleep(1000);
		// ok
		driver.findElement(By.xpath("(//div[@class='confirmation-btns'])[1]/button[2]")).click();
		Thread.sleep(2000);

		WebElement fee = driver.findElement(By.xpath("//label[text()='50']"));
		fee.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// clicking on the notify
		WebElement gmail = driver.findElement(By.xpath("(//label[text()='Email'])[2]"));
		gmail.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		WebElement sms = driver.findElement(By.xpath("(//label[text()='SMS'])[2]"));
		sms.click();
		Thread.sleep(1000);
		// clicking on the submit
		driver.findElement(By.cssSelector("button#bookNowBtn")).click();
		Thread.sleep(2000);
		Robot robot3 = new Robot();
		robot3.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);
		WebElement cash = driver.findElement(By.xpath("//label[text()='Cash']"));
		cash.click();
		// entering the amount
		driver.findElement(By.cssSelector("input#advance_field")).sendKeys("250");
		Thread.sleep(2000);
		// clicking on the comment
		driver.findElement(By.cssSelector("i#paymentComment")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// comment
		driver.findElement(By.cssSelector("textarea#payment_cmnt")).sendKeys("test receipt comment");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// submit
		driver.findElement(By.xpath("(//a[text()='Ok'])[2]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the submit
		driver.findElement(By.cssSelector("button#bookNowBtn")).click();
		Thread.sleep(2000);
//				// clicking on the pay.bal
//				driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[9]/span[2]/strong/a")).click();
//				Thread.sleep(2000);
//				WebElement cash2 = driver.findElement(By.xpath("//label[text()='Cash']"));
//				cash2.click();
//				Thread.sleep(2000);
//				// entering the amount
//				driver.findElement(By.id("advance_field")).sendKeys("50");
//				Thread.sleep(2000);
//				// clicking on the comment
//				driver.findElement(By.id("paymentComment")).click();
//				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//				// comment
//				driver.findElement(By.id("payment_cmnt")).sendKeys("test receipt comment 2");
//				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//				// submit
//				driver.findElement(By.xpath("(//a[text()='Ok'])[2]")).click();
//				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//				// clicking on the submit
//				driver.findElement(By.id("bookNowBtn")).click();
//				Thread.sleep(2000);
		// printing
		driver.findElement(By.cssSelector("a.tooltipped.service_wise_pdf>img")).click();
		Thread.sleep(2000);
		Robot robot4 = new Robot();
		robot4.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);
		// clicking on the receipt id
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[5]/div[2]/div[2]/a")).click();
		Thread.sleep(3000);
		// clicking on the receipt id 2
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[5]/div[3]/div[2]/a")).click();
		// Thread.sleep(3000);
		// clicking on the total receipt
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[5]/div[3]/div[1]/strong/span/a/img"))
				.click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[text()='Back']")).click();

		// driver.navigate().to("https://customer.nanohealthplan.com/clinic/appointments?service_id=1");
		Thread.sleep(2000);
//				Actions action4 = new Actions(driver);
//				Thread.sleep(1000);
//				action4.moveToElement(driver.findElement(By.id("admin-apmnts"))).build().perform();
//				Thread.sleep(1000);
//				action4.moveToElement(driver.findElement(By.id("admin-doc-consultations"))).click().build().perform();
//				Thread.sleep(1000);
		// clicking on the confirmed
		driver.findElement(By.cssSelector("a.btn-loader.status_links.cnfrd_btn.tooltipped")).click();
		Thread.sleep(2000);
		// clicking on the id of the patient
		// driver.findElement(By.xpath("/html/body/main/div/div[4]/div[3]/div/div[1]/div[1]/div/div[23]/table/tbody/tr[1]/td[2]/a")).click();
		// //change id to run
		// Thread.sleep(1000);
		// clicking on the first patient id
		WebElement pat = driver.findElement(By.xpath("(//tr[@class='consultRow odd'])[1]/td[2]/a"));
		pat.click();
		Thread.sleep(2000);
		// clicking on the cancel
		driver.findElement(By.xpath("(//a[text()='Cancel'])[3]")).click();
		Thread.sleep(1000);
		// cancel reason
		driver.findElement(By.id("comments")).sendKeys("test reason");
		Thread.sleep(1000);
		// clicking on the refund
		driver.findElement(By.xpath("(//a[text()='Refund'])[1]")).click();
		Thread.sleep(1000);
		Robot robot111 = new Robot();
		robot111.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		WebElement cash1 = driver.findElement(By.xpath("//label[text()='Cash']"));
		cash1.click();
		Thread.sleep(1000);
		// entering the cash
		driver.findElement(By.cssSelector("input#advance_field")).sendKeys("250");
		Thread.sleep(1000);

		// clicking on the receipt comment
		driver.findElement(By.cssSelector("i#paymentComment")).click();
		Thread.sleep(2000);
		// entering the reason
		driver.findElement(By.cssSelector("textarea#payment_cmnt")).sendKeys("test reason");
		Thread.sleep(1000);
		// clicking on the ok
		driver.findElement(By.cssSelector("a.modal-close.btn.green.right.payCmntOk")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// entering the refund reason
		driver.findElement(By.cssSelector("textarea#refund_rsn")).sendKeys("refund reason");
		Thread.sleep(1000);
		// clicking on the ok
		driver.findElement(By.cssSelector("a.modal-close.btn.green.right.refundOk")).click();
		Thread.sleep(2000);
		// clicking on the submit
		driver.findElement(By.cssSelector("button#bookNowBtn")).click();
		Thread.sleep(3000);
		// printing
		driver.findElement(By.cssSelector("a.tooltipped.service_wise_pdf>img")).click();
		Thread.sleep(2000);
		Robot robot2 = new Robot();
		robot2.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		// clicking on the receipt1
		String parentwindw = driver.getWindowHandle();
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[5]/div[2]/div[2]/a")).click();
		Thread.sleep(1000);
		Set<String> childwind = driver.getWindowHandles();
		for (String handle : childwind) {
			if (!handle.equals(parentwindw)) {
				Thread.sleep(2000);
				driver.switchTo().window(parentwindw);
				Thread.sleep(3000);
			}
		}
		Robot robot5 = new Robot();
		robot5.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);

		// clicking on the receipt2
		String parentwindw1 = driver.getWindowHandle();
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[5]/div[3]/div[2]/a")).click();
		Thread.sleep(1000);
		Set<String> childwind1 = driver.getWindowHandles();
		for (String handle1 : childwind1) {
			if (!handle1.equals(parentwindw1)) {
				Thread.sleep(2000);
				driver.switchTo().window(parentwindw1);
				Thread.sleep(3000);
			}
		}
//				// clicking on the receipt 3
//				String parentwindw2 = driver.getWindowHandle();
//				driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[5]/div[4]/div[2]/a")).click();
//				Thread.sleep(2000);
//				Set<String> childwind2 = driver.getWindowHandles();
//				for (String handle2 : childwind2) {
//					if (!handle2.equals(parentwindw2)) {
//						Thread.sleep(2000);
//						driver.switchTo().window(parentwindw2);
//						Thread.sleep(3000);
//					}
//				}
		// total advance
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[5]/div[4]/div[1]/strong/span/a/img"))
				.click();
		Thread.sleep(3000);
		// clicking on the print
		driver.findElement(By.cssSelector("a.btn.green.right.tooltipped.service_wise_pdf")).click();
		Thread.sleep(5000);

		// driver.navigate().to("https://customer.nanohealthplan.com/admin/reports?role=ClinicManager");
		Robot robot12 = new Robot();
		for (int i = 0; i < 4; i++) {
			robot12.keyPress(KeyEvent.VK_CONTROL);
			robot12.keyPress(KeyEvent.VK_ADD);
			robot12.keyRelease(KeyEvent.VK_ADD);
			robot12.keyRelease(KeyEvent.VK_CONTROL);
		}
		Thread.sleep(3000);
		// clicking on the patient name
		driver.findElement(By.xpath("//a[text()='Demo Oppatient']")).click();
		Thread.sleep(2000);
		// close for pending amount
		if (driver.findElement(By.xpath("/html/body/main/div/div[2]/div[21]/div/div[1]/span/i")).isDisplayed()) {
			driver.findElement(By.xpath("/html/body/main/div/div[2]/div[21]/div/div[1]/span/i")).click();
			Thread.sleep(2000);
			try {
				driver.findElement(By.id("admin-billing-tab")).click();
				Thread.sleep(3000);
			} catch (Exception e) {
				// TODO: handle exception
			}
		}
		Thread.sleep(2000);
	}

	@Test(priority = 8)
	public void Department() throws Exception {
		Thread.sleep(1000);
//		Robot robot12 = new Robot();
//		for (int i = 0; i < 4; i++) {
//			robot12.keyPress(KeyEvent.VK_CONTROL);
//			robot12.keyPress(KeyEvent.VK_ADD);
//			robot12.keyRelease(KeyEvent.VK_ADD);
//			robot12.keyRelease(KeyEvent.VK_CONTROL);
//		}
		// clicking on the Book Appointment
		driver.findElement(By.cssSelector("div.bkng_services_prfl>div>a:nth-of-type(12)>img")).click();
		Thread.sleep(1000);
		// clicking on the clinic
		driver.findElement(By
				.xpath("/html/body/main/div/div[27]/div/div/div[2]/form/ul/li[1]/div[2]/div[1]/div[2]/div/div/div[1]"))
				.click();
		Thread.sleep(2000);
		// clicking on the calender
		driver.findElement(By.cssSelector("div.choose-date")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// driver.findElement(By.id("apmnt-date")).click();
		// Thread.sleep(1000);
		// clicking on the month
		// driver.findElement(By.xpath("/html/body/div[209]/div/div[2]/div[1]/div[1]/div/div[1]/input")).click();
		// Thread.sleep(1000);
		// june
		// driver.findElement(By.xpath("//li/span[text()='June']")).click();
		// Thread.sleep(1000);
		driver.findElement(By.xpath("//div[@class='selects-container']/div[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li/span[text()='November']")).click();
		Thread.sleep(1000);
		// selecting the date
		driver.findElement(By.xpath("//button[text()='27']")).click();
		Thread.sleep(1000);
		// selecting the slot
		if (driver.findElement(By.xpath("//div[@class='slots-container']/div[2]/div[2]/div/div/span[1]"))
				.isDisplayed()) {
			// afternoon slot
			driver.findElement(By.xpath("//div[@class='slots-container']/div[2]/div[2]/div/div/span[1]")).click();
			Thread.sleep(1000);

		} else if (driver.findElement(By.xpath("//div[@class='slots-container']/div[3]/div[2]/div/div/span[1]"))
				.isDisplayed()) {
			// evening slot
			driver.findElement(By.xpath("//div[@class='slots-container']/div[3]/div[2]/div/div/span[1]")).click();
			Thread.sleep(1000);

		} else {
			// morning slot
			driver.findElement(By.xpath("//div[@class='slots-container']/div[1]/div[2]/div/div/span[1]")).click();
			Thread.sleep(1000);

		}
		Thread.sleep(1000);
		// selecting the slot
		driver.findElement(By.cssSelector("input#appointment_tracking_slot_time")).click();
		Thread.sleep(1000);
		// 6
		driver.findElement(By.xpath("(//div[@class='timepicker-canvas'])[1]/following-sibling::div[1]/div[6]")).click();
		Thread.sleep(1000);
		// 30 mins
		driver.findElement(By.xpath("(//div[@class='timepicker-canvas'])[1]/following-sibling::div[2]/div[7]")).click();
		Thread.sleep(1000);
		// pm
		driver.findElement(By.xpath("(//div[@class='timepicker-span-am-pm'])[1]/div[2]")).click();
		Thread.sleep(1000);
		// ok
		driver.findElement(By.xpath("(//div[@class='confirmation-btns'])[1]/button[2]")).click();
		Thread.sleep(1000);

		// clicking on the doctor assign drop down
		driver.findElement(By.xpath("//span[@class='selection']")).click();
		Thread.sleep(1000);
		// selecting the doctor
		driver.findElement(By.xpath("//li[text()='Dr. NH Doctor']")).click();
		Thread.sleep(1000);
		// submit
		driver.findElement(By.cssSelector("button#bookNowBtn")).click();
		Thread.sleep(2000);
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		// selecting the cash rad.btn
		WebElement cash = driver.findElement(By.xpath("//label[text()='Cash']"));
		cash.click();
		Thread.sleep(1000);
		// entering the amount
		driver.findElement(By.cssSelector("input#advance_field")).sendKeys("400");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the comment
		driver.findElement(By.cssSelector("i#paymentComment")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// comment
		driver.findElement(By.cssSelector("textarea#payment_cmnt")).sendKeys("test receipt comment 1");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// submit
		driver.findElement(By.xpath("(//a[text()='Ok'])[2]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// submit
		driver.findElement(By.cssSelector("button#bookNowBtn")).click();
		Thread.sleep(2000);
		// print invoice
		driver.findElement(By.cssSelector("a.tooltipped.service_wise_pdf>img")).click();
		Thread.sleep(1000);
		Robot robot1 = new Robot();
		for (int i = 0; i < 2; i++) {
			robot1.keyPress(KeyEvent.VK_PAGE_DOWN);
		}
		// clicking on the receipt id
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[5]/div[2]/div[2]/a")).click();
		Thread.sleep(1000);
		// clicking on the total advance [pdf]
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[5]/div[3]/div[1]/strong/span/a/img"))
				.click();
		Thread.sleep(1000);
		// clicking on the print
		driver.findElement(By.cssSelector("a.btn.green.right.tooltipped.service_wise_pdf")).click();
		Thread.sleep(1000);
		// share invoice
		driver.findElement(By.cssSelector("a.btn.green.right.btn-loader2.service_wise_pdf")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("emails")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("phone")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("emails")).sendKeys("sunil.kommayella@nanohealth.in");
		Thread.sleep(1000);
		// submit
		driver.findElement(By.xpath("/html/body/main/div/div[12]/div/div[2]/form/div[2]/input")).click();
		Thread.sleep(18000);
		driver.findElement(By.xpath("//a[text()='Back']")).click();
//		// mouse hover to the appointments
//		Actions action = new Actions(driver);
//		Thread.sleep(1000);
//		action.moveToElement(driver.findElement(By.id("admin-apmnts"))).build().perform();
//		Thread.sleep(1000);
//		wait = new WebDriverWait(driver, Duration.ofSeconds(30));
//		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//a[@id='admin-doc-consultations']"))))
//				.click();
//		// action.moveToElement(driver.findElement(By.xpath("//a[@id='admin-doc-consultations']"))).click().build().perform();
//		Thread.sleep(1000);
		// clicking on the confirmed status
		driver.findElement(By.cssSelector("a.btn-loader.status_links.cnfrd_btn.tooltipped")).click();
		Thread.sleep(2000);
		// clicking on the first patient id
		WebElement pat = driver.findElement(By.xpath("(//tr[@class='consultRow odd'])[1]/td[2]/a"));
		pat.click();
		Thread.sleep(4000);
		Robot robot11 = new Robot();
		for (int i = 0; i <= 1; i++) {
			robot11.keyPress(KeyEvent.VK_CONTROL);
			robot11.keyPress(KeyEvent.VK_SUBTRACT);
			robot11.keyRelease(KeyEvent.VK_SUBTRACT);
			robot11.keyRelease(KeyEvent.VK_CONTROL);
		}
		Thread.sleep(2000);
		// clicking on the view
		driver.findElement(By.xpath("(//a[text()='View'])[1]")).click();
		Thread.sleep(2000);
		// clicking on the add complaints
		String parentwind = driver.getWindowHandle();
		driver.findElement(By.cssSelector("div.row.appointment-buttons>div>div>a:nth-of-type(3)>img")).click();
		Thread.sleep(2000);
		Set<String> childwind = driver.getWindowHandles();
		for (String handle : childwind) {
			if (!handle.equals(parentwind)) {
				driver.switchTo().window(handle);
				Thread.sleep(1000);
			}
		}
		// vitals
		// bp
		driver.findElement(By.id("bp-s")).sendKeys("88");
		driver.findElement(By.id("bp-d")).sendKeys("120");
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/form/div[4]/div[2]/div/input[2]")).sendKeys("100");
		// driver.findElement(By.id("patient_prescription_header_prescription_questnr_value_details_attributes_5_result_value")).sendKeys("180");
		// driver.findElement(By.id("patient_prescription_header_prescription_questnr_value_details_attributes_6_result_value")).sendKeys("80");
		// driver.findElement(By.id("patient_prescription_header_prescription_questnr_value_details_attributes_7_result_value")).sendKeys("34");
		// driver.findElement(By.id("patient_prescription_header_prescription_questnr_value_details_attributes_8_result_value")).sendKeys("32");
		// driver.findElement(By.id("")).sendKeys("");
		Thread.sleep(1000);
		// save as draft
		driver.findElement(By.xpath("(//input[@name='create'])[1]")).click();
		Thread.sleep(7000);
		driver.switchTo().window(parentwind);
		Thread.sleep(3000);
		Robot robot21 = new Robot();
		for (int i = 0; i <= 1; i++) {
			robot21.keyPress(KeyEvent.VK_CONTROL);
			robot21.keyPress(KeyEvent.VK_ADD);
			robot21.keyRelease(KeyEvent.VK_ADD);
			robot21.keyRelease(KeyEvent.VK_CONTROL);
		}
		// closing
		driver.findElement(By.cssSelector("div#modalApmntShow>div>div>span:nth-of-type(1)")).click();
		Thread.sleep(1000);

		// clicking on the cm icon
		driver.findElement(By.xpath("/html/body/header/nav/ul/li/a/div/div[1]/img")).click();
		Thread.sleep(2000);
		// clicking on sign out
		driver.findElement(By.xpath("/html/body/header/nav/ul/li/ul/li[5]/a")).click();
		Thread.sleep(2000);

		// navigating
		// driver.navigate().to("https://nhtestserver.ap-south-1.elasticbeanstalk.com/users/sign_in");
		driver.navigate().to("https://customer.nanohealthplan.com/users/sign_in");
		Thread.sleep(2000);
		// clicking on the login
		// driver.findElement(By.xpath("//a[text()='Login']")).click();
		// Thread.sleep(3000);
		// entering the cred entials
		// driver.findElement(By.id("user_login")).clear();
		// Thread.sleep(2000);
		driver.findElement(By.id("user_login")).sendKeys("dr@yourclinic.com");
		Thread.sleep(1000);
		// driver.findElement(By.id("user_password")).clear();
		// Thread.sleep(2000);
		driver.findElement(By.id("user_password")).sendKeys("Demo@123");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@value='Sign In']")).click();
		Thread.sleep(2000);
		// week
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div[3]/div/div[1]/div[2]/div[3]/a[3]")).click();
		// Thread.sleep(2000);
		// month
		driver.findElement(By.xpath("//a[text()='Month']")).click();
		Thread.sleep(3000);
		// clicking on the patient name
		driver.findElement(By.xpath("//a[text()='Demo Oppatient']")).click();
		Thread.sleep(5000);
		// consult
		// driver.findElement(By.xpath("(//a[text()='Consult'])[3]")).click();
		// Thread.sleep(2000);
		// add prescription
		driver.findElement(By.xpath("//button[text()='Add Prescription']")).click();
		Thread.sleep(5000);
		Robot robot2 = new Robot();
		robot2.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);
		Robot robot3 = new Robot();
		robot3.keyPress(KeyEvent.VK_PAGE_UP);
		Thread.sleep(3000);
		// closing prescription
		driver.findElement(By.xpath("(//span[@class='btn-close nh_close btn-floating'])[1]")).click();
		Thread.sleep(2000);

		driver.findElement(By.xpath("(//div[@class='profile-img'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//i[@class=\"fa fa-sign-out\"])[1]")).click();
		Thread.sleep(3000);
		// navigating
		// driver.navigate().to("https://nhtestserver.ap-south-1.elasticbeanstalk.com/users/sign_in");
		driver.navigate().to("https://customer.nanohealthplan.com/users/sign_in");
		Thread.sleep(2000);
		driver.findElement(By.id("user_login")).clear();
		Thread.sleep(1000);
		driver.findElement(By.id("user_login")).sendKeys("sunilcm@gmail.com");
		Thread.sleep(1000);
		driver.findElement(By.id("user_password")).clear();
		Thread.sleep(1000);
		driver.findElement(By.id("user_password")).sendKeys("Demo@1234");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@value='Sign In']")).click();
		Thread.sleep(2000);
		// selecting Role clicking on Clinic manager Role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[1]/div/div/div/div[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("frst_nm")).sendKeys("Demooppatient" + Keys.ENTER);
		Thread.sleep(2000);
		// clicking on the name
		driver.findElement(By.xpath("//a[text()='Demo Oppatient']")).click();
		Thread.sleep(2000);
		// close for pending amount
		if (driver.findElement(By.xpath("/html/body/main/div/div[2]/div[21]/div/div[1]/span/i")).isDisplayed()) {
			driver.findElement(By.xpath("/html/body/main/div/div[2]/div[21]/div/div[1]/span/i")).click();
			Thread.sleep(1000);
			try {
				driver.findElement(By.id("admin-billing-tab")).click();
				Thread.sleep(2000);
			} catch (Exception e) {
				// TODO: handle exception
			}
		}
	}

	@Test(priority = 9)
	public void Program() throws Exception {
//		Robot robot12 = new Robot();
//		for (int i = 0; i < 4; i++) {
//			robot12.keyPress(KeyEvent.VK_CONTROL);
//			robot12.keyPress(KeyEvent.VK_ADD);
//			robot12.keyRelease(KeyEvent.VK_ADD);
//			robot12.keyRelease(KeyEvent.VK_CONTROL);
//		}
		// clicking on the add program
		driver.findElement(By.cssSelector("div.bkng_services_prfl>div>a:nth-of-type(1)>img")).click();
		Thread.sleep(2000);
		// clicking on the plus
		driver.findElement(By.xpath("(//i[text()='add'])[1]")).click();
		Thread.sleep(2000);
		// clicking on the plus
		driver.findElement(By.xpath("(//i[text()='add'])[2]")).click();
		Thread.sleep(2000);
		// removing the last added program
		driver.findElement(By.xpath("(//i[text()='remove'])[4]")).click();
		Thread.sleep(2000);

		// checkout
		driver.findElement(By.cssSelector("a.waves-effect.btn.checkout.btn-block")).click();
		Thread.sleep(2000);
		// referred by
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/form/div[1]/div[2]/span/input[2]")).sendKeys("dr");
		Thread.sleep(2000);
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/form/div[1]/div[2]/span/input[2]"))
				.sendKeys(Keys.DOWN);
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/form/div[1]/div[2]/span/input[2]"))
				.sendKeys(Keys.ENTER);
		Thread.sleep(2000);
		// start date
		driver.findElement(By.cssSelector("input.pick-date.stdt")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//td[@class='is-today']")).click();
		// driver.findElement(By.xpath("//button[text()='21']")).click();
		Thread.sleep(1000);
		// clicking on the check list
		// driver.findElement(By.xpath("(//div[@class='row
		// pkg_cart'])/div[5]/img")).click();
		// Thread.sleep(1000);
		// if
		// (driver.findElement(By.xpath("(//label[@for='service_detail3054'])[1]")).isEnabled())
		// {
		// clicking on the checkbox
		// WebElement cbox1 =
		// driver.findElement(By.xpath("(//label[@for='service_detail3054'])[1]"));
		// cbox1.click();
		// Thread.sleep(1000);
		// clicking on the checkbox
		// WebElement cbox2 =
		// driver.findElement(By.xpath("(//label[@for='service_detail3054'])[1]"));
		// cbox2.click();
		// Thread.sleep(1000);
		// close
		// driver.findElement(By.xpath("(//span[@class='modal-close btn-floating
		// nh_close'])/i[1]")).click();
		// Thread.sleep(1000);
		// } else {
		// clicking on the back
		// driver.findElement(By.xpath("(//span[text()='Back'])[1]")).click();
		// Thread.sleep(2000);
		// }

		// submit
		driver.findElement(By.cssSelector("input#btn-loader")).click();
		Thread.sleep(2000);
		Robot robot1 = new Robot();
		robot1.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);
		WebElement cash = driver.findElement(By.xpath("//label[text()='Cash']"));
		cash.click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#advance_field")).sendKeys("10");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the comment
		driver.findElement(By.cssSelector("i#paymentComment")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// comment
		driver.findElement(By.cssSelector("textarea#payment_cmnt")).sendKeys("test receipt comment");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// submit
		driver.findElement(By.xpath("(//a[text()='Ok'])[2]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// submit
		driver.findElement(By.cssSelector("button#bookNowBtn")).click();
		Thread.sleep(2000);
		// printing
		driver.findElement(By.cssSelector("a.tooltipped.service_wise_pdf>img")).click();
		Thread.sleep(2000);
		Robot robot2 = new Robot();
		robot2.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);
		// clicking on the receipt id
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[5]/div[2]/div[2]/a")).click();
		Thread.sleep(3000);
		// clicking on the total receipt
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[5]/div[3]/div[1]/strong/span/a/img"))
				.click();
		Thread.sleep(3000);
		// clicking on the print
		driver.findElement(By.cssSelector("a.btn.green.right.tooltipped.service_wise_pdf")).click();
		Thread.sleep(3000);
		// clicking on the share invoice
		driver.findElement(By.cssSelector("a.btn.green.right.btn-loader2.service_wise_pdf")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("emails")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("phone")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("emails")).sendKeys("sunil.kommayella@nanohealth.in");
		Thread.sleep(1000);
		WebElement sub = driver.findElement(By.xpath("/html/body/main/div/div[12]/div/div[2]/form/div[2]/input"));
		sub.click();
		Thread.sleep(18000);

		driver.navigate().refresh();
		// driver.navigate().to("https://customer.nanohealthplan.com/admin/reports?role=ClinicManager");
		// clicking on the patient name
		driver.findElement(By.xpath("//a[text()='Demo Oppatient']")).click();
		Thread.sleep(2000);
		// close for pending amount
		if (driver.findElement(By.xpath("/html/body/main/div/div[2]/div[21]/div/div[1]/span/i")).isDisplayed()) {
			driver.findElement(By.xpath("/html/body/main/div/div[2]/div[21]/div/div[1]/span/i")).click();
			Thread.sleep(1000);
			driver.findElement(By.id("admin-billing-tab")).click();
			Thread.sleep(1000);
		}
		Thread.sleep(1000);

	}

	@BeforeClass
	public void Login() throws Exception {
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "\\driver\\chromedriver120.exe");
		ChromeOptions co = new ChromeOptions();
		co.addArguments("--remote-allow-origins=*");
		driver = new ChromeDriver(co);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://customer.nanohealthplan.com/users/sign_in");
		// driver.get("https://nhtestserver.ap-south-1.elasticbeanstalk.com/users/sign_in");

		driver.manage().window().maximize();
		driver.findElement(By.cssSelector("input.string.optional")).sendKeys("sunilcm@gmail.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input.password.optional")).sendKeys("Demo@1234");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input.sign-btn.full-btn")).click();
		Thread.sleep(3000);
		// driver.findElement(By.xpath("/html/body/main/div[2]/div/div/div[2]/form/div[2]/i[2]")).click();
		Thread.sleep(1000);
		// driver.findElement(By.name("commit")).click();
		// selecting Role clicking on Clinic manager Role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[9]/div/div/div/div[2]")).click();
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
	public void close() {
	
	}

}
