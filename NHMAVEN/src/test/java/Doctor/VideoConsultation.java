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
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class VideoConsultation {
	WebDriver driver;
	WebDriverWait wait;

	@Test(priority = 0)
	public void Bookingapt() throws Exception {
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
		driver.findElement(By.id("first_name")).sendKeys("test");
		driver.findElement(By.id("lst_name")).sendKeys("sunil");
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
		driver.findElement(By.id("nmbr")).sendKeys("8790098500");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// driver.findElement(By.id("email")).sendKeys("sunil.kommayella@nanohealth.in");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// fathername
		driver.findElement(By.id("name")).sendKeys("test father");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("address-line1")).sendKeys("Hyderabad");
		driver.findElement(By.name("adrs_line2")).sendKeys("Hyderabad");
		driver.findElement(By.id("landmark")).sendKeys("Ameerpet");
		// state
		driver.findElement(By.xpath("(//span[@class='selection'])[6]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()=' Andhra Pradesh']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// country
		driver.findElement(By.xpath("(//span[@class='selection'])[7]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath(" //li[text()='India']")).click();
		Thread.sleep(1000);
		// referred by
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[10]/div[2]/a")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/form/div[3]/div/div[2]/div/div[1]/div/div[3]/div/div"))
				.click();
		Thread.sleep(1000);
		// submit
		driver.findElement(By.xpath("(//div[@class='modal-footer'])[1]/span")).click();
		Thread.sleep(1000);
		// profile picture
		driver.findElement(By.id("patient_master_patient_questnr_value_details_attributes_4_result_value"))
				.sendKeys("C:\\Users\\Lenovo\\Pictures\\Screenshots\\Screenshot (1).png");
		Thread.sleep(1000);
		// id
		driver.findElement(By.id("patient_master_patient_questnr_value_details_attributes_5_result_value"))
				.sendKeys("C:\\Users\\Lenovo\\Pictures\\Screenshots\\Screenshot (2).png");
		Thread.sleep(1000);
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
		driver.findElement(By.xpath("(//div[@class='icon'])[2]")).click();
		Thread.sleep(1000);
		// Location
		// driver.findElement(By.xpath("(//div[@id='saved-addresses'])/div[1]")).click();
		// Thread.sleep(1000);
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
//		driver.findElement(By.xpath("//a[text()='Back']")).click();
//		Thread.sleep(2000);
//
//		// clicking on the confirmed
//		driver.findElement(By.cssSelector("a.btn-loader.status_links.cnfrd_btn.tooltipped")).click();
//		Thread.sleep(2000);
//		// clicking on the first patient id
//		WebElement pat = driver.findElement(By.xpath("(//tr[@class='consultRow odd'])[1]/td[2]/a"));
//		pat.click();
//		Thread.sleep(2000);
//		// clicking on the add complaints
//		String parentwind = driver.getWindowHandle();
//		driver.findElement(By.cssSelector("div.row.appointment-buttons>div>div>a:nth-of-type(3)>img")).click();
//		Thread.sleep(2000);
//		Set<String> childwind = driver.getWindowHandles();
//		for (String handle : childwind) {
//			if (!handle.equals(parentwind)) {
//				driver.switchTo().window(handle);
//				Thread.sleep(1000);
//			}
//		}
//		// vitals
//		// bp
//		driver.findElement(By.id("bp-s")).sendKeys("88");
//		driver.findElement(By.id("bp-d")).sendKeys("120");
//		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/form/div[4]/div[2]/div/input[2]")).sendKeys("100");
//		// driver.findElement(By.id("patient_prescription_header_prescription_questnr_value_details_attributes_5_result_value")).sendKeys("180");
//		// driver.findElement(By.id("patient_prescription_header_prescription_questnr_value_details_attributes_6_result_value")).sendKeys("80");
//		// driver.findElement(By.id("patient_prescription_header_prescription_questnr_value_details_attributes_7_result_value")).sendKeys("34");
//		// driver.findElement(By.id("patient_prescription_header_prescription_questnr_value_details_attributes_8_result_value")).sendKeys("32");
//		// driver.findElement(By.id("")).sendKeys("");
//		Thread.sleep(1000);
//		// save as draft
//		driver.findElement(By.xpath("(//input[@name='create'])[1]")).click();
//		Thread.sleep(3000);
//		driver.switchTo().window(parentwind);
//		Thread.sleep(2000);
//		// closing
//		driver.findElement(By.cssSelector("div#modalApmntShow>div>div>span:nth-of-type(1)")).click();
//		Thread.sleep(1000);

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
		Robot robot12 = new Robot();
		for (int i = 0; i < 2; i++) {
			robot12.keyPress(KeyEvent.VK_CONTROL);
			robot12.keyPress(KeyEvent.VK_ADD);
			robot12.keyRelease(KeyEvent.VK_ADD);
			robot12.keyRelease(KeyEvent.VK_CONTROL);
		}
		// clicking on the week
		driver.findElement(By.xpath("//a[text()='Week']")).click();
		Thread.sleep(2000);
		// clicking on the patient name
		// driver.findElement(By.xpath("//a[text()='Demo Videoconsultation']")).click();
		// Thread.sleep(2000);
		// clicking on the consult
		driver.findElement(By.xpath("(//a[text()='Consult'])[1]")).click();
		Thread.sleep(2000);
		// clicking on the send link
		driver.findElement(By.xpath("(//a[@data-tooltip='SendLink'])[2]/img")).click();
		Thread.sleep(2000);
		// email
		driver.findElement(By.id("email")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.id("mobile")).clear();
		Thread.sleep(1000);
		driver.findElement(By.id("email")).sendKeys("sunil.kommayella@nanohealth.in");
		Thread.sleep(1000);
		// submit
		driver.findElement(By.cssSelector("input.btn.right.green.on_linkSubmit2")).click();
		Thread.sleep(10000);
	}

	@Test(priority = 1)
	public void consulttypeaccby() throws Exception {
		Thread.sleep(2000);
		driver.switchTo().alert().accept();
		Thread.sleep(1000);
		WebElement video = driver.findElement(By.xpath("//label[text()='Video']"));
		video.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}

	@Test(priority = 2)
	public void Accompainedby() throws Exception {
		driver.findElement(By.xpath("(//div[@class='section_body'])[1]/textarea")).sendKeys("Test");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//div[@class='section_body'])[1]/textarea")).sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//div[@class='section_body'])[1]/textarea")).sendKeys("Test1");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}
//		// accompained by
//		driver.findElement(By
//				.xpath("/html/body/main/div/div[2]/div/div/div[2]/div/div/div/form/div[1]/div[2]/div/div[2]/textarea"))
//				.sendKeys("demo test");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		driver.findElement(By
//				.xpath("/html/body/main/div/div[2]/div/div/div[2]/div/div/div/form/div[1]/div[2]/div/div[2]/textarea"))
//				.sendKeys(Keys.ENTER);
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		driver.findElement(By
//				.xpath("/html/body/main/div/div[2]/div/div/div[2]/div/div/div/form/div[1]/div[2]/div/div[2]/textarea"))
//				.sendKeys("demo test1");

	@Test(priority = 3)
	public void patienthistory() throws Exception {
		driver.findElement(By.id("healthHistoryTxt")).sendKeys("demo");
		Thread.sleep(1000);
		driver.findElement(By.id("healthHistoryTxt")).sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		driver.findElement(By.id("healthHistoryTxt")).sendKeys("demo1");
		Thread.sleep(1000);
		driver.findElement(By.id("healthHistoryTxt")).sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		driver.findElement(By.id("healthHistoryTxt")).sendKeys("demo2");
		Thread.sleep(1000);
		driver.findElement(By.id("healthHistoryTxt")).sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		driver.findElement(By.id("healthHistoryTxt")).sendKeys("demo3");
		Thread.sleep(1000);
		Robot robot1 = new Robot();
		for (int i = 0; i < 3; i++) {
			robot1.keyPress(KeyEvent.VK_UP);
			Thread.sleep(1000);
		}
	}

	@Test(enabled = false)
	public void comorbidity() throws Exception {
		Thread.sleep(1000);
		// clicking on the prescription view
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[1]/img[2]")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("doctor_visit_comorbidity")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("doctor_visit_comorbidity")).sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		driver.findElement(By.name("doctor_visit[comorbidity][][dur]")).sendKeys("2");
		Thread.sleep(1000);
		// clicking on notes icon
		driver.findElement(By.xpath("(//i[text()='arrow_drop_down_circle'])[1]")).click();
		Thread.sleep(1000);
		// adding notes
		driver.findElement(By.name("doctor_visit[comorbidity][][note]")).sendKeys("demo 1");
		Thread.sleep(1000);
		// closing the notes icon
		driver.findElement(By.xpath("(//i[text()='arrow_drop_down_circle'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@id='doctor_visit_comorbidity']")).sendKeys("bp");
		Thread.sleep(3000);
		// clicking on the prescription view
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[1]/img[2]")).click();
		Thread.sleep(3000);
		Robot robot2 = new Robot();
		for (int i = 0; i <= 2; i++) {
			robot2.keyPress(KeyEvent.VK_RIGHT);
			Thread.sleep(2000);
		}
		for (int i = 0; i <= 2; i++) {
			robot2.keyPress(KeyEvent.VK_LEFT);
			Thread.sleep(2000);
		}
		robot2.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(3000);
		wait.until(ExpectedConditions
				.visibilityOf(driver.findElement(By.xpath("(//input[@name='doctor_visit[comorbidity][][dur]'])[2]"))))
				.sendKeys("12");
		Thread.sleep(3000);
		// clicking on the month
		driver.findElement(By.xpath(
				"/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[3]/div[2]/div/div[1]/div[2]/div[4]/span/span[1]/span/span[1]"))
				.click();
		Thread.sleep(1000);
		// selecting the week
		driver.findElement(By.xpath("//li[text()='Weeks']")).click();
		Thread.sleep(1000);
		// clicking on notes icon
		driver.findElement(By.xpath("(//i[text()='arrow_drop_down_circle'])[2]")).click();
		Thread.sleep(1000);
		// adding the notes
		driver.findElement(By.xpath("(//input[@name='doctor_visit[comorbidity][][note]'])[2]")).sendKeys("Demo 2");
		Thread.sleep(1000);
		// closing the notes
		driver.findElement(By.xpath("(//i[text()='arrow_drop_down_circle'])[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@id='doctor_visit_comorbidity'])")).click();
		Thread.sleep(1000);
		/*
		 * for(int i=0; i<=2; i++) {
		 * driver.findElement(By.xpath("//input[@id='doctor_visit_comorbidity']")).
		 * sendKeys(Keys.LEFT); Thread.sleep(1000); }
		 * driver.findElement(By.xpath("//input[@id='doctor_visit_comorbidity']")).
		 * sendKeys(Keys.ENTER); Thread.sleep(2000);
		 */
		Robot robot3 = new Robot();
		for (int i = 0; i <= 2; i++) {
			robot3.keyPress(KeyEvent.VK_RIGHT);
			Thread.sleep(1000);
		}
		robot3.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@name='doctor_visit[comorbidity][][dur]'])[3]")).sendKeys("2");
		Thread.sleep(1000);
		// close
		driver.findElement(By.xpath(
				"/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[3]/div[2]/div/div[1]/div[3]/div[6]/div/i"))
				.click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//input[@id='doctor_visit_comorbidity'])")).click();
		Thread.sleep(1000);
		Robot robot4 = new Robot();
		robot4.keyPress(KeyEvent.VK_ESCAPE);
		Thread.sleep(2000);
	}

	@Test(priority = 4)
	public void Symptoms() throws Exception {
		Thread.sleep(1000);
		driver.findElement(By.id("doctor_visit_symptoms")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("doctor_visit_symptoms")).sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// enterng the duration
		driver.findElement(By.name("doctor_visit[symptoms][][dur]")).sendKeys("1");
		Thread.sleep(1000);
		// clicking on the dropdown
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// selecting the week
		driver.findElement(By.xpath("//li[text()='Week']")).click();
		Thread.sleep(1000);
		Robot robot1 = new Robot();
		for (int i = 0; i <= 2; i++) {
			robot1.keyPress(KeyEvent.VK_RIGHT);
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		}
		for (int i = 0; i <= 2; i++) {
			robot1.keyPress(KeyEvent.VK_LEFT);
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		}
		robot1.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(1000);
		// driver.findElement(By.id("doctor_visit_symptoms")).sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// duration
		driver.findElement(By.xpath("(//input[@name='doctor_visit[symptoms][][dur]'])[2]")).sendKeys("20");
		Thread.sleep(1000);
		driver.findElement(By.id("doctor_visit_symptoms")).sendKeys("gg");
		Thread.sleep(1000);
		driver.findElement(By.id("doctor_visit_symptoms")).sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		// duration
		driver.findElement(By.xpath("(//input[@name='doctor_visit[symptoms][][dur]'])[3]")).sendKeys("20");
		Thread.sleep(2000);
		// removing
		driver.findElement(By.xpath("(//*[@id=\"input_close\"]/i)[3]")).click();
		Thread.sleep(1000);
		// removing
		driver.findElement(By.xpath("(//*[@id=\"input_close\"]/i)[2]")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("doctor_visit_symptoms")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("doctor_visit_symptoms")).sendKeys(Keys.ESCAPE);
		Thread.sleep(2000);

	}

	@Test(priority = 5)
	public void Diagnosis() throws Exception {
		Thread.sleep(1000);
		// clicking on the prescription view
		driver.findElement(By.cssSelector("img#prescriptionView")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("doctor_visit_diagnosis")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("doctor_visit_diagnosis")).sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		// duration
		driver.findElement(By.name("doctor_visit[diagnosis][][dur]")).sendKeys("1");
		Thread.sleep(1000);
		// clicking on the notes icon
		driver.findElement(By.xpath("//div[@class='input_note_diag']/img")).click();
		Thread.sleep(1000);
		// adding notes
		driver.findElement(By.name("doctor_visit[diagnosis][][note]")).sendKeys("Diagnosis demo1");
		Thread.sleep(1000);
		// clicking on the notes icon again to close
		driver.findElement(By.xpath("//div[@class='input_note_diag']/img")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("doctor_visit_diagnosis")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("doctor_visit_diagnosis")).sendKeys(Keys.RIGHT);
		Thread.sleep(1000);
		driver.findElement(By.id("doctor_visit_diagnosis")).sendKeys(Keys.RIGHT);
		Thread.sleep(1000);
		driver.findElement(By.id("doctor_visit_diagnosis")).sendKeys(Keys.RIGHT);
		Thread.sleep(1000);
		driver.findElement(By.id("doctor_visit_diagnosis")).sendKeys(Keys.LEFT);
		Thread.sleep(1000);
		driver.findElement(By.id("doctor_visit_diagnosis")).sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		// clicking on the calendar
		driver.findElement(By.xpath("(//input[@name=\"doctor_visit[diagnosis][][dur_date]\"])[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='1']")).click();
		Thread.sleep(1000);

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
		driver.findElement(By.xpath("(//div[@class='input_note_diag']/img)[2]")).click();
		Thread.sleep(1000);
		// entering the notes
		driver.findElement(By.xpath("(//input[@name='doctor_visit[diagnosis][][note]'])[2]"))
				.sendKeys("Diagnosis demo2");
		Thread.sleep(1000);
		// clicking on the notes again to close
		driver.findElement(By.xpath("(//div[@class='input_note_diag']/img)[2]")).click();
		Thread.sleep(1000);

		// removing
		driver.findElement(By.xpath("(//div[@class='input_close_diag'])[2]/i[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("doctor_visit_diagnosis")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("doctor_visit_diagnosis")).sendKeys(Keys.ESCAPE);
		Thread.sleep(2000);
		driver.findElement(By.id("doctor_visit_diagnosis")).sendKeys(Keys.PAGE_DOWN);
		Thread.sleep(1000);

		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[5]/div[2]/div/div[1]/div[2]/div[6]/div/i")).click();
		// Thread.sleep(2000);
		// driver.findElement(By.id("doctor_visit_diagnosis")).click();
		// Thread.sleep(3000);
		// driver.findElement(By.id("doctor_visit_diagnosis")).click();
		// Thread.sleep(2000);
		// Robot robot = new Robot();
		// robot.keyPress(KeyEvent.VK_ESCAPE);
		// Thread.sleep(1000);
	}

	@Test(priority = 6)
	public void Vitals() throws Exception {
		// bp
		driver.findElement(By.cssSelector("input#bp-s")).sendKeys("80");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#bp-d")).sendKeys("120");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

//		// pulse
//		driver.findElement(
//				By.xpath("/html/body/main/div/div[2]/div/div/div[2]/div/div/div/form/div[12]/div[1]/div/input[2]"))
//				.sendKeys("100");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		// height
//		driver.findElement(
//				By.xpath("/html/body/main/div/div[2]/div/div/div[2]/div/div/div/form/div[12]/div[2]/div/input[2]"))
//				.sendKeys("170");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		// weight
//		driver.findElement(
//				By.xpath("/html/body/main/div/div[2]/div/div/div[2]/div/div/div/form/div[12]/div[3]/div/input[2]"))
//				.sendKeys("70");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		// waist
//		driver.findElement(
//				By.xpath("/html/body/main/div/div[2]/div/div/div[2]/div/div/div/form/div[12]/div[4]/div/input[2]"))
//				.sendKeys("34");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		// hip
//		driver.findElement(
//				By.xpath("/html/body/main/div/div[2]/div/div/div[2]/div/div/div/form/div[12]/div[5]/div/input[2]"))
//				.sendKeys("32");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		// temp
//		driver.findElement(
//				By.xpath("/html/body/main/div/div[2]/div/div/div[2]/div/div/div/form/div[12]/div[6]/div/input[2]"))
//				.sendKeys("102");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		// bmi
//		driver.findElement(
//				By.xpath("/html/body/main/div/div[2]/div/div/div[2]/div/div/div/form/div[11]/div[1]/div/input[2]"))
//				.click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		// spo2%
//		driver.findElement(
//				By.xpath("/html/body/main/div/div[2]/div/div/div[2]/div/div/div/form/div[11]/div[2]/div/input[2]"))
//				.sendKeys("50");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		// whr
//		driver.findElement(
//				By.xpath("/html/body/main/div/div[2]/div/div/div[2]/div/div/div/form/div[11]/div[3]/div/input[2]"))
//				.click();
	}

	@Test(priority = 7)
	public void Medications() throws Exception {
		Thread.sleep(1000);
		Robot robot = new Robot();
		for (int i = 0; i < 2; i++) {
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_SUBTRACT);
			robot.keyRelease(KeyEvent.VK_SUBTRACT);
			robot.keyRelease(KeyEvent.VK_CONTROL);
		}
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
				"/html/body/main/div/div[2]/div/div/div[2]/div/div/div/form/div[19]/div/div[2]/div/div[1]/div[2]/div/div[2]/div/input[1]"))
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

	@Test(priority = 8)
	public void Nextvisitdate() throws Exception {
		Thread.sleep(1000);
		driver.findElement(By.id("doctor_visit_nxt_vst_dur")).sendKeys("20");
		Thread.sleep(1000);
		WebElement person = driver.findElement(By.xpath("(//label[text()='In-person'])[2]"));
		person.click();
	}

	@Test(priority = 9)
	public void Recommendedprograms() throws Exception {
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

	}

	@Test(priority = 10)
	public void Comments() throws Exception {
		driver.findElement(By.id("prescriptionComments")).sendKeys("test comments one");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.id("prescriptionComments")).sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.id("prescriptionComments")).sendKeys("test comments two");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

	}

	@Test(priority = 11)
	public void Saving() throws Exception {
		// save
		driver.findElement(By.id("saveBtn")).click();
		Thread.sleep(3000);
		// share prescription
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[2]/div[2]/a[3]")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("emails")).clear();
		driver.findElement(By.id("phone")).clear();
		driver.findElement(By.id("emails")).sendKeys("sunil.kommayella@nanohealth.in");
		Thread.sleep(1000);
		// submit
		driver.findElement(By.xpath("/html/body/main/div/b/b/div[1]/div/div[2]/form/div[2]/input")).click();
		Thread.sleep(13000);
		// print with header & footer
		String parentwind = driver.getWindowHandle();
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[2]/div[2]/a[2]/img")).click();
		Set<String> childwind = driver.getWindowHandles();
		for (String handle : childwind) {
			if (!handle.equals(parentwind)) {
				driver.switchTo().window(parentwind);
				Thread.sleep(2000);
			}
		}
		// print without header & footer
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[2]/div[2]/a[1]/img")).click();
		Thread.sleep(2000);
		Robot robot1 = new Robot();
		robot1.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);
		// clicking on the edit
		driver.findElement(By.cssSelector("a.tooltipped.add-rescription-button.btn.green.editButton")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("doctor_visit_nxt_vst_dur")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.id("doctor_visit_nxt_vst_dur")).sendKeys("25");
		Thread.sleep(1000);
		// save
		driver.findElement(By.id("saveBtn")).click();
		Thread.sleep(3000);
//		Robot robot3 = new Robot();
//		robot3.keyPress(KeyEvent.VK_ENTER);
//		Thread.sleep(2000);
		driver.switchTo().alert().accept();
		Thread.sleep(3000);
		// clicking on the close
		driver.findElement(By.xpath("//a[text()='Close']")).click();
		Thread.sleep(1000);
		// clicking on the history
		driver.findElement(By.id("patientHistoryBtn")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[text()='Prescription']")).click();
		Thread.sleep(2000);
		// print with header & footer
		String parentwind1 = driver.getWindowHandle();
		driver.findElement(By.xpath("(//a[@data-tooltip='Print With Header & Footer'])[1]/img")).click();
		Set<String> childwind1 = driver.getWindowHandles();
		for (String handle : childwind1) {
			if (!handle.equals(parentwind1)) {
				driver.switchTo().window(parentwind1);
				Thread.sleep(2000);
			}
		}
		// print without header & footer
		driver.findElement(By.xpath("(//a[@data-tooltip='Print Without Header & Footer'])[1]/img")).click();
		Thread.sleep(2000);
		// share prescription
		driver.findElement(By.xpath("(//a[@data-tooltip='Share Prescription']/img)[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("emails")).clear();
		driver.findElement(By.id("phone")).clear();
		driver.findElement(By.id("emails")).sendKeys("sunil.kommayella@nanohealth.in");
		Thread.sleep(2000);
		// submit
		driver.findElement(By.xpath("/html/body/main/div[1]/div[2]/div[25]/div/div[2]/form/div[2]/input")).click();
		Thread.sleep(12000);
	}

	@Test(enabled = false)
	public void NVD() throws Exception {
		WebElement person = driver.findElement(By.xpath("//label[text()='In-person']"));
		person.click();
		Thread.sleep(3000);
		driver.findElement(By.id("doctor_visit_nxt_vst_dur")).sendKeys("20");
		Thread.sleep(1000);
		// label[text()='In-person']

		// saving
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[3]/div/div/div/div/form/div[26]/b/b/div[3]/input")).click();
		// Thread.sleep(5000);
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		// notes-adding
		// driver.findElement(By.xpath("(//a/i[text()='add'])[2]")).click();
		// driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[2]/div/div/div/form/div[25]/div/div[2]/div/div[2]/div/div[1]/input[2]")).sendKeys("notes1");
		// driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// driver.findElement(By.xpath("(//a/i[text()='add'])[2]")).click();
		// driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[2]/div/div/div/form/div[25]/div/div[2]/div/div[3]/div/div[1]/input[2]")).sendKeys("notes2");
		// driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// driver.findElement(By.xpath("(//a/i[text()='add'])[2]")).click();
		// driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[2]/div/div/div/form/div[25]/div/div[2]/div/div[4]/div/div[1]/input[2]")).sendKeys("notes3");
		// Thread.sleep(1000);
		// remove
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[2]/div/div/div/form/div[25]/div/div[2]/div/div[4]/div/div[2]/a/i")).click();
		// Thread.sleep(1000);
		// comments
		driver.findElement(By.id("prescriptionComments")).sendKeys("presc.comments");
		Thread.sleep(1000);
		// save
		driver.findElement(By.id("saveBtn")).click();
		Thread.sleep(3000);
		// share prescription
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[2]/div[2]/a[3]")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("emails")).clear();
		driver.findElement(By.id("phone")).clear();
		driver.findElement(By.id("phone")).sendKeys("8790098500");
		Thread.sleep(1000);
		// submit
		driver.findElement(By.xpath("/html/body/main/div/b/b/div[1]/div/div[2]/form/div[2]/input")).click();
		Thread.sleep(5000);
		// print with header & footer
		String parentwind = driver.getWindowHandle();
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[2]/div[2]/a[2]/img")).click();
		Set<String> childwind = driver.getWindowHandles();
		for (String handle : childwind) {
			if (!handle.equals(parentwind)) {
				driver.switchTo().window(parentwind);
				Thread.sleep(2000);
			}
		}
		// print without header & footer
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[2]/div[2]/a[1]/img")).click();
		Thread.sleep(2000);
		Robot robot1 = new Robot();
		robot1.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);
		// close
		driver.findElement(By.xpath("//a[text()='Close']")).click();
		Thread.sleep(5000);
		Robot robot2 = new Robot();
		robot1.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(5000);
		// clicking on the history
		driver.findElement(By.id("patientHistoryBtn")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[text()='Prescription']")).click();
		Thread.sleep(2000);
		// print with header & footer
		String parentwind1 = driver.getWindowHandle();
		driver.findElement(By.xpath("/html/body/main/div[1]/div[2]/div[30]/div[2]/div[2]/div/ul/li/div[3]/a[1]/img"))
				.click();
		Set<String> childwind1 = driver.getWindowHandles();
		for (String handle : childwind1) {
			if (!handle.equals(parentwind1)) {
				driver.switchTo().window(parentwind1);
				Thread.sleep(2000);
			}
		}
		// print without header & footer
		driver.findElement(By.xpath("/html/body/main/div[1]/div[2]/div[30]/div[2]/div[2]/div/ul/li/div[3]/a[2]/img"))
				.click();
		Thread.sleep(2000);
		// share prescription
		driver.findElement(By.xpath("/html/body/main/div[1]/div[2]/div[30]/div[2]/div[2]/div/ul/li/div[3]/a[3]/img"))
				.click();
		Thread.sleep(2000);
		driver.findElement(By.id("emails")).clear();
		driver.findElement(By.id("phone")).clear();
		driver.findElement(By.id("phone")).sendKeys("8790098500");
		Thread.sleep(1000);
		// submit
		driver.findElement(By.xpath("/html/body/main/div[1]/div[2]/div[25]/div/div[2]/form/div[2]/input")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("/html/body/main/div[1]/div[2]/div[30]/div[2]/div[2]/div/ul/li/div[3]/a[4]/img"))
				.click();
		Thread.sleep(3000);
		driver.close();
	}

	@BeforeClass
	public void login() throws Exception {
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "\\driver\\chromedriver120.exe");
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--remote-allow-origins=*");
		driver = new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://customer.nanohealthplan.com/users/sign_in");
		driver.manage().window().maximize();
		driver.findElement(By.id("user_login")).sendKeys("sunilcm@gmail.com");
		driver.findElement(By.id("user_password")).sendKeys("Demo@1234");
		// driver.findElement(By.xpath("/html/body/main/div[2]/div/div/div[2]/form/div[2]/i[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.name("commit")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[1]/div/div/div/div[2]")).click();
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
