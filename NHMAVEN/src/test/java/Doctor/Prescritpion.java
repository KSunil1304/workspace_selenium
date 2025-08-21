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
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Prescritpion {
	WebDriver driver;

	@Test(priority = 0)
	public void Doctoapt() throws Exception {

		driver.findElement(By.id("frst_nm")).sendKeys("Demodemodoctor" + Keys.ENTER);
		Thread.sleep(2000);
		// clicking on the name
		driver.findElement(By.xpath("//a[text()='Demo Demodoctor']")).click();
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

		/*
		 * else if(driver.findElement(By.id("admin-billing-tab")).isDisplayed()) {
		 * driver.findElement(By.id("admin-billing-tab")).click(); }
		 */

		// deleteing
		driver.findElement(By.xpath("//button[text()='Confirm!']")).click();
		Thread.sleep(3000);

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
		driver.findElement(By.id("lst_name")).sendKeys("Demodoctor");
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
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys("1990");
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
		driver.findElement(By.id("nmbr")).sendKeys("8790018500");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("email")).sendKeys("demodoctortwyo@gmail.com");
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

		// clicking on the edit profile
		driver.findElement(By.xpath("(//div[@class='nav-wrapper'])[2]/ul/li[6]/a/i")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("nmbr")).clear();
		Thread.sleep(1000);
		driver.findElement(By.id("nmbr")).sendKeys("8882811111");
		Thread.sleep(1000);
		// submit
		driver.findElement(By.id("update_submit")).click();
		Thread.sleep(2000);

		// clicking on the doctor appointment
		driver.findElement(By.xpath("(//div[@class='bkng_services_prfl'])/div/a[2]")).click();
		Thread.sleep(3000);
		// clicking on the book appointment
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[1]/div/div/div[2]/div/div[2]/div[4]/div/a"))
				.click();
		Thread.sleep(1000);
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
		if (driver.findElement(By.xpath("(//div[@class='slots'])[2]/div[1]/span")).isDisplayed()) {
			// afternoon slot
			driver.findElement(By.xpath("(//div[@class='slots'])[2]/div[1]/span")).click();
			Thread.sleep(2000);

		} else if (driver.findElement(By.xpath("(//div[@class='slots'])[3]/div[1]/span")).isDisplayed()) {
			// evening slot
			driver.findElement(By.xpath("(//div[@class='slots'])[3]/div[1]/span")).click();
			Thread.sleep(1000);

		} else {
			// night slot
			driver.findElement(By.xpath("(//div[@class='slots'])[4]/div[1]/span")).click();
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
		driver.findElement(By.cssSelector("input#advance_field")).sendKeys("550");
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
		Thread.sleep(2000);

		// clicking on the confirmed
		driver.findElement(By.cssSelector("a.btn-loader.status_links.cnfrd_btn.tooltipped")).click();
		Thread.sleep(2000);
		// clicking on the first patient id
		WebElement pat = driver.findElement(By.xpath("(//tr[@class='consultRow odd'])[1]/td[2]/a"));
		pat.click();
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
		Thread.sleep(3000);
		driver.switchTo().window(parentwind);
		Thread.sleep(2000);
		// closing
		driver.findElement(By.cssSelector("div#modalApmntShow>div>div>span:nth-of-type(1)")).click();
		Thread.sleep(1000);

		// clicking on the cm icon
		driver.findElement(By.xpath("/html/body/header/nav/ul/li/a/div/div[1]/img")).click();
		Thread.sleep(1000);
		// clicking on sign out
		driver.findElement(By.xpath("/html/body/header/nav/ul/li/ul/li[5]/a")).click();
		Thread.sleep(1000);
		// navigate
		driver.navigate().to("https://customer.nanohealthplan.com/users/sign_in");
		Thread.sleep(2000);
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
		// searching with the name
		driver.findElement(By.cssSelector("input#frst_nm")).sendKeys("Demodemodoctor" + Keys.ENTER);
		Thread.sleep(2000);
		// clicking on the consult
		// driver.findElement(By.xpath("(//a[text()='Consult'])[2]")).click();
		// Thread.sleep(2000);
		// clicking on the patient name
		driver.findElement(By.xpath("//a[text()='Demo Demodoctor']")).click();
		// driver.findElement(By.xpath("//a[text()='Demo Doctorapt']")).click();
		Thread.sleep(2000);
		// clicking on the add prescription
		driver.findElement(By.xpath("//button[text()='Add Prescription']")).click();
		Thread.sleep(2000);
		Robot robot12 = new Robot();
		for (int i = 0; i < 1; i++) {
			robot12.keyPress(KeyEvent.VK_CONTROL);
			robot12.keyPress(KeyEvent.VK_ADD);
			robot12.keyRelease(KeyEvent.VK_ADD);
			robot12.keyRelease(KeyEvent.VK_CONTROL);
		}
	}

	@Test(priority = 1)
	public void consultationtype() throws Exception {
		driver.findElement(By.xpath("(//label[text()='In-person'])[1]")).click();
		Thread.sleep(1000);
	}

	@Test(priority = 2)
	public void Accompainedby() throws Exception {
		driver.findElement(By.id("healthHistoryTxt")).sendKeys("demo test");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("healthHistoryTxt")).sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("healthHistoryTxt")).sendKeys("demo test2");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		WebElement video = driver.findElement(By.xpath("(//label[text()='In-person'])[1]"));
//		video.click();
	}

	@Test(priority = 3)
	public void Patienthistory() throws Exception {
		Thread.sleep(1000);
		// patient history
		driver.findElement(By.xpath("(//div[@class='section_body'])[2]/textarea")).sendKeys("demo");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//div[@class='section_body'])[2]/textarea")).sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//div[@class='section_body'])[2]/textarea")).sendKeys("demo1");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//div[@class='section_body'])[2]/textarea")).sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//div[@class='section_body'])[2]/textarea")).sendKeys("demo2");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//div[@class='section_body'])[2]/textarea")).sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//div[@class='section_body'])[2]/textarea")).sendKeys("demo3");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Robot robot = new Robot();
		for (int i = 0; i <= 4; i++) {
			robot.keyPress(KeyEvent.VK_UP);
			Thread.sleep(1000);
		}
	}

	@Test(priority = 4)
	public void symptoms() throws Exception {
		Thread.sleep(1000);
		driver.findElement(By.id("doctor_visit_symptoms")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("doctor_visit_symptoms")).sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		// enterng the duration
		driver.findElement(By.name("doctor_visit[symptoms][][dur]")).sendKeys("1");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the dropdown
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// selecting the week
		driver.findElement(By.xpath("//li[text()='Week']")).click();
		Thread.sleep(2000);
		// WebElement sym = driver.findElement(By.id("doctor_visit_symptoms"));
		// JavascriptExecutor js = (JavascriptExecutor) driver;
		// js.executeScript("arguments[0].click();", sym);
		// Thread.sleep(2000);
		for (int i = 0; i <= 2; i++) {
			driver.findElement(By.id("doctor_visit_symptoms")).sendKeys(Keys.RIGHT);
			Thread.sleep(1000);
		}
		for (int i = 0; i <= 2; i++) {
			driver.findElement(By.id("doctor_visit_symptoms")).sendKeys(Keys.LEFT);
			Thread.sleep(1000);
		}
		driver.findElement(By.id("doctor_visit_symptoms")).sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		// driver.findElement(By.id("doctor_visit_symptoms")).sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		// duration
		driver.findElement(By.xpath("(//input[@name='doctor_visit[symptoms][][dur]'])[2]")).sendKeys("20");
		Thread.sleep(1000);
		driver.findElement(By.id("doctor_visit_symptoms")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("doctor_visit_symptoms")).sendKeys("gg");
		Thread.sleep(1000);
		driver.findElement(By.id("doctor_visit_symptoms")).sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		// duration
		driver.findElement(By.xpath("(//input[@name='doctor_visit[symptoms][][dur]'])[3]")).sendKeys("20");
		Thread.sleep(2000);
		// removing
		driver.findElement(By.xpath("(//div[@id='input_close'])[3]")).click();
		Thread.sleep(1000);
		// removing
		driver.findElement(By.xpath("(//div[@id='input_close'])[2]")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("doctor_visit_symptoms")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("doctor_visit_symptoms")).sendKeys(Keys.ESCAPE);
		Thread.sleep(2000);

	}

	@Test(priority = 5)
	public void comorbidity1() throws Exception {
		Thread.sleep(1000);
		driver.findElement(By.id("doctor_visit_comorbidity")).click();
		Thread.sleep(3000);
		Robot robo1 = new Robot();
		robo1.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(1000);
		driver.findElement(By.name("doctor_visit[comorbidity][][dur]")).sendKeys("2");
		Thread.sleep(1000);
		// clicking on notes icon
		driver.findElement(By.xpath("//div[@class='input_note_cmrb']/i")).click();
		Thread.sleep(1000);
		// adding notes
		driver.findElement(By.name("doctor_visit[comorbidity][][note]")).sendKeys("demo 1");
		Thread.sleep(1000);
		// closing the notes icon
		driver.findElement(By.xpath("//div[@class='input_note_cmrb']/i")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@id='doctor_visit_comorbidity']")).sendKeys("c");
		Thread.sleep(3000);
		Robot robot2 = new Robot();
		for (int i = 0; i <= 2; i++) {
			robot2.keyPress(KeyEvent.VK_RIGHT);
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		}
		for (int i = 0; i <= 2; i++) {
			robot2.keyPress(KeyEvent.VK_LEFT);
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		}
		robot2.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@name='doctor_visit[comorbidity][][dur]'])[2]")).sendKeys("12");
		Thread.sleep(1000);
		// clicking on the month
		driver.findElement(By.xpath("(//span[@class='selection'])[2]")).click();
		Thread.sleep(1000);
		// selecting the week
		driver.findElement(By.xpath("//li[text()='Weeks']")).click();
		Thread.sleep(1000);
		// clicking on notes icon
		driver.findElement(By.xpath("(//div[@class='input_note_cmrb']/i)[2]")).click();
		Thread.sleep(1000);
		// adding the notes
		driver.findElement(By.xpath("(//input[@name='doctor_visit[comorbidity][][note]'])[2]")).sendKeys("Demo 2");
		Thread.sleep(1000);
		// closing the notes
		driver.findElement(By.xpath("(//div[@class='input_note_cmrb']/i)[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@id='doctor_visit_comorbidity'])")).click();
		Thread.sleep(1000);
		Robot robot3 = new Robot();
		for (int i = 0; i <= 2; i++) {
			robot3.keyPress(KeyEvent.VK_RIGHT);
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

		}
		robot3.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@name='doctor_visit[comorbidity][][dur]'])[3]")).sendKeys("2");
		Thread.sleep(1000);
		// close
		driver.findElement(By.xpath("(//div[@class='input_close_cmrb'])[3]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@id='doctor_visit_comorbidity'])")).click();
		Thread.sleep(1000);
		Robot robot4 = new Robot();
		robot4.keyPress(KeyEvent.VK_ESCAPE);
		Thread.sleep(2000);
	}

	@Test(priority = 6)
	public void diagnosis() throws Exception {
		Thread.sleep(1000);
		driver.findElement(By.id("doctor_visit_diagnosis")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("doctor_visit_diagnosis")).sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// duration
		driver.findElement(By.name("doctor_visit[diagnosis][][dur]")).sendKeys("1");
		Thread.sleep(3000);
//		Robot robot = new Robot();
//		robot.keyPress(KeyEvent.VK_CONTROL);
//		robot.keyPress(KeyEvent.VK_ADD);
//		robot.keyRelease(KeyEvent.VK_ADD);
//		robot.keyRelease(KeyEvent.VK_CONTROL);
//		Thread.sleep(1000);
		// clicking on the notes icon
		driver.findElement(By.xpath("(//div[@class='input_note_diag'])[1]/img")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// adding notes
		driver.findElement(By.name("doctor_visit[diagnosis][][note]")).sendKeys("Diagnosis demo1");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the notes icon again to close
		driver.findElement(By.xpath("(//div[@class='input_note_diag'])[1]/img")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("doctor_visit_diagnosis")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("doctor_visit_diagnosis")).sendKeys(Keys.RIGHT);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("doctor_visit_diagnosis")).sendKeys(Keys.RIGHT);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("doctor_visit_diagnosis")).sendKeys(Keys.RIGHT);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("doctor_visit_diagnosis")).sendKeys(Keys.LEFT);
		Thread.sleep(1000);
		driver.findElement(By.id("doctor_visit_diagnosis")).sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		// duration
		driver.findElement(By.xpath("(//input[@name='doctor_visit[diagnosis][][dur]'])[2]")).sendKeys("3");
		Thread.sleep(1000);
		// clicking on the calendar
//		driver.findElement(By.xpath(
//				"/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[17]/div[2]/div/div[1]/div[2]/div[5]/input"))
//				.click();
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("//button[text()='1']")).click();
//		Thread.sleep(1000);

		// duration
		// driver.findElement(By.xpath("(//input[@name='doctor_visit[diagnosis][][dur]'])[2]")).sendKeys("25");
		// Thread.sleep(2000);
		// clicking on the month
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[5]/div[2]/div/div[1]/div[2]/div[4]/span/span[1]/span/span[1]")).click();
		// Thread.sleep(1000);
		// selecting the days
		// driver.findElement(By.xpath("//li[text()='Days']")).click();
		// Thread.sleep(2000);
		// adding notes
		driver.findElement(By.xpath("(//div[@class='input_note_diag'])[2]/img")).click();
		Thread.sleep(1000);
		// entering the notes
		driver.findElement(By.xpath("(//input[@name='doctor_visit[diagnosis][][note]'])[2]"))
				.sendKeys("Diagnosis demo2");
		Thread.sleep(1000);
		// clicking on the notes again to close
		driver.findElement(By.xpath("(//div[@class='input_note_diag'])[2]/img")).click();
		Thread.sleep(1000);
		// removing
		driver.findElement(By.xpath("(//div[@class=\"input_close_diag\"])[2]/i")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("doctor_visit_diagnosis")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("doctor_visit_diagnosis")).sendKeys(Keys.PAGE_DOWN);
		Thread.sleep(1000);
	}

//	@Test(priority = 7)
//	public void windowsize2() throws Exception {
//		Robot robot = new Robot();
//		for (int i = 0; i <= 2; i++) {
//			robot.keyPress(KeyEvent.VK_CONTROL);
//			robot.keyPress(KeyEvent.VK_SUBTRACT);
//			robot.keyRelease(KeyEvent.VK_SUBTRACT);
//			robot.keyRelease(KeyEvent.VK_CONTROL);
//			Thread.sleep(3000);
//		}
//	}

	@Test(priority = 7)
	public void Painscale() throws Exception {
		driver.findElement(By.cssSelector("input#bp-s")).sendKeys(Keys.PAGE_DOWN);
		Thread.sleep(1000);
		// selecting the pain scale
		driver.findElement(By.xpath("(//div[@class='icon'])[1]")).click();
		Thread.sleep(1000);
//		Robot robot5 = new Robot();
//		robot5.keyPress(KeyEvent.VK_PAGE_DOWN);
//		Thread.sleep(1000);
	}

//		// WHR
//		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[16]/div/input[2]"))
//				.click();
//		Thread.sleep(1000);

//	@Test(enabled = false)
//	public void windowsize() throws Exception {
//		Robot robot1 = new Robot();
//		for (int i = 0; i <= 3; i++) {
//			robot1.keyPress(KeyEvent.VK_CONTROL);
//			robot1.keyPress(KeyEvent.VK_SUBTRACT);
//			robot1.keyRelease(KeyEvent.VK_SUBTRACT);
//			robot1.keyRelease(KeyEvent.VK_CONTROL);
//			Thread.sleep(2000);
//		}
//	}

	@Test(priority = 8)
	public void medications() throws Exception {
		Thread.sleep(3000);
		driver.findElement(By.id("patient_prescription_header_patient_prescription_lines_attributes_0_brand_name"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.id("patient_prescription_header_patient_prescription_lines_attributes_0_brand_name"))
				.sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		// clicking on the notes
		driver.findElement(By.xpath("(//img[@data-tooltip='More'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//img[@data-tooltip='Less'])[1]")).click();
		Thread.sleep(1000);

		// another
		driver.findElement(By.xpath(
				"/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[19]/div/div[2]/div/div[1]/div[2]/div/div[2]/div/input[1]"))
				.sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		// clicking on the notes
		driver.findElement(By.xpath("(//img[@data-tooltip='More'])[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//img[@data-tooltip='Less'])[2]")).click();
		Thread.sleep(1000);
		// removing
		driver.findElement(By.xpath("(//i[@class='fa fa-times-circle'])[3]")).click();
		Thread.sleep(1000);
		// driver.findElement(By.xpath("(//i[@class='fa
		// fa-times-circle'])[2]")).click();
		// Thread.sleep(1000);
		// clicking on the ? img to add new brand
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[9]/div/div[2]/div/div[1]/div/div/div[1]/div/img")).click();
		// Thread.sleep(2000);
		// entering the brand name
		// driver.findElement(By.id("brand_master_brand_name")).sendKeys("Pre Brand2");
		// Thread.sleep(1000);
		// clicking on the form type
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/b/b/div[5]/form/div/div[2]/div[1]/input")).click();
		// Thread.sleep(1000);
		// selecting the tablet
		// driver.findElement(By.xpath("(//li/span[text()='Tablet'])[1]")).click();
		// Thread.sleep(2000);
		// entering the desc
		// driver.findElement(By.id("brand_master_brand_desc")).sendKeys("Pre Brand1");
		// Thread.sleep(2000);
		// submit
		// driver.findElement(By.xpath("(//input[@type='submit'])[3]")).click();
		// Thread.sleep(2000);
		// dosage
		// for(int i=0; i<4; i++) {
		// driver.findElement(By.id("patient_prescription_header_patient_prescription_lines_attributes_0_mrng")).sendKeys(Keys.DOWN);
		// Thread.sleep(1000);
		// }
		// medicine
		// driver.findElement(By.id("patient_prescription_header_patient_prescription_lines_attributes_0_mrng")).sendKeys(Keys.ENTER);
		// Thread.sleep(2000);
		// route
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[9]/div/div[2]/div/div[1]/div/div/div[4]/div/span/span[1]/span")).click();
		// Thread.sleep(1000);
		// driver.findElement(By.xpath("//li[text()='Oral']")).click();
		// Thread.sleep(1000);
		// time
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[9]/div/div[2]/div/div[1]/div/div/div[5]/div/span/span[1]/span")).click();
		// Thread.sleep(1000);
		// driver.findElement(By.xpath("//li[text()='Before Food']")).click();
		// Thread.sleep(1000);
		// frequency
		// driver.findElement(By.id("patient_prescription_header_patient_prescription_lines_attributes_0_frequency")).sendKeys("D");
		// Thread.sleep(1000);
		// driver.findElement(By.id("patient_prescription_header_patient_prescription_lines_attributes_0_frequency")).sendKeys(Keys.DOWN);
		// Thread.sleep(1000);
		// driver.findElement(By.id("patient_prescription_header_patient_prescription_lines_attributes_0_frequency")).sendKeys(Keys.ENTER);
		// Thread.sleep(1000);
		// duration
		// driver.findElement(By.id("patient_prescription_header_patient_prescription_lines_attributes_0_end_duration")).sendKeys("25");
		// Thread.sleep(2000);
		// notes
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[9]/div/div[2]/div/div[1]/div/div/div[9]/a/img[1]")).click();
		// Thread.sleep(2000);
		// adding salt details
		// driver.findElement(By.id("patient_prescription_header_patient_prescription_lines_attributes_0_brand_descript")).sendKeys("TSD");
		// Thread.sleep(1000);
		// notes
		// driver.findElement(By.id("patient_prescription_header_patient_prescription_lines_attributes_0_note")).sendKeys("test
		// notes1");
		// Thread.sleep(1000);
		// closing
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[9]/div/div[2]/div/div[1]/div/div/div[9]/a/img[2]")).click();
		// Thread.sleep(2000);

		/////////////////////////////////////////////////////////////////
		// + to add
		/*
		 * driver.findElement(By.xpath("(//i[text()='add'])[1]")).click();
		 * Thread.sleep(1000); driver.findElement(By.xpath(
		 * "/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[9]/div/div[2]/div/div[1]/div[2]/div/div[2]/div/input[1]"
		 * )).click(); Robot robot3 = new Robot(); robot3.keyPress(KeyEvent.VK_ENTER);
		 * Thread.sleep(2000); //dosage for(int i=0; i<3; i++) {
		 * driver.findElement(By.xpath(
		 * "/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[9]/div/div[2]/div/div[1]/div[2]/div/div[3]/div[1]/div[1]/div/input"
		 * )).sendKeys(Keys.DOWN); Thread.sleep(1000); } driver.findElement(By.xpath(
		 * "/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[9]/div/div[2]/div/div[1]/div[2]/div/div[3]/div[1]/div[1]/div/input"
		 * )).sendKeys(Keys.ENTER); Thread.sleep(1000); //frequency for(int i=0; i<3;
		 * i++) { driver.findElement(By.xpath(
		 * "/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[9]/div/div[2]/div/div[1]/div[2]/div/div[6]/div/input"
		 * )).sendKeys(Keys.DOWN); Thread.sleep(1000); driver.findElement(By.xpath(
		 * "/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[9]/div/div[2]/div/div[1]/div[2]/div/div[6]/div/input"
		 * )).sendKeys(Keys.ENTER); Thread.sleep(1000); } //duration
		 * driver.findElement(By.xpath(
		 * "/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[9]/div/div[2]/div/div[1]/div[2]/div/div[7]/div/input"
		 * )).clear(); Thread.sleep(2000); driver.findElement(By.xpath(
		 * "/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[9]/div/div[2]/div/div[1]/div[2]/div/div[7]/div/input"
		 * )).sendKeys("2"); Thread.sleep(2000); driver.findElement(By.xpath(
		 * "/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[9]/div/div[2]/div/div[1]/div[2]/div/div[8]/div/span/span[1]/span/span[1]"
		 * )).click(); Thread.sleep(1000);
		 * driver.findElement(By.xpath("//li[text()='Weeks']")).click();
		 * Thread.sleep(1000);
		 * /////////////////////////////////////////////////////////////////////////////
		 * ///////////////////////////////// //another medicine
		 * driver.findElement(By.xpath("(//i[text()='add'])[1]")).click();
		 * Thread.sleep(2000); driver.findElement(By.xpath(
		 * "/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[9]/div/div[2]/div/div[1]/div[3]/div/div[2]/div/input[1]"
		 * )).click(); Thread.sleep(2000); Robot robot4 = new Robot(); for(int i=0; i<3;
		 * i++) { robot4.keyPress(KeyEvent.VK_RIGHT); Thread.sleep(1000); }
		 * 
		 * robot4.keyPress(KeyEvent.VK_ENTER); Thread.sleep(1000); //dosage for(int i=0;
		 * i<2; i++) { driver.findElement(By.xpath(
		 * "/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[9]/div/div[2]/div/div[1]/div[3]/div/div[3]/div[1]/div[1]/div/input"
		 * )).sendKeys(Keys.DOWN); Thread.sleep(1000); } driver.findElement(By.xpath(
		 * "/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[9]/div/div[2]/div/div[1]/div[3]/div/div[3]/div[1]/div[1]/div/input"
		 * )).sendKeys(Keys.ENTER); Thread.sleep(1000); //frequency for(int i=0; i<3;
		 * i++) { driver.findElement(By.xpath(
		 * "/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[9]/div/div[2]/div/div[1]/div[3]/div/div[6]/div/input"
		 * )).sendKeys(Keys.DOWN); Thread.sleep(1000); } driver.findElement(By.xpath(
		 * "/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[9]/div/div[2]/div/div[1]/div[3]/div/div[6]/div/input"
		 * )).sendKeys(Keys.ENTER); Thread.sleep(1000); //duration
		 * driver.findElement(By.xpath(
		 * "/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[9]/div/div[2]/div/div[1]/div[3]/div/div[7]/div/input"
		 * )).clear(); Thread.sleep(1000); driver.findElement(By.xpath(
		 * "/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[9]/div/div[2]/div/div[1]/div[3]/div/div[7]/div/input"
		 * )).sendKeys("2"); Thread.sleep(1000); driver.findElement(By.xpath(
		 * "/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[9]/div/div[2]/div/div[1]/div[3]/div/div[8]/div/span/span[1]/span/span[1]"
		 * )).click(); Thread.sleep(1000);
		 * driver.findElement(By.xpath("//li[text()='Weeks']")).click();
		 * Thread.sleep(1000);
		 * 
		 * //notes WebElement notes3 = driver.findElement(By.xpath(
		 * "/html/body/main/div/div[2]/div/div[3]/div/div/div/div[2]/form/div[7]/div/div[2]/div/div[1]/div[3]/div/div[9]/a/img[1]"
		 * )); notes3.click(); Thread.sleep(2000); //entering notes
		 * driver.findElement(By.xpath(
		 * "/html/body/main/div/div[2]/div/div[3]/div/div/div/div[2]/form/div[7]/div/div[2]/div/div[1]/div[3]/div/div[14]/div/input"
		 * )).sendKeys("demo notes 3"); Thread.sleep(1000); //clikcing again on notes to
		 * close WebElement notes4 = driver.findElement(By.xpath(
		 * "/html/body/main/div/div[2]/div/div[3]/div/div/div/div[2]/form/div[7]/div/div[2]/div/div[1]/div[3]/div/div[9]/a/img[2]"
		 * )); notes4.click();
		 * 
		 */
		Thread.sleep(2000);
		Robot robot5 = new Robot();
		robot5.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);
		// past medication
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[20]/div/div[2]/div/div[2]/a/i")).click();
		// Thread.sleep(2000);
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[20]/div/div[2]/div/div[1]/div/div/div[2]/div/input[1]")).click();
		// Thread.sleep(2000);
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[20]/div/div[2]/div/div[1]/div/div/div[2]/div/input[1]")).sendKeys(Keys.ENTER);
		// Thread.sleep(2000);
	}

	@Test(priority = 9)
	public void Nextvisitdateandtype() throws Exception {
		driver.findElement(By.id("doctor_visit_nxt_vst_dur")).sendKeys("20");
		Thread.sleep(2000);
		// clicking on the dropdown
//		driver.findElement(By.xpath("(//span[@class='selection'])[9]")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
//		// weeks
//		driver.findElement(By.xpath("//li[text()='Weeks']")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// next visit type
		WebElement nvt = driver.findElement(By.xpath("(//label[text()='In-person'])[2]"));
		nvt.click();
		Thread.sleep(1000);
	}

	@Test(priority = 10)
	public void Labss() throws Exception {
		Thread.sleep(2000);
		driver.findElement(By.id("recommended_lab_input_helper")).sendKeys("Ecg");
		Thread.sleep(1000);
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(1000);
		// selecting through cursor
		driver.findElement(By.xpath("//a[text()='Full body check']")).click();
		Thread.sleep(1000);
		// selecting through enter button
		driver.findElement(By.id("recommended_lab_input_helper")).sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		// selecting through enter button
		driver.findElement(By.id("recommended_lab_input_helper")).sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		// removing
		driver.findElement(By.xpath("(//i[@class='material-icons close lab_chip_close'])[4]")).click();
		Thread.sleep(2000);
		// removing
		driver.findElement(By.xpath("(//i[@class='material-icons close lab_chip_close'])[3]")).click();
		Thread.sleep(2000);
		// request
		driver.findElement(By.xpath("(//a[text()='Request'])[1]")).click();
		Thread.sleep(2000);
		// clicking on request again
		driver.findElement(By.id("requestLabs")).click();
		Thread.sleep(3000);
		/*
		 * //clicking on the save button
		 * driver.findElement(By.xpath("(//input[@id='saveBtn'])[2]")).click();
		 * Thread.sleep(2000);
		 */
	}

	@Test(priority = 11)
	public void Comments() throws Exception {
		// clicking on the procedures
		driver.findElement(By.id("packages_input")).click();
		Thread.sleep(2000);
		// prescription comments
		driver.findElement(By.id("prescriptionComments")).sendKeys("test comments");
		Thread.sleep(1000);
		driver.findElement(By.id("prescriptionComments")).sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		driver.findElement(By.id("prescriptionComments")).sendKeys("test comments2");
		Thread.sleep(1000);
	}

	@Test(priority = 11)
	public void Proceduress() throws Exception {
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);

		driver.findElement(By.id("packages_input")).sendKeys("Covid");
		Thread.sleep(2000);
		Robot robot11 = new Robot();
		robot11.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(1000);
		// selecting through cursor
		driver.findElement(By.xpath("//a[text()='Covid19 FullProtection']")).click();
		Thread.sleep(2000);
		// selecting through enter button
		driver.findElement(By.id("packages_input")).sendKeys(Keys.ENTER);
		Thread.sleep(2000);
		// selecting through enter button
		driver.findElement(By.id("packages_input")).sendKeys(Keys.ENTER);
		Thread.sleep(2000);
		// removing
		driver.findElement(By.xpath("(//i[@class='material-icons close package_chip_close'])[4]")).click();
		Thread.sleep(2000);
		// removing
		driver.findElement(By.xpath("(//i[@class='material-icons close package_chip_close'])[3]")).click();
		Thread.sleep(3000);

//		// prescription comments
//		driver.findElement(By.id("prescriptionComments")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.id("prescriptionComments")).sendKeys("test comments");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
//		driver.findElement(By.id("prescriptionComments")).sendKeys(Keys.ENTER);
//		driver.findElement(By.id("prescriptionComments")).sendKeys("test comments2");
//		Thread.sleep(1000);

	}

	@Test(priority = 13)
	public void Saving() throws Exception {
		// save as draft
		driver.findElement(By.xpath("//input[@value='Save as Draft']")).click();
		Thread.sleep(2000);
		// clicking on the add prescription
		driver.findElement(By.xpath("//button[text()='Add Prescription']")).click();
		Thread.sleep(2000);
		// save
		driver.findElement(By.id("saveBtn")).click();
		Thread.sleep(3000);
	}

	@Test(priority = 14)
	public void pdfss() throws Exception {
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);
		// without header & footer
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div[2]/a[1]/img")).click();
		Thread.sleep(2000);
		// with header and footer
		String parentwind = driver.getWindowHandle();
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div[2]/a[2]/img")).click();
		Thread.sleep(1000);
		Set<String> childwindow = driver.getWindowHandles();
		for (String handle : childwindow) {
			if (!handle.equals(parentwind)) {
				Thread.sleep(2000);
				driver.switchTo().window(parentwind);
			}
		}
		Thread.sleep(3000);
		// sharing
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div[2]/a[3]/img")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("emails")).clear();
		driver.findElement(By.id("phone")).clear();
		Thread.sleep(1000);
		driver.findElement(By.id("emails")).sendKeys("sunil.kommayella@nanohealth.in");
		Thread.sleep(2000);
		// submit
		driver.findElement(By.xpath("(//input[@name='commit'])[2]")).click();
		Thread.sleep(10000);
		// clicking on the edit button
		driver.findElement(By.cssSelector("a.tooltipped.add-rescription-button.btn.green.editButton")).click();
		Thread.sleep(2000);
		// changing the duration 20 to 30 days
		Robot robot1 = new Robot();
		robot1.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);
		driver.findElement(By.id("doctor_visit_nxt_vst_dur")).clear();
		Thread.sleep(1000);
		driver.findElement(By.id("doctor_visit_nxt_vst_dur")).sendKeys("30");
		Thread.sleep(3000);
		driver.findElement(By.id("saveBtn")).click();
		Thread.sleep(2000);
		Robot robot2 = new Robot();
		robot2.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);
		// without header & footer
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div[2]/a[1]/img")).click();
		Thread.sleep(3000);
		// with header & footer
		String parentwind1 = driver.getWindowHandle();
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div[2]/a[2]/img")).click();
		Thread.sleep(2000);
		Set<String> childwind1 = driver.getWindowHandles();
		for (String handle : childwind1) {
			if (!childwind1.equals(parentwind1)) {
				Thread.sleep(2000);
				driver.switchTo().window(parentwind1);
			}
		}
		Thread.sleep(1000);
		// sharing
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div[2]/a[3]/img")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("emails")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.id("phone")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.id("emails")).sendKeys("sunil.kommayella@nanohealth.in");
		Thread.sleep(2000);
		// submit
		driver.findElement(By.xpath("(//input[@name='commit'])[2]")).click();
		Thread.sleep(12000);
		// close
		driver.findElement(By.cssSelector("a.left.btn.btn-loader.orange")).click();
		Thread.sleep(2000);
//		// medical summary
//		driver.findElement(By.xpath("/html/body/main/div[1]/div[2]/div[1]/div[2]/div/div[1]/div/div/div[4]/a[1]/img"))
//				.click();
//		Thread.sleep(2000);
		// patient history
		Robot robot4 = new Robot();
		robot4.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		driver.findElement(By.id("patientHistoryBtn")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[text()='Prescription']")).click();
		Thread.sleep(2000);
		// String parentwind = driver.getWindowHandle();
		driver.findElement(By.xpath("(//a[@data-tooltip='Print With Header & Footer'])[1]")).click();
		Thread.sleep(1000);
		Robot robot14 = new Robot();
		robot14.keyPress(KeyEvent.VK_CONTROL);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		robot14.keyPress(KeyEvent.VK_W);
		Thread.sleep(1000);
//		Set<String> childwind = driver.getWindowHandles();
//		for (String handle : childwind) {
//			if (!handle.equals(parentwind)) {
//				driver.switchTo().window(parentwind);
//				Thread.sleep(2000);
//			}
//		}
		// clicking on the print without header & footer.
		driver.findElement(By.xpath("(//a[@data-tooltip='Print Without Header & Footer'])[1]")).click();
		Thread.sleep(3000);
		// share invoice
		driver.findElement(By.xpath("(//a[@data-tooltip='Share Prescription'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("emails")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("phone")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("emails")).sendKeys("sunil.kommayella@nanohealth.in");
		Thread.sleep(12000);
		// submit
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div[25]/div/div[2]/form/div[2]/input")).click();
		Thread.sleep(5000);
		// clicking on the prescription
		driver.findElement(By.xpath("//span[text()='Prescription']")).click();
		Thread.sleep(2000);
	}

	@Test(enabled = false)
	public void Vitals() throws Exception {
		// pulse
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[13]/div[1]/div/input[2]")).sendKeys("100");
		// height
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[13]/div[2]/div/input[2]")).sendKeys("175");
		// weight
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[13]/div[3]/div/input[2]")).sendKeys("68");
		// waist
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[13]/div[4]/div/input[2]")).sendKeys("34");
		// hip
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[13]/div[5]/div/input[2]")).sendKeys("32");
		Thread.sleep(3000);
		// temp
		driver.findElement(
				By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[13]/div[6]/div/input[2]"))
				.sendKeys("100");
		// bmi clicking
		driver.findElement(
				By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[19]/div[1]/div/input[2]"))
				.click();
		Thread.sleep(1000);
		// sp02%
		driver.findElement(
				By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[19]/div[2]/div/input[2]"))
				.sendKeys("50");
		Thread.sleep(1000);
		// whr clicking
		driver.findElement(
				By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[19]/div[3]/div/input[2]"))
				.click();
		Thread.sleep(1000);
	}

	@Test(enabled = false)
	public void windowsize123() throws Exception {
		Robot robot = new Robot();
		for (int i = 0; i <= 2; i++) {
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_ADD);
			robot.keyRelease(KeyEvent.VK_ADD);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			Thread.sleep(2000);
		}
	}

	@Test(enabled = false)
	public void Procedures() throws Exception {
		Thread.sleep(1000);
		driver.findElement(By.id("packages_input")).sendKeys("Covid");
		Thread.sleep(2000);
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(1000);
		// selecting through cursor
		driver.findElement(By.xpath("//a[text()='Covid19 FullProtection']")).click();
		Thread.sleep(2000);
		// selecting through enter button
		driver.findElement(By.id("packages_input")).sendKeys(Keys.ENTER);
		Thread.sleep(2000);
		// selecting through enter button
		driver.findElement(By.id("packages_input")).sendKeys(Keys.ENTER);
		Thread.sleep(2000);
		// removing
		driver.findElement(By.xpath("(//i[@class='material-icons close package_chip_close'])[4]")).click();
		Thread.sleep(2000);
		// removing
		driver.findElement(By.xpath("(//i[@class='material-icons close package_chip_close'])[3]")).click();
		Thread.sleep(2000);
	}

	@Test(enabled = false)
	public void Labs() throws Exception {
		Thread.sleep(2000);
		driver.findElement(By.id("recommended_lab_input_helper")).sendKeys("Ecg");
		Thread.sleep(1000);
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(1000);
		// selecting through cursor
		driver.findElement(By.xpath("//a[text()='Full body check']")).click();
		Thread.sleep(1000);
		// selecting through enter button
		driver.findElement(By.id("recommended_lab_input_helper")).sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		// selecting through enter button
		driver.findElement(By.id("recommended_lab_input_helper")).sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		// removing
		driver.findElement(By.xpath("(//i[@class='material-icons close lab_chip_close'])[4]")).click();
		Thread.sleep(2000);
		// removing
		driver.findElement(By.xpath("(//i[@class='material-icons close lab_chip_close'])[3]")).click();
		Thread.sleep(2000);
		// request
		driver.findElement(By.xpath("(//a[text()='Request'])[1]")).click();
		Thread.sleep(2000);
		// clicking on request again
		driver.findElement(By.id("requestLabs")).click();
		Thread.sleep(3000);
		/*
		 * //clicking on the save button
		 * driver.findElement(By.xpath("(//input[@id='saveBtn'])[2]")).click();
		 * Thread.sleep(2000);
		 */

	}

	@Test(enabled = false)
	public void nextvisitdate() throws Exception {
		driver.findElement(By.id("doctor_visit_nxt_vst_dur")).sendKeys("20");
		Thread.sleep(2000);
		// comments
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[25]/div/input[2]"))
				.sendKeys("demo test comments");
		Thread.sleep(1000);
		// save as draft
		driver.findElement(By.xpath("(//input[@name='create'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the add prescription
		driver.findElement(By.xpath("//button[text()='Add Prescription']")).click();
		Thread.sleep(3000);
		Robot robot = new Robot();
		for (int i = 0; i <= 1; i++) {
			robot.keyPress(KeyEvent.VK_PAGE_DOWN);
			Thread.sleep(1000);
		}
		// saving
		driver.findElement(By.xpath("(//input[@name='create'])[2]")).click();
		Thread.sleep(5000);
	}

	@Test(enabled = false)
	public void pdfs() throws Exception {
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);
		// without header & footer
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div[2]/a[1]/img")).click();
		Thread.sleep(2000);
		// with header and footer
		String parentwind = driver.getWindowHandle();
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div[2]/a[2]/img")).click();
		Thread.sleep(1000);
		Set<String> childwindow = driver.getWindowHandles();
		for (String handle : childwindow) {
			if (!handle.equals(parentwind)) {
				Thread.sleep(2000);
				driver.switchTo().window(parentwind);
			}
		}
		Thread.sleep(3000);
		// sharing
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div[2]/a[3]/img")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("emails")).clear();
		driver.findElement(By.id("phone")).clear();
		Thread.sleep(1000);
		driver.findElement(By.id("emails")).sendKeys("sunil.kommayella@nanohealth.in");
		Thread.sleep(2000);
		// submit
		driver.findElement(By.xpath("(//input[@name='commit'])[2]")).click();
		Thread.sleep(2000);
		// clicking on the edit button
		driver.findElement(By.xpath("//a[text()='Edit']")).click();
		Thread.sleep(2000);
		// changing the duration 20 to 30 days
		Robot robot1 = new Robot();
		robot1.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);
		driver.findElement(By.id("doctor_visit_nxt_vst_dur")).clear();
		Thread.sleep(1000);
		driver.findElement(By.id("doctor_visit_nxt_vst_dur")).sendKeys("30");
		Thread.sleep(3000);
		driver.findElement(By.id("saveBtn")).click();
		Thread.sleep(2000);
		Robot robot2 = new Robot();
		robot2.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);
		// without header & footer
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div[2]/a[1]/img")).click();
		Thread.sleep(3000);
		// with header & footer
		String parentwind1 = driver.getWindowHandle();
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div[2]/a[2]/img")).click();
		Thread.sleep(2000);
		Set<String> childwind1 = driver.getWindowHandles();
		for (String handle : childwind1) {
			if (!childwind1.equals(parentwind1)) {
				Thread.sleep(2000);
				driver.switchTo().window(parentwind1);
			}
		}
		Thread.sleep(1000);
		// sharing
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div[2]/a[3]/img")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("emails")).clear();
		Thread.sleep(1000);
		driver.findElement(By.id("phone")).clear();
		Thread.sleep(1000);
		driver.findElement(By.id("emails")).sendKeys("sunil.kommayella@nanohealth.in");
		Thread.sleep(2000);
		// submit
		driver.findElement(By.xpath("(//input[@name='commit'])[2]")).click();
		Thread.sleep(2000);
		// close
		driver.findElement(By.xpath("//a[text()='Close']")).click();
		Thread.sleep(2000);
		// medical summary
		driver.findElement(By.xpath("/html/body/main/div[1]/div[2]/div[1]/div[2]/div/div[1]/div/div/div[4]/a[1]/img"))
				.click();
		Thread.sleep(2000);
		// patient history
		Robot robot4 = new Robot();
		robot4.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		driver.findElement(By.id("patientHistoryBtn")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[text()='Prescription']")).click();
		Thread.sleep(1000);
	}

	@BeforeClass
	public void login() throws Exception {
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "\\driver\\chromedriver120.exe");
		ChromeOptions co = new ChromeOptions();
		co.addArguments("--remote-allow-origins=*");
		driver = new ChromeDriver(co);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://customer.nanohealthplan.com/users/sign_in");
		driver.manage().window().maximize();
		driver.findElement(By.id("user_login")).sendKeys("sunilcm@gmail.com");
		driver.findElement(By.id("user_password")).sendKeys("Demo@1234");
		// driver.findElement(By.xpath("/html/body/main/div[2]/div/div/div[2]/form/div[2]/i[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.name("commit")).click();
		Thread.sleep(4000);
		// selecting Role clicking on Clinic manager Role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[9]/div/div/div/div[2]")).click();
		Thread.sleep(3000);
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_WINDOWS);
		robot.keyPress(KeyEvent.VK_ALT);
		robot.keyPress(KeyEvent.VK_R);
		robot.keyRelease(KeyEvent.VK_WINDOWS);
		robot.keyRelease(KeyEvent.VK_ALT);
		robot.keyRelease(KeyEvent.VK_R);

	}

	@AfterClass
	public void afterClass() {

	}

}
