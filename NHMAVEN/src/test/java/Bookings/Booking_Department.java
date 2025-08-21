package Bookings;

//done- change date at line no.108 [monday dates].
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

public class Booking_Department {
	WebDriver driver;
	WebDriverWait wait;
	// SoftAssert sa = new SoftAssert();

	@Test(priority = 0)
	public void Registration() throws Exception {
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
		driver.findElement(By.id("first_name")).sendKeys("Department");
		driver.findElement(By.id("lst_name")).sendKeys("Booking");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the age
		driver.findElement(
				By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[2]/div[5]/div[1]/span/span[1]/span"))
				.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys("41");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys("Apr"); // april
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys("1960");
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
		driver.findElement(By.id("nmbr")).sendKeys("7686676776");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("email")).sendKeys("bookingdepartment@gmail.com");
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
		Thread.sleep(1000);
		// height
		driver.findElement(By.cssSelector("input#Cms_")).sendKeys("180");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// weight
		driver.findElement(By.xpath("//input[@placeholder='kgs']")).sendKeys("70");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Thread.sleep(2000);
		// submit
		driver.findElement(By.id("update_submit")).click();
		Thread.sleep(13000);

		// clicking on the edit profile
		driver.findElement(By.xpath("(//div[@class='nav-wrapper'])[2]/ul/li[6]/a/i")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#nmbr")).clear();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#nmbr")).sendKeys("8033665544");
		Thread.sleep(1000);
		// submit
		driver.findElement(By.cssSelector("input#update_submit")).click();
		Thread.sleep(2000);

	}

	@Test(priority = 1)
	public void BookDepartment() throws Exception {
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
//				// mouse hover to the appointments
//				Actions action = new Actions(driver);
//				Thread.sleep(1000);
//				action.moveToElement(driver.findElement(By.id("admin-apmnts"))).build().perform();
//				Thread.sleep(1000);
//				wait = new WebDriverWait(driver, Duration.ofSeconds(30));
//				wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//a[@id='admin-doc-consultations']"))))
//						.click();
//				// action.moveToElement(driver.findElement(By.xpath("//a[@id='admin-doc-consultations']"))).click().build().perform();
//				Thread.sleep(1000);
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
		driver.findElement(By.xpath("//a[text()='Department Booking']")).click();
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

	@BeforeClass
	public void Login() throws Exception {
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "\\driver\\chromedriver120.exe");
		ChromeOptions co = new ChromeOptions();
		co.addArguments("--remote-allow-origins=*");
		driver = new ChromeDriver(co);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://customer.nanohealthplan.com/users/sign_in");
		driver.manage().window().maximize();
		driver.findElement(By.id("user_login")).sendKeys("sunilcm@gmail.com");
		driver.findElement(By.id("user_password")).sendKeys("Demo@1234");
		Thread.sleep(1000);
		driver.findElement(By.name("commit")).click();
		// selecting Role clicking on Clinic manager Role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[9]/div/div/div/div[2]")).click();
		Thread.sleep(1000);
	}

	@AfterClass
	public void Quit() {
		// driver.quit();
	}

}
