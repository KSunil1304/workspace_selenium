package TeleCaller;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.List;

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

public class LeadAppointment_BookingService {
	WebDriver driver = null;

	@Test(priority = 0)
	public void LeadRegistration() throws Exception {
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("(//a[@data-tooltip='New Lead'])[2]/img"))).build().perform();
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.xpath("(//a[@data-tooltip='New Lead'])[2]/img"))).click().build()
				.perform();
		Thread.sleep(3000);
		driver.navigate().to("https://customer.nanohealthplan.com/user_health_assessment/new?form_id=193");
		Thread.sleep(2000);
		// selecting the title
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		Thread.sleep(1000);
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_DOWN);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		Robot robot1 = new Robot();
		robot1.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#first_name:nth-of-type(1)")).sendKeys("CucumLead");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#lst_name:nth-of-type(1)")).sendKeys("Appointment");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#age:nth-of-type(1)")).sendKeys("26");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//span[@class='selection'])[5]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='+91'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#nmbr:nth-of-type(1)")).sendKeys("8765551782");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// driver.findElement(By.xpath("(//input[@placeholder='Email
		// Id'])[1]")).sendKeys("Cucumleadapt@gmail.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		WebElement neww = driver.findElement(By.xpath("(//label[text()='Appointment'])[1]"));
		neww.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(
				By.cssSelector("input#patient_master_patient_questnr_value_details_attributes_2_result_value")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		Thread.sleep(1000);
		// time
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[5]/div[3]/div/div[2]/input"))
				.click();
		Thread.sleep(1000);
		driver.findElement(
				By.xpath("(//div[@class='modal-content timepicker-container'])[1]/div[2]/div[2]/div[1]/button[2]"))
				.click();
		Thread.sleep(1000);
		// selecting the hospital
		driver.findElement(By.xpath("(//span[@class='selection'])[6]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='NH_OP'])[1]")).click();
//		// selecting the leadstage1
//		driver.findElement(By.xpath("(//span[@class='selection'])[8]")).click();
//		Thread.sleep(1000);
//		Robot robot2 = new Robot();
//		for (int i = 0; i <= 1; i++) {
//			robot2.keyPress(KeyEvent.VK_DOWN);
//			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
//		}
//		Thread.sleep(1000);
//		robot2.keyPress(KeyEvent.VK_ENTER);
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// purpose
		driver.findElement(By.xpath("(//span[@class='selection'])[8]")).click();
		Thread.sleep(1000);
		Robot purp = new Robot();
		purp.keyPress(KeyEvent.VK_DOWN);
		purp.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(1000);
		// lead score
		WebElement three = driver.findElement(By.xpath("(//label[text()='3'])[1]"));
		three.click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#update_submit")).click();
		Thread.sleep(3000);

		// // stage selection from dropdown
		// driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		// Thread.sleep(1000);
		// driver.findElement(By.xpath("(//li[text()='Stage1'])[1]")).click();
		// Thread.sleep(2000);

		// mouse hover on the patient s name
		Actions action1 = new Actions(driver);
		action1.moveToElement(
				driver.findElement(By.xpath("(//td[@class='appointment-card custom-center-text'])[1]/div"))).build()
				.perform();
		Thread.sleep(1000);
	}

	@Test(priority = 1)
	public void EditLead() throws Exception {
		Thread.sleep(1000);

		Actions edit = new Actions(driver);
		edit.moveToElement(driver.findElement(By.xpath("(//tr[@id='patient-list'])[1]/td[5]/a[2]/i"))).build()
				.perform();
		Thread.sleep(1000);
		edit.moveToElement(driver.findElement(By.xpath("(//tr[@id='patient-list'])[1]/td[5]/a[2]/i"))).click().build()
				.perform();
		Thread.sleep(1000);
		// mobile number
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#nmbr:nth-of-type(1)")).clear();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#nmbr:nth-of-type(1)")).sendKeys("6765551782");
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#update_submit")).click();
		Thread.sleep(3000);

		// today
		driver.findElement(By.xpath("(//a[@id='apmt-today-btn'])[1]")).click();
		Thread.sleep(2000);

		// for (int i = 0; i <= 2; i++) {
		// driver.findElement(By.xpath("(//a[@id='apmt-next-btn'])[1]")).click();
		// Thread.sleep(1000);
		// }
		// Thread.sleep(1000);
		// for (int i = 0; i <= 2; i++) {
		// driver.findElement(By.xpath("(//a[@id='apmt-prev-btn'])[1]")).click();
		// Thread.sleep(1000);
		// }
		// Thread.sleep(1000);
		//
		driver.findElement(By.xpath("(//span[@class='selection'])[3]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='All'])[1]")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("(//span[@class='selection'])[3]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='Yes'])[1]")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("(//span[@class='selection'])[3]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='No'])[1]")).click();
		Thread.sleep(1000);

		// today
		driver.findElement(By.xpath("(//a[@id='apmt-today-btn'])[1]")).click();
		Thread.sleep(2000);
		// lead engagement
		driver.findElement(By.xpath("(//a[@data-tooltip='Lead Engagement'])[2]/img[1]")).click();
		Thread.sleep(2000);
		// edit button click
		driver.findElement(By.xpath("(//i[@class='fa fa-pencil'])[3]")).click();
		Thread.sleep(2000);
		// submit
		driver.findElement(By.cssSelector("input#update_submit")).click();
		Thread.sleep(3000);

		// week
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("(//a[@id='apmt-week-btn'])[1]"))))
				.click();
		Thread.sleep(3000);
		// month
		WebDriverWait month = new WebDriverWait(driver, Duration.ofSeconds(30));
		month.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("(//a[@id='apmt-month-btn'])[1]"))))
				.click();
		Thread.sleep(3000);
		// <
		WebDriverWait sear = new WebDriverWait(driver, Duration.ofSeconds(30));
		sear.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("(//a[@id='apmt-prev-btn'])[1]"))))
				.click();
		Thread.sleep(3000);
		// >
		WebDriverWait search = new WebDriverWait(driver, Duration.ofSeconds(30));
		search.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("(//a[@id='apmt-next-btn'])[1]"))))
				.click();
		Thread.sleep(3000);
		// date-calendar
		driver.findElement(By.cssSelector("span#apmt-selected-date")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		Thread.sleep(2000);	
	}

	@Test(priority = 2)
	public void LeadConverttopatient() throws Exception {
		Thread.sleep(3000);
		// clicking on the brand-logo
		driver.findElement(By.xpath("(//a[@class='brand-logo'])[1]/img")).click();
		Thread.sleep(1000);
		// selecting Role clicking on Clinic manager Role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[7]/div/div/div/div[2]")).click();
		Thread.sleep(3000);

		List<WebElement> rows = driver.findElements(By.xpath("(//table[@id='example'])[1]/tbody/tr"));

		WebElement lastrow = rows.get(rows.size() - 1);

		List<WebElement> lastbuttons = driver.findElements(By.xpath("(//a[text()='Register'])"));

		WebElement lastbutton = lastbuttons.get(lastbuttons.size() - 1);

		lastbutton.click();
		Thread.sleep(5000);

		// entering the manditary fields data
		driver.findElement(By.cssSelector("input#address-line1:nth-of-type(1)")).sendKeys("test");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#autocomplete-input:nth-of-type(1)")).sendKeys("test");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#landmark:nth-of-type(1)")).sendKeys("testlandmark");
		Thread.sleep(2000);
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//span[@class='selection'])[6]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//li[text()='NanoHealth-HYD'])[1]")).click();
		Thread.sleep(2000);
		// submit
		driver.findElement(By.cssSelector("input#update_submit")).click();
		Thread.sleep(5000);
	}

	@Test(priority = 3)
	public void BookingServiceToPatient() throws Exception {
		// DOCTOR SERVICE BOOKING
		driver.findElement(By.xpath("(//a[@data-tooltip='Book Doctor Appointment'])[1]/img")).click();
		Thread.sleep(2000);
		// clicking on the book appointment
		driver.findElement(By.cssSelector("a.modal-trigger.btn.green.right.btn-loader:nth-of-type(1)")).click();
		Thread.sleep(2000);
		// selecting the type - clinic
		driver.findElement(By.xpath("(//div[@class='icon'])[1]")).click();
		Thread.sleep(1000);
		// Location
		driver.findElement(By.xpath("(//div[@id='saved-addresses'])/div[1]")).click();
		Thread.sleep(1000);
		Robot robot11 = new Robot();
		for (int i = 0; i < 2; i++) {
			robot11.keyPress(KeyEvent.VK_CONTROL);
			robot11.keyPress(KeyEvent.VK_SUBTRACT);
			robot11.keyRelease(KeyEvent.VK_SUBTRACT);
			robot11.keyRelease(KeyEvent.VK_CONTROL);
		}
		Thread.sleep(2000);
		// selecting the date and time - tomorrow
		driver.findElement(By.xpath("//div[@class='row dates-container']/div[2]")).click();
		Thread.sleep(2000);
		if (driver.findElement(By.xpath("(//div[@class='slots'])[4]/div[1]/span")).isDisplayed()) {
			// night slot
			driver.findElement(By.xpath("(//div[@class='slots'])[4]/div[1]/span")).click();
			Thread.sleep(2000);

		} else if (driver.findElement(By.xpath("(//div[@class='slots'])[3]/div[1]/span")).isDisplayed()) {
			// evening slot
			driver.findElement(By.xpath("(//div[@class='slots'])[3]/div[1]/span")).click();
			Thread.sleep(1000);

		} else {
			// afternoon slot
			driver.findElement(By.xpath("(//div[@class='slots'])[2]/div[1]/span")).click();
			Thread.sleep(1000);
		}
		Thread.sleep(1000);
		WebElement fee = driver.findElement(By.xpath("//label[text()='50']"));
		fee.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// clicking on the notify
		WebElement gmail = driver.findElement(By.xpath("(//label[text()='Email'])[2]"));
		gmail.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		WebElement sms = driver.findElement(By.xpath("(//label[text()='SMS'])[2]"));
		sms.click();
		Thread.sleep(2000);
		// clicking on the submit
		driver.findElement(By.cssSelector("button#bookNowBtn")).click();
		Thread.sleep(10000);
		Robot robot3 = new Robot();
		robot3.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);
		WebElement cash = driver.findElement(By.xpath("//label[text()='Cash']"));
		cash.click();
		Thread.sleep(1000);
		// entering the amount
		driver.findElement(By.cssSelector("input#advance_field")).sendKeys("500");
		Thread.sleep(2000);
		// clicking on the comment
		driver.findElement(By.cssSelector("i#paymentComment")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// comment
		driver.findElement(By.cssSelector("textarea#payment_cmnt")).sendKeys("comment");
		Thread.sleep(1000);
		// submit
		driver.findElement(By.xpath("(//a[text()='Ok'])[2]")).click();
		Thread.sleep(1000);
		// clicking on the submit
		driver.findElement(By.cssSelector("button#bookNowBtn")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("a.tooltipped.service_wise_pdf>img")).click();
		Thread.sleep(2000);
		Robot robot4 = new Robot();
		robot4.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);
		// clicking on the receipt id
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[5]/div[2]/div[2]/a")).click();
		Thread.sleep(3000);
		// clicking on the total receipt
		driver.findElement(By.xpath("(//div[@class='price-details'])[2]/div[3]/div[1]/strong/span/a/img")).click();
		Thread.sleep(2000);
		// clicking on the print
		driver.findElement(By.cssSelector("a.btn.green.right.tooltipped.service_wise_pdf")).click();
		Thread.sleep(2000);
		// clicking on the share invoice
		driver.findElement(By.cssSelector("a.btn.green.right.btn-loader2.service_wise_pdf")).click();
		Thread.sleep(8000);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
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
		Robot robot2 = new Robot();
		for (int i = 0; i < 2; i++) {
			robot2.keyPress(KeyEvent.VK_CONTROL);
			robot2.keyPress(KeyEvent.VK_ADD);
			robot2.keyRelease(KeyEvent.VK_ADD);
			robot2.keyRelease(KeyEvent.VK_CONTROL);
		}
		Thread.sleep(2000);

		// clicking on the dashboard
		driver.findElement(By.xpath("(//a[@id='admin-dashboard'])[2]")).click();
		Thread.sleep(2000);

		driver.findElement(By.xpath("(//a[@id='apmt-next-btn'])[1]")).click();
		Thread.sleep(1000);

		// clicking on the apt id
		driver.findElement(By.cssSelector("a.btn-loader.show_apmnts.show-highlight:nth-of-type(1)")).click();
		Thread.sleep(2000);

		Robot robot = new Robot();
		for (int i = 0; i <= 3; i++) {
			robot.keyPress(KeyEvent.VK_CONTROL);
			Thread.sleep(1000);
			robot.keyPress(KeyEvent.VK_SUBTRACT);
			Thread.sleep(1000);
			robot.keyRelease(KeyEvent.VK_SUBTRACT);
			Thread.sleep(1000);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			Thread.sleep(1000);

		}
		Thread.sleep(2000);

		// downloading the proforma invoice
		driver.findElement(By.xpath("(//a[@data-tooltip='Print Invoice'])[1]/img")).click();
		Thread.sleep(2000);
		// clicking on the view
		driver.findElement(By.xpath("(//a[text()='View'])[1]")).click();
		Thread.sleep(1000);
		// print without header amd footer
		driver.findElement(By.xpath("(//a[@data-tooltip='Print Without Header & Footer'])[2]/img")).click();
		Thread.sleep(2000);
		// print with header and footer
		driver.findElement(By.xpath("(//a[@data-tooltip='Print With Header & Footer'])[2]/img")).click();
		Thread.sleep(2000);
		Robot robot1 = new Robot();
		for (int i = 0; i <= 3; i++) {
			robot1.keyPress(KeyEvent.VK_CONTROL);
			Thread.sleep(1000);
			robot1.keyPress(KeyEvent.VK_ADD);
			Thread.sleep(1000);
			robot.keyRelease(KeyEvent.VK_ADD);
			Thread.sleep(1000);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			Thread.sleep(1000);
		}
		Thread.sleep(2000);
		// closing
		driver.findElement(By.cssSelector("div#modalApmntShow>div>div>span>i:nth-of-type(1)")).click();
		Thread.sleep(2000);

		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("(//a[text()='Cucumlead Appointment'])[1]"))).build()
				.perform();
		Thread.sleep(1000);

		// rupee clicking
		driver.findElement(By.xpath("(//span[@class='rupee color_font'])[1]/following-sibling::a")).click();
		Thread.sleep(5000);
		driver.navigate().back();
		Thread.sleep(5000);

		// arrived
		driver.findElement(By.xpath("(//a[@data-tooltip='Arrived'])[1]/img")).click();
		Thread.sleep(3000);
		driver.navigate().refresh();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("a#apmt-next-btn")).click();
		Thread.sleep(1000);

		// qr code
		driver.findElement(By.xpath("(//a[@data-tooltip='Print'])[1]/img")).click();
		Thread.sleep(2000);
		// print with header and footer
		driver.findElement(By.xpath("(//a[@data-tooltip='Print With Header & Footer'])[1]/img")).click();
		Thread.sleep(2000);
		// print without header and footer
		driver.findElement(By.xpath("(//a[@data-tooltip='Print Without Header & Footer'])[1]/img")).click();
		Thread.sleep(2000);

		// booking another service from the icons
		Actions ser = new Actions(driver);
		ser.moveToElement(driver.findElement(By.xpath("(//table[@id='example'])[2]/tbody/tr[1]/td[5]/div[1]/a/img[1]")))
				.build().perform();
		Thread.sleep(1000);
		ser.moveToElement(
				driver.findElement(By.xpath("(//div[@class='dropdown-services dashboard_drp_dwn'])[1]/div/a[2]/img")))
				.click().build().perform();
		Thread.sleep(1000);

		// driver.findElement(By.xpath("(//a[@data-tooltip='Book Dietitian
		// Appointment'])[1]/img[1]")).click();
		// Thread.sleep(2000);

		// clicking on the book appointment
		driver.findElement(By.cssSelector("a.modal-trigger.waves-effect.btn.green.right:nth-of-type(1)")).click();
		Thread.sleep(3000);
		// clicking on the video
		driver.findElement(By.xpath("(//div[@class='icon'])[2]")).click();
		Thread.sleep(2000);
		// clicking on the date and time
		driver.findElement(
				By.xpath("/html/body/main/div/div[3]/div/div/div[2]/form/ul/li[3]/div[2]/div[2]/div[1]/div[2]"))
				.click(); // 13-12-2022
		Thread.sleep(2000);
		Robot die = new Robot();
		die.keyPress(KeyEvent.VK_PAGE_DOWN);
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
		WebElement mail = driver.findElement(By.xpath("(//label[text()='Email'])[1]"));
		mail.click();
		Thread.sleep(1000);
		WebElement sm = driver.findElement(By.xpath("(//label[text()='SMS'])[1]"));
		sm.click();
		Thread.sleep(1000);
		// clicking on the submit
		driver.findElement(By.id("bookNowBtn")).click();
		Thread.sleep(2000);
		Robot die1 = new Robot();
		die1.keyPress(KeyEvent.VK_PAGE_DOWN);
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
		// printing
		driver.findElement(By.cssSelector("a.tooltipped.service_wise_pdf>img")).click();
		Thread.sleep(2000);
		Robot die2 = new Robot();
		die2.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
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
		Thread.sleep(5000);
		driver.findElement(By.id("emails")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("phone")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("emails")).sendKeys("sunil.kommayella@nanohealth.in");
		Thread.sleep(1000);
		// clicking on the submit
		WebElement sub = driver.findElement(By.xpath("/html/body/main/div/div[12]/div/div[2]/form/div[2]/input"));
		sub.click();
		Thread.sleep(20000);

		// clicking on the brand logo
		driver.findElement(By.xpath("(//a[@class='brand-logo'])[1]/img")).click();
		Thread.sleep(2000);
		// selecting Role clicking on Tele-caller Role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[13]/div/div/div/div[2]")).click();
		Thread.sleep(5000);
		// clicking on the my appointments
		driver.findElement(By.cssSelector("a#admin-lead-apmnts")).click();
		Thread.sleep(3000);
		// searching with name
		driver.findElement(By.cssSelector("input#q_frst_nm_or_lst_nm_eq")).sendKeys("Cucumlead");
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);

		// clicking on the apt id
		driver.findElement(By.cssSelector("div#search-results>table>tbody>tr>td:nth-of-type(4)>a")).click();
		Thread.sleep(2000);
		// close
		driver.findElement(By.cssSelector("div#modalApmntShow>div>div>span>i")).click();
		Thread.sleep(2000);

	}

	@BeforeClass
	public void Login() throws Exception {
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "\\driver\\chromedriver130.exe");
		ChromeOptions co = new ChromeOptions();
		co.addArguments("--remote-allow-origins=*");
		driver = new ChromeDriver(co);
		co.setPageLoadStrategy(PageLoadStrategy.NONE);
		driver.get("https://customer.nanohealthplan.com/users/sign_in");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		driver.findElement(By.id("user_login")).sendKeys("sunilcm@gmail.com");// 9499490439
		Thread.sleep(1000);
		driver.findElement(By.id("user_password")).sendKeys("Demo@1234"); // Demo@1234
		Thread.sleep(2000);
		driver.findElement(By.name("commit")).click();
		Thread.sleep(3000);
		// selecting Role clicking on Tele-Caller role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[10]/div/div/div/div[2]")).click();
		Thread.sleep(3000);
	}

	@AfterClass
	public void afterClass() {
	}

}
