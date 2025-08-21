package Masterdata;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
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
//change doctor,dietitian,healthcoach,staff members,specialization masters details.
import org.testng.annotations.Test;

public class AMasterdata {
	WebDriver driver;

	@Test(priority = 0)
	public void Hospitalmasters() throws Exception {

		Thread.sleep(1000);
		// hover the mouse on Reports
		Actions action = new Actions(driver);
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("admin-reports"))).build().perform();
		action.moveToElement(driver.findElement(By.xpath("//a[text()='Master Data']"))).click().build().perform();
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[1]/a")).click();
		Thread.sleep(1000);
		// clicking on the add new program icon
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(1000);
//		// entering the hospital name
//		driver.findElement(By.cssSelector("input#hospital_master_hsptl_nm")).sendKeys("Automation Hospital1");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		// entering the category
//		driver.findElement(By.cssSelector("input#hospital_master_category")).sendKeys("All categories");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		// entering the phone number
//		driver.findElement(By.cssSelector("input#hospital_master_nmbr")).sendKeys("7656218121");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		// entering the registration number
//		driver.findElement(By.cssSelector("input#hospital_master_rgstrton_no")).sendKeys("1234567890");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		// selecting the register year
//		driver.findElement(By.cssSelector("input#hospital_master_rgstrton_yr")).sendKeys("2013");
//		Thread.sleep(1000);
//		driver.findElement(By.cssSelector("input#hospital_master_effctv_start_dt")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("//div[@class='select-wrapper select-year']/input")).click();
//		Thread.sleep(2000);
//		// 2013
//		driver.findElement(By.xpath("/html/body/ul[1]/li[1]")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("//div[@class='select-wrapper select-month']/input")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		// april
//		driver.findElement(By.xpath("/html/body/ul[2]/li[4]")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("//button[text()='13']")).click();
//		Thread.sleep(1000);
////		// ok
////		driver.findElement(By.xpath("(//div[@class='confirmation-btns'])[1]/button[2]")).click();
////		Thread.sleep(1000);
////		Robot robot = new Robot();
////		for (int i = 0; i <= 1; i++) {
////			robot.keyPress(KeyEvent.VK_CONTROL);
////			robot.keyPress(KeyEvent.VK_SUBTRACT);
////			robot.keyRelease(KeyEvent.VK_CONTROL);
////			robot.keyRelease(KeyEvent.VK_SUBTRACT);
////		}
//		// entering the patient id format
//		driver.findElement(By.cssSelector("input#hospital_master_patient_id_format")).sendKeys("number");
//		Thread.sleep(1000);
//		// comments
//		driver.findElement(By.cssSelector("textarea#hospital_master_cmmts")).sendKeys("demo hospital comment");
//		Thread.sleep(1000);
//		driver.findElement(By.cssSelector("textarea#hospital_master_cmmts")).sendKeys(Keys.PAGE_DOWN);
//		Thread.sleep(1000);
//		// sending header img
//		driver.findElement(By.cssSelector("input#header_img_url"))
//				.sendKeys("C:\\Users\\Lenovo\\Desktop\\NODEHEADER.png");
//		Thread.sleep(1000);
//		// sending footer img
//		driver.findElement(By.cssSelector("input#footer_img_url"))
//				.sendKeys("C:\\Users\\Lenovo\\Desktop\\NODEFOOTER.png");
//		Thread.sleep(1000);
//		// isdayclinic
//		WebElement isdayc = driver.findElement(By.xpath("//label[text()='is_day_clinic']"));
//		isdayc.click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		// clicking the verified
//		WebElement verify = driver.findElement(By.xpath("//label[text()='Verified']"));
//		verify.click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		// entering the address 1
//		driver.findElement(By.cssSelector("input#address_details_address_line1")).sendKeys("Gachibowli");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		driver.findElement(By.cssSelector("input#address_details_address_line1")).sendKeys(Keys.PAGE_DOWN);
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		// entering the address 2
//		driver.findElement(By.cssSelector("input#address_details_address_line2")).sendKeys("Hyd");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		// entering the area
//		driver.findElement(By.cssSelector("input#address_details_area")).sendKeys("Gachibowli");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		// entering the location
//		driver.findElement(By.cssSelector("input#address_details_landmark")).sendKeys("Near Uchavas");
//		Thread.sleep(1000);
//		// selecting the city
//		Thread.sleep(1000);
//		driver.findElement(
//				By.xpath("/html/body/main/div/div[3]/div/div[2]/form/fieldset[2]/ol/div/div[5]/span/span[1]/span"))
//				.click();
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("//li[text()='Hyderabad South East']")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		// entering the pincode
//		driver.findElement(By.cssSelector("input#address_details_pin_code")).sendKeys("123456");
//		Thread.sleep(1000);
//		// clicking on the save button
//		driver.findElement(By.xpath("//input[@value='Save']")).click();
//		Thread.sleep(3000);
//		// clicking on the edit
//		driver.findElement(By.xpath("(//i[@class='fa fa-pencil'])[1]")).click();
//		Thread.sleep(2000);
//		driver.findElement(By.cssSelector("input#hospital_master_nmbr")).clear();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		driver.findElement(By.cssSelector("input#hospital_master_nmbr")).sendKeys("8656211102");
//		Thread.sleep(1000);
//		// clicking on the save button
//		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div/input[1]")).click();
//		Thread.sleep(3000);

		// hospital name
		driver.findElement(By.cssSelector("input#hospital_master_hsptl_nm")).sendKeys("Automation Hospital5");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#hospital_master_rgstrton_no")).sendKeys("123456789");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#hospital_master_rgstrton_yr")).sendKeys("2011");

		for (int i = 0; i <= 2; i++) {
			WebElement isdayclinic = driver.findElement(By.xpath("//label[text()='is_day_clinic']"));
			isdayclinic.click();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		}

		for (int i = 0; i <= 1; i++) {
			WebElement isactive = driver.findElement(By.xpath("//label[text()='is_active']"));
			isactive.click();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		}

		for (int i = 0; i <= 2; i++) {
			WebElement isverified = driver.findElement(By.xpath("//label[text()='Verified']"));
			isverified.click();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		}

		// addressline1
		driver.findElement(By.cssSelector("input#address_details_address_line1")).sendKeys("test");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// addressline2
		driver.findElement(By.cssSelector("input#address_details_address_line2")).sendKeys("test2");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// area
		driver.findElement(By.cssSelector("input#address_details_area")).sendKeys("testarea");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// landmark
		driver.findElement(By.cssSelector("input#address_details_landmark")).sendKeys("testlandamrk");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// city
		driver.findElement(By.xpath("(//span[@class='selection'])[2]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("//li[text()='Hyderabad South East']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// pincode
		driver.findElement(By.cssSelector("input#address_details_pin_code")).sendKeys("665544");
		Thread.sleep(3000);
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);

		// category
		driver.findElement(By.cssSelector("input#hospital_master_category")).sendKeys("test category");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// phone.no. type
		driver.findElement(By.xpath("(//span[@class='selection'])[3]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("//li[text()='Mobile']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// phone number
		driver.findElement(By.cssSelector("input#hospital_master_nmbr")).sendKeys("8165478922");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// effective date
		driver.findElement(By.cssSelector("input#hospital_master_effctv_start_dt")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//td[@class='is-today']/button")).click();
		Thread.sleep(1000);
		// patient id format
		driver.findElement(By.cssSelector("input#hospital_master_patient_id_format")).sendKeys("number");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// comments
		driver.findElement(By.cssSelector("textarea#hospital_master_cmmts")).sendKeys("test hospital comments");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// sending header img
		driver.findElement(By.cssSelector("input#header_img_url"))
				.sendKeys("C:\\Users\\Lenovo\\Desktop\\NODEHEADER.png");
		Thread.sleep(1000);
		// header height
		driver.findElement(By.cssSelector("input#hospital_master_header_img_height")).sendKeys("80");
		Thread.sleep(1000);
		// sending footer img
		driver.findElement(By.cssSelector("input#footer_img_url"))
				.sendKeys("C:\\Users\\Lenovo\\Desktop\\NODEFOOTER.png");
		Thread.sleep(1000);
		// footer height
		driver.findElement(By.cssSelector("input#hospital_master_footer_img_height")).sendKeys("30");
		Thread.sleep(1000);
		// clicking on the save button
		driver.findElement(By.xpath("//input[@value='Save']")).click();
		Thread.sleep(3000);
		// clicking on the edit
		driver.findElement(By.xpath("(//i[@class='fa fa-pencil'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input#hospital_master_rgstrton_no")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#hospital_master_rgstrton_no")).sendKeys("1234567");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

		// clicking on the save button
		driver.findElement(By.xpath("//input[@value='Save']")).click();
		Thread.sleep(3000);

		// searching newly added hospital
		driver.findElement(By.cssSelector("input#q_hsptl_nm_eq")).sendKeys("Automation Hospital5");
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(1000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);
		driver.navigate().to("https://customer.nanohealthplan.com/master_data_dashboard");
		// driver.navigate().to("https://nhtestserver.ap-south-1.elasticbeanstalk.com/master_data_dashboard");
		Thread.sleep(1000);

	}

	@Test(enabled = false)
	public void Demandprograms() throws Exception {
		Thread.sleep(1000);
		// hover the mouse on Reports
		Actions action = new Actions(driver);
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("admin-reports"))).build().perform();
		action.moveToElement(driver.findElement(By.xpath("//a[text()='Master Data']"))).click().build().perform();
		Thread.sleep(1000);
//		Robot robot = new Robot();
//		for (int i = 0; i <= 1; i++) {
//			robot.keyPress(KeyEvent.VK_CONTROL);
//			robot.keyPress(KeyEvent.VK_SUBTRACT);
//			robot.keyRelease(KeyEvent.VK_CONTROL);
//			robot.keyRelease(KeyEvent.VK_SUBTRACT);
//		}
//		// hover the mouse on Reports
//		Actions action = new Actions(driver);
//		Thread.sleep(1000);
//		action.moveToElement(driver.findElement(By.id("admin-reports"))).build().perform();
//		action.moveToElement(driver.findElement(By.xpath("//a[text()='Master Data']"))).click().build().perform();
//		Thread.sleep(1000);
//		Actions action = new Actions(driver);
//		Thread.sleep(1000);
//		action.moveToElement(driver.findElement(By.id("admin-reports"))).build().perform();
//		action.moveToElement(driver.findElement(By.xpath("//a[text()='Master Data']"))).click().build().perform();
//		Thread.sleep(1000);
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[2]/a")).click();
		Thread.sleep(1000);
		// clicking on the add new program icon
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(1000);
		// entering the new program name
		driver.findElement(By.cssSelector("input#program_master_program_name")).sendKeys("Program950");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// selecting the category
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[2]/span/span[1]/span"))
				.click();
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[2]/span/span[1]/span"))
				.sendKeys(Keys.DOWN);
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[2]/span/span[1]/span"))
				.sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the program company
		driver.findElement(By.cssSelector("input#program_master_program_comp")).sendKeys("Demo Company950");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the program owner
		driver.findElement(By.cssSelector("input#program_master_program_owner")).sendKeys("Pro User");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the description
		driver.findElement(By.cssSelector("textarea#program_master_desc")).sendKeys("demo program description950.");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the end date ...
		driver.findElement(By.cssSelector("input#program_master_end_at")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// 19
		driver.findElement(By.xpath("//button[text()='30']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// selecting the location
		driver.findElement(
				By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[8]/span/span[1]/span/ul/li/input"))
				.click();
		driver.findElement(
				By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[8]/span/span[1]/span/ul/li/input"))
				.sendKeys(Keys.DOWN);
		driver.findElement(
				By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[8]/span/span[1]/span/ul/li/input"))
				.sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// selecting the form masters
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[9]/span/span[1]/span"))
				.click();
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[9]/span/span[1]/span"))
				.sendKeys(Keys.DOWN);
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[9]/span/span[1]/span"))
				.sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		// uploading img
		driver.findElement(By.cssSelector("input#logo_url")).sendKeys("C:\\Users\\Lenovo\\Downloads\\demourl.png");
		Thread.sleep(3000);
		// save
		driver.findElement(By.xpath("//input[@value='Save']")).click();
		Thread.sleep(5000);
		// clicking on the edit
		driver.findElement(By.xpath("(//i[@class='fa fa-pencil'])[1]")).click();
		Thread.sleep(2000);
		// entering the program owner
		driver.findElement(By.cssSelector("input#program_master_program_owner")).clear();
		driver.findElement(By.cssSelector("input#program_master_program_owner")).sendKeys("demo program owner");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@value='Save']")).click();
		Thread.sleep(2000);
		// clicking on the dropdown
		driver.findElement(By.xpath("//span[@class='selection']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='Program945']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// search
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(1000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);
		driver.navigate().to("https://customer.nanohealthplan.com/master_data_dashboard");
		// driver.navigate().to("https://nhtestserver.ap-south-1.elasticbeanstalk.com/master_data_dashboard");
		Thread.sleep(2000);
	}

	@Test(enabled = false)
	public void CDPParameters() throws Exception {
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[1]/div[3]/a")).click();
		Thread.sleep(1000);
		// clicking on the add new program icon
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/form/div/div/div[4]/a/i")).click();
		Thread.sleep(1000);
		/*
		 * //clicking on the parameter driver.findElement(By.xpath(
		 * "/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[1]/span/span[1]/span")
		 * ).click(); Thread.sleep(1000);
		 * driver.findElement(By.xpath("//li[text()='Aadhar card']")).click();
		 * Thread.sleep(1000); //entering the value driver.findElement(By.id(
		 * "care_delivery_program_parameter_detail_parameter_value")).
		 * sendKeys("demo value"); Thread.sleep(1000); //clicking on the service type
		 * driver.findElement(By.xpath(
		 * "/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[3]/span/span[1]/span")
		 * ).click(); Thread.sleep(1000);
		 * driver.findElement(By.xpath("//li[text()='Package']")).click();
		 * Thread.sleep(1000); //entering the string input
		 * driver.findElement(By.id("care_delivery_program_parameter_detail_str_val")).
		 * sendKeys("Demo Input"); Thread.sleep(1000); //entering the normal input
		 * driver.findElement(By.id("care_delivery_program_parameter_detail_int_val")).
		 * sendKeys("5"); Thread.sleep(1000); //selecting the date
		 * driver.findElement(By.id("care_delivery_program_parameter_detail_date_val")).
		 * sendKeys("20-01-2023"); Thread.sleep(1000);
		 */ // save
		driver.findElement(By.xpath("//input[@value='Save']")).click();
		Thread.sleep(3000);
		driver.navigate().to("https://customer.nanohealthplan.com/master_data_dashboard");
		Thread.sleep(1000);
	}

	@Test(priority = 1)

	public void Doctors() throws Exception {
		Thread.sleep(1000);
		// hover the mouse on Reports
		Actions action = new Actions(driver);
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("admin-reports"))).build().perform();
		action.moveToElement(driver.findElement(By.xpath("//a[text()='Master Data']"))).click().build().perform();
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[4]/a")).click();
		Thread.sleep(1000);
		// clicking on the add new +
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#doctor_master_frst_nm")).sendKeys("Automation");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#doctor_master_lst_nm")).sendKeys("doctor3");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// gender
		WebElement male = driver.findElement(By.xpath("//label[text()='M']"));
		male.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// age
		driver.findElement(By.cssSelector("input#age")).sendKeys("50");
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//span[@class='selection'])[5]")).click();
		driver.findElement(By.xpath("//li[text()='+91']")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#nmbr")).sendKeys("7127115139");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.id("email")).sendKeys("Automationdoctor3@gmail.com");
		Thread.sleep(1000);
		// uploading profile picture
		driver.findElement(By.cssSelector("input#doctor_master_profile_img"))
				.sendKeys("C:\\Users\\Lenovo\\OneDrive\\images\\doctor.png");
		Thread.sleep(1000);
		// uploading signature picture
		driver.findElement(By.cssSelector("input#doctor_master_signature"))
				.sendKeys("C:\\Users\\Lenovo\\OneDrive\\images\\doctorsignature.png");
		Thread.sleep(1000);
		WebElement radio1 = driver.findElement(By.xpath("//label[text()='SMS and Email']"));
		radio1.click();
		Thread.sleep(1000);
//		Robot robot3 = new Robot();
//		for (int i = 0; i < 3; i++) {
//			robot3.keyPress(KeyEvent.VK_CONTROL);
//			robot3.keyPress(KeyEvent.VK_SUBTRACT);
//			robot3.keyRelease(KeyEvent.VK_SUBTRACT);
//			robot3.keyRelease(KeyEvent.VK_CONTROL);
//		}
//		Thread.sleep(2000);

		Robot robot1 = new Robot();
		robot1.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//span[@class='selection'])[9]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='NH_IP+OP']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.cssSelector("input#doctor_master_qualification")).sendKeys("Mbbs");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.cssSelector("input#doctor_master_rgstrton_no")).sendKeys("123456789");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.cssSelector("input#doctor_master_rgstrton_yr")).sendKeys("1999");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//span[@class='selection'])[10]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='Internal Medicine']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.cssSelector("input#doctor_master_hospital_doctors_effctv_dt")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.cssSelector("td.is-today")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		driver.findElement(By.cssSelector("input#doctor_master_hospital_doctors_time_sensivity")).sendKeys("5");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.cssSelector("input#doctor_master_hospital_doctors_days_in_advnce")).sendKeys("3");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.cssSelector("input#doctor_master_hospital_doctors_days_in_advnce"))
				.sendKeys(Keys.PAGE_DOWN);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		driver.findElement(By.xpath("(//span[@class='selection'])[6]")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		driver.findElement(By.xpath("//li[text()='Diabetology']")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		// effective-date
//		driver.findElement(By.cssSelector("input#doctor_master_hospital_doctors_effctv_dt")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
//		driver.findElement(By.xpath("//td[@class='is-today']/button")).click();
//		Thread.sleep(1000);
		Thread.sleep(1000);
		// full access
		for (int i = 0; i <= 2; i++) {
			driver.findElement(By.xpath("//label[text()='Full Access']")).click();
		}
		Thread.sleep(1000);
		// save
		driver.findElement(By.cssSelector("input#saveBtn")).click();
		Thread.sleep(3000);
		// clicking on the edit
		driver.findElement(By.xpath("(//i[@class='fa fa-pencil'])[1]")).click();
		// driver.findElement(By.xpath("(//i[@class='fa fa-pencil'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input#nmbr")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#nmbr")).sendKeys("8718718730");
		Thread.sleep(1000);
		// save
		driver.findElement(By.cssSelector("input#saveBtn")).click();
		Thread.sleep(5000);

		// clicking on the copy to clipboard
		driver.findElement(By.cssSelector("img#copy_link_icon")).click();
		Thread.sleep(2000);

		// clicking on the add/edit consultations
		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait1.until(ExpectedConditions
				.visibilityOf(driver.findElement(By.xpath("(//a[@data-tooltip='Add/Edit Consultations'])[1]/i"))))
				.click();
		// driver.findElement(By.xpath("(//a[@data-tooltip='Add/Edit
		// Consultations'])[1]/i")).click();
		Thread.sleep(2000);
		// clicking on the add icon
		driver.findElement(By.cssSelector("a.btn-floating.green.right.add_fields")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("div.nested-fields>div>div:nth-of-type(1)>div>span:nth-of-type(1)")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("//li[text()='Clinic']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//div[@id='doctor_consultation_lines'])[1]/div/div/div[2]/div/input"))
				.sendKeys("200");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//div[@id='doctor_consultation_lines'])[1]/div/div/div[3]/div/input"))
				.sendKeys("30");
		Thread.sleep(1000);

		// clicking on the add icon again
		driver.findElement(By.cssSelector("a.btn-floating.green.right.add_fields")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//div[@class='nested-fields'])[2]/div/div/div/span[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("//li[text()='Video']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//div[@id='doctor_consultation_lines'])[1]/div[2]/div/div[2]/div/input"))
				.sendKeys("200");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//div[@id='doctor_consultation_lines'])[1]/div[2]/div/div[3]/div/input"))
				.sendKeys("30");
		Thread.sleep(1000);

		// removing last added
		driver.findElement(By.xpath("(//a[@class='right remove_fields dynamic'])[2]/i")).click();
		Thread.sleep(1000);

		// saving
		driver.findElement(By.xpath("//input[@value='Save']")).click();
		Thread.sleep(2000);

		// share-credentials
		driver.findElement(By.cssSelector("a.share_crdls.tooltipped>img:nth-of-type(1)")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='Confirm!']")).click();
		Thread.sleep(3000);

		// searching with the doctor s last name
		driver.findElement(By.cssSelector("input#q_frst_nm_or_lst_nm_cont")).sendKeys("Automation");
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(1000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(1000);
		driver.navigate().to("https://customer.nanohealthplan.com/master_data_dashboard");
		// driver.navigate().to("https://nhtestserver.ap-south-1.elasticbeanstalk.com/master_data_dashboard");
		Thread.sleep(1000);
	}

//	@Test(priority = 2)
//	public void doctor() {
//
//	}

	@Test(priority = 2)
	public void Dietitans() throws Exception {
		Thread.sleep(1000);
		// hover the mouse on Reports
		Actions action = new Actions(driver);
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("admin-reports"))).build().perform();
		action.moveToElement(driver.findElement(By.xpath("//a[text()='Master Data']"))).click().build().perform();
		Thread.sleep(1000);
//		Robot robot3 = new Robot();
//		for (int i = 0; i < 3; i++) {
//			robot3.keyPress(KeyEvent.VK_CONTROL);
//			robot3.keyPress(KeyEvent.VK_ADD);
//			robot3.keyRelease(KeyEvent.VK_ADD);
//			robot3.keyRelease(KeyEvent.VK_CONTROL);
//		}
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[5]/a")).click();
		Thread.sleep(1000);
		// click on the add new dietician
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/form/div/div[6]/a/i")).click();
		driver.findElement(By.cssSelector("input#dietician_master_frst_nm")).sendKeys("Automation");
		driver.findElement(By.cssSelector("input#dietician_master_lst_nm")).sendKeys("dietician3");
		driver.findElement(By.cssSelector("input#dietician_master_email")).sendKeys("Automationdiet3@gmail.com");
		driver.findElement(By.cssSelector("input#dietician_master_nmbr")).sendKeys("7788991132");
		Thread.sleep(1000);
		// sending the profile image
		driver.findElement(By.cssSelector("input#dietician_master_profile_img"))
				.sendKeys("C:\\Users\\Lenovo\\OneDrive\\images\\dietician.png");
		Thread.sleep(2000);
		// sending the signature
		driver.findElement(By.cssSelector("input#dietician_master_signature"))
				.sendKeys("C:\\Users\\Lenovo\\OneDrive\\images\\dieticiansignature.png");
		Thread.sleep(2000);
		Robot robot1 = new Robot();
		robot1.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		WebElement gmail = driver.findElement(By.xpath("//label[text()='SMS and Email']"));
		gmail.click();
		Thread.sleep(1000);
		// selecting the hospital/clinic
		driver.findElement(By.xpath(
				"/html/body/main/div/div[6]/div/div[2]/form/fieldset[2]/div/div[1]/div/span[1]/span[1]/span/ul/li/input"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='NH_IP+OP']")).click();
		// entering the registartion no
		driver.findElement(By.cssSelector("input#dietician_master_rgstrtn_no")).sendKeys("12345678");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the time severity
		driver.findElement(By.cssSelector("input#dietician_master_hospital_dieticians_time_sensivity")).sendKeys("12");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the days in advance
		driver.findElement(By.cssSelector("input#dietician_master_hospital_dieticians_days_in_advnce")).sendKeys("5");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the qualification
		driver.findElement(By.cssSelector("input#dietician_master_qualification")).sendKeys("Msc");
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#dietician_master_qualification")).sendKeys(Keys.PAGE_DOWN);
		Thread.sleep(1000);
		// effective date
		driver.findElement(By.cssSelector("input#dietician_master_hospital_dieticians_effctv_dt")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// today
		driver.findElement(By.cssSelector("td.is-today")).click();
		Thread.sleep(1000);
		// isactive
		for (int i = 0; i <= 1; i++) {
			WebElement isactive = driver.findElement(By.xpath("//label[text()='Is active']"));
			isactive.click();
		}
		Thread.sleep(1000);
		// clicking on the save button
		driver.findElement(By.cssSelector("input#saveBtn")).click();
		Thread.sleep(5000);

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("(//i[@class='fa fa-pencil'])[1]"))))
				.click();

		// clicking on the copy to clipboard
		driver.findElement(By.cssSelector("img#copy_link_icon")).click();
		Thread.sleep(5000);

		// clicking on the edit
		// driver.findElement(By.xpath("(//i[@class='fa fa-pencil'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#dietician_master_nmbr")).clear();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#dietician_master_nmbr")).sendKeys("8877323388");
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#saveBtn")).click();
		Thread.sleep(10000);

		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait1.until(ExpectedConditions
				.visibilityOf(driver.findElement(By.xpath("(//a[@data-tooltip='Add/edit consultations'])[1]/i"))))
				.click();
		// clicking on the add/edit consultations
		// driver.findElement(By.xpath("(//a[@data-tooltip='Add/edit
		// consultations'])[1]/i")).click();
		Thread.sleep(2000);
		// clicking on the add icon
		driver.findElement(By.cssSelector("a.btn-floating.green.right.add_fields")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("div.nested-fields>div>div:nth-of-type(1)>div>span:nth-of-type(1)")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("//li[text()='Clinic']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//div[@id='dietician_consultation_lines'])[1]/div/div/div[2]/div/input"))
				.sendKeys("200");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//div[@id='dietician_consultation_lines'])[1]/div/div/div[3]/div/input"))
				.sendKeys("30");
		Thread.sleep(1000);

		// clicking on the add icon again
		driver.findElement(By.cssSelector("a.btn-floating.green.right.add_fields")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//div[@class='nested-fields'])[2]/div/div/div/span[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("//li[text()='Video']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//div[@id='dietician_consultation_lines'])[1]/div[2]/div/div[2]/div/input"))
				.sendKeys("200");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//div[@id='dietician_consultation_lines'])[1]/div[2]/div/div[3]/div/input"))
				.sendKeys("30");
		Thread.sleep(1000);

		// removing last added
		driver.findElement(By.xpath("(//a[@class='right remove_fields dynamic'])[2]/i")).click();
		Thread.sleep(1000);

		// saving
		driver.findElement(By.xpath("//input[@value='Save']")).click();
		Thread.sleep(2000);

		// share-credentials
		driver.findElement(By.cssSelector("a.share_crdls.tooltipped>img:nth-of-type(1)")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='Confirm!']")).click();
		Thread.sleep(3000);

		// searching with the dietician last name
		driver.findElement(By.cssSelector("input#q_frst_nm_or_lst_nm_cont")).sendKeys("Automation");
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(1000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(1000);
		driver.navigate().to("https://customer.nanohealthplan.com/master_data_dashboard");
		// driver.navigate().to("https://nhtestserver.ap-south-1.elasticbeanstalk.com/master_data_dashboard");
		Thread.sleep(1000);

	}

	@Test(priority = 3)
	public void Pharmacies() throws Exception {
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[6]/a")).click();
		Thread.sleep(1000);
		// clicking on the add pharmacy
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(2000);
		// entering the pharmacy name
		driver.findElement(By.cssSelector("input#check_name")).sendKeys("Automationpharmacy1");
		Thread.sleep(1000);
		// selecting the hospital/clinic
		driver.findElement(By.xpath(
				"/html/body/main/div/div[2]/div[2]/div/div[2]/form/fieldset[1]/div[1]/div[2]/div/span/span[1]/span/ul/li/input"))
				.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='NH_IP+OP']")).click();
		// entering the pharmacy license code
		driver.findElement(By.cssSelector("input#check_code")).sendKeys("123456");
		Thread.sleep(1000);
		// sending pharmacy img
		driver.findElement(By.cssSelector("input#pharmacy_master_invoice_img_url"))
				.sendKeys("C:\\Users\\Lenovo\\OneDrive\\images\\pharmacylogo.jpg");
		Thread.sleep(1000);
		// sending the header img
		driver.findElement(By.cssSelector("input#pharmacy_master_header_img_url"))
				.sendKeys("C:\\Users\\Lenovo\\OneDrive\\images\\pharmacyheader.png");
		Thread.sleep(1000);
		// sending the footer img
		driver.findElement(By.cssSelector("input#pharmacy_master_footer_img_url"))
				.sendKeys("C:\\Users\\Lenovo\\OneDrive\\images\\pharmacyfooter.png");
		Thread.sleep(1000);
		// clicking on the checkbox = is retailer
		WebElement isretailer = driver.findElement(By.xpath("//label[text()='Is Retailer']"));
		isretailer.click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input#check_code")).sendKeys(Keys.PAGE_DOWN);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the address line1
		driver.findElement(By.cssSelector("input#address_details_address_line1")).sendKeys("Gachibowli");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the address line2
		driver.findElement(By.cssSelector("input#address_details_address_line2")).sendKeys("IIIT Park");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the area
		driver.findElement(By.cssSelector("input#address_details_area")).sendKeys("Near Gachibowli Stadium");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the landmark
		driver.findElement(By.cssSelector("input#address_details_landmark")).sendKeys("Gachibowli");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the city
		driver.findElement(By.xpath(
				"/html/body/main/div/div[2]/div[2]/div/div[2]/form/fieldset[2]/ol[1]/div/div[5]/span/span[1]/span"))
				.click();
		driver.findElement(By.xpath(
				"/html/body/main/div/div[2]/div[2]/div/div[2]/form/fieldset[2]/ol[1]/div/div[5]/span/span[1]/span"))
				.sendKeys(Keys.DOWN);
		driver.findElement(By.xpath(
				"/html/body/main/div/div[2]/div[2]/div/div[2]/form/fieldset[2]/ol[1]/div/div[5]/span/span[1]/span"))
				.sendKeys(Keys.DOWN);
		driver.findElement(By.xpath(
				"/html/body/main/div/div[2]/div[2]/div/div[2]/form/fieldset[2]/ol[1]/div/div[5]/span/span[1]/span"))
				.sendKeys(Keys.ENTER);
		// entering the pincode
		driver.findElement(By.cssSelector("input#address_details_pin_code")).sendKeys("500037");
		Thread.sleep(1000);
		Robot robot1 = new Robot();
		for (int i = 0; i < 2; i++) {
			robot1.keyPress(KeyEvent.VK_CONTROL);
			robot1.keyPress(KeyEvent.VK_SUBTRACT);
			robot1.keyRelease(KeyEvent.VK_SUBTRACT);
			robot1.keyRelease(KeyEvent.VK_CONTROL);
		}
		// entering the phone number type
		driver.findElement(By.cssSelector("input#contact_details_phn_nmbr_typ")).sendKeys("Phone");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// selecting the country
		driver.findElement(By.xpath(
				"/html/body/main/div/div[2]/div[2]/div/div[2]/form/fieldset[2]/ol[2]/div/div[2]/span/span[1]/span/span[1]"))
				.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='+91']")).click();
		// entering the phone number
		driver.findElement(By.cssSelector("input#contact_details_nmbr")).sendKeys("9252236113");
		// entering the mail id
		driver.findElement(By.cssSelector("input#contact_details_email")).sendKeys("Automationpharmacys@gmail.com");
		Thread.sleep(1000);
		// clicking on the submit button
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div[2]/div/div[2]/form/fieldset[2]/div/input[1]"))
				.click();
		Thread.sleep(3000);
		// edit
		driver.findElement(By.xpath("(//i[@class='fa fa-pencil'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#check_code")).clear();
		Thread.sleep(1000);
		// entering the pharmacy license code
		driver.findElement(By.cssSelector("input#check_code")).sendKeys("1345678");
		Thread.sleep(1000);
		// clicking on the save button
		driver.findElement(By.xpath("//input[@value='Save']")).click();
		Thread.sleep(3000);
		// searching with the pharmacy name
		driver.findElement(By.xpath("//span[@class='selection']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Automationpharmacy1']")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(1000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(1000);
		driver.navigate().to("https://customer.nanohealthplan.com/master_data_dashboard");
		// driver.navigate().to("https://nhtestserver.ap-south-1.elasticbeanstalk.com/master_data_dashboard");
		Thread.sleep(1000);
	}

	@Test(priority = 4)

	public void Labtestmasters() throws Exception {

//		Robot robot1 = new Robot();
//		for (int i = 0; i < 2; i++) {
//			robot1.keyPress(KeyEvent.VK_CONTROL);
//			robot1.keyPress(KeyEvent.VK_ADD);
//			robot1.keyRelease(KeyEvent.VK_ADD);
//			robot1.keyRelease(KeyEvent.VK_CONTROL);
//		}

		Thread.sleep(2000);
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[7]/a")).click();
		Thread.sleep(1000);
		// clicking on the add new lab master +
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(1000);
		// entering the lab name
		driver.findElement(By.id("check_test")).sendKeys("Automationtestlab");
		Thread.sleep(1000);
		// selecting the hospital/clinic
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[2]/div/span/span[1]/span"))
				.click();
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[2]/div/span/span[1]/span"))
				.sendKeys(Keys.DOWN);
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[2]/div/span/span[1]/span"))
				.sendKeys(Keys.ENTER);
		// entering the mobile number
		driver.findElement(By.id("diagnostic_lab_master_mobile")).sendKeys("9158545362");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// uploading header img
		driver.findElement(By.id("header_img_url")).sendKeys("C:\\Users\\Lenovo\\Desktop\\labheader.png");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the height
		driver.findElement(By.id("diagnostic_lab_master_header_img_height")).sendKeys("90");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// uploading footer img
		driver.findElement(By.id("footer_img_url")).sendKeys("C:\\Users\\Lenovo\\Desktop\\labfooter.png");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the height
		driver.findElement(By.id("diagnostic_lab_master_footer_img_height")).sendKeys("90");
		Thread.sleep(1000);
		// entering the address line 1
		driver.findElement(By.id("diagnostic_lab_master_address_details_attributes_0_address_line1"))
				.sendKeys("Gachibowli");
		// entering the address line 2
		driver.findElement(By.id("diagnostic_lab_master_address_details_attributes_0_address_line2"))
				.sendKeys("near test hospital");
		// entering the area
		driver.findElement(By.xpath("(//span[@class='selection'])[4]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='Hyderabad']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("diagnostic_lab_master_address_details_attributes_0_area")).sendKeys("Hyd");
		// entering the landmark
		driver.findElement(By.id("diagnostic_lab_master_address_details_attributes_0_landmark")).sendKeys("IIIT park");
		// entering the pincode
		driver.findElement(By.id("diagnostic_lab_master_address_details_attributes_0_pin_code")).sendKeys("500045");
		// entering the latitude
		driver.findElement(By.id("diagnostic_lab_master_address_details_attributes_0_lttd")).sendKeys("17.440082");
		Thread.sleep(1000);
		// entering the longitude
		driver.findElement(By.id("diagnostic_lab_master_address_details_attributes_0_lgtd")).sendKeys("78.348916");
		Thread.sleep(1000);
		driver.findElement(By.id("diagnostic_lab_master_address_details_attributes_0_lgtd")).sendKeys(Keys.PAGE_DOWN);
		Thread.sleep(1000);
		// clicking on the plus button
		driver.findElement(By.xpath("(//i[text()='add'])[2]")).click();
		Thread.sleep(1000);
		// address line1
		driver.findElement(By.xpath("(//input[@class='address_line1'])[2]")).sendKeys("Gachibowli");
		// entering the address line 2
		driver.findElement(By.xpath("(//input[@class='address_line2'])[2]")).sendKeys("near testtwo hospital");
		// entering the area
		driver.findElement(By.xpath("(//span[@class='selection'])[5]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='Hyderabad']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[3]/div[2]/div/div[4]/input"))
				.sendKeys("Hyd");
		// entering the landmark
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[3]/div[2]/div/div[5]/input"))
				.sendKeys("IIIT park");
		// entering the pincode
		driver.findElement(By.xpath("(//input[@class='pincode'])[2]")).sendKeys("500035");
		// entering the latitude
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[3]/div[2]/div/div[7]/input"))
				.sendKeys("17.440081");
		Thread.sleep(1000);
		// entering the longitude
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[3]/div[2]/div/div[8]/input"))
				.sendKeys("78.348915");
		Thread.sleep(1000);
		// clicking on the save button
		driver.findElement(By.xpath("//div[@class='modal-footer']/input[1]")).click();
		Thread.sleep(3000);
		// clicking on the edit
		driver.findElement(By.xpath("(//i[@class='fa fa-pencil'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("diagnostic_lab_master_mobile")).clear();
		driver.findElement(By.id("diagnostic_lab_master_mobile")).sendKeys("9101511712");
		Thread.sleep(1000);
		// clicking on the save button
		driver.findElement(By.xpath("//div[@class='modal-footer']/input[1]")).click();
		Thread.sleep(3000);
		///////////////////////////////////////////////////////////////////////////////////////////////
		// searching on the lab name
		driver.findElement(By.id("q_lab_name_cont")).sendKeys("Automationtestlab");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// search
		driver.findElement(By.xpath("(//div[@class='col s2'])[2]/input")).click();
		Thread.sleep(3000);
		// clicking on the lab name
		driver.findElement(By.xpath("//a[text()='Automationtestlab']")).click();
		Thread.sleep(2000);
		// adding test
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(3000);
		// individual
		WebElement ind = driver.findElement(By.xpath("(//label[text()='Individual'])[1]"));
		ind.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// pathology
		driver.findElement(By.xpath("//label[text()='Pathology']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// fbs
		driver.findElement(By.xpath("//li[text()='FBS']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the + ADD ideal range
		driver.findElement(By.cssSelector("a.btn-floating.waves-effect.config_btn.green.tooltipped>i")).click();
		Thread.sleep(2000);
		// lower
		driver.findElement(By.cssSelector(
				"input#diagnostic_test_lab_detail_diagnostic_test_lab_ideal_config_masters_attributes_0_lower_age"))
				.sendKeys("5");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// upper
		driver.findElement(By.cssSelector(
				"input#diagnostic_test_lab_detail_diagnostic_test_lab_ideal_config_masters_attributes_0_upper_age"))
				.sendKeys("200");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// gender selection
		driver.findElement(By.xpath("//label[@for='gender']/following-sibling::span/span[1]")).click();
		Thread.sleep(1000);
		// all
		driver.findElement(By.xpath("//li[text()='All']")).click();
		Thread.sleep(1000);
		// ideal range
		driver.findElement(By.cssSelector(
				"input#diagnostic_test_lab_detail_diagnostic_test_lab_ideal_config_masters_attributes_0_ideal_range"))
				.sendKeys("70-130");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// comments
		driver.findElement(By.cssSelector(
				"textarea#diagnostic_test_lab_detail_diagnostic_test_lab_ideal_config_masters_attributes_0_comments"))
				.sendKeys("test comments");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clikcing on the add
		driver.findElement(By.xpath("//div[@class='row addBtn']/a/i")).click();
		Thread.sleep(2000);
		// lower
		driver.findElement(By.xpath("(//input[@class='lower-age'])[2]")).sendKeys("1");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// upper
		driver.findElement(By.xpath("(//input[@class='upper-age'])[2]")).sendKeys("150");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// gender-selection
		driver.findElement(By.xpath("(//label[@for='gender']/following-sibling::span/span[1])[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='All']")).click();
		Thread.sleep(1000);
		// ideal range
		driver.findElement(By.xpath("(//input[@class='ideal-range'])[2]")).sendKeys("70-120");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// removing
		driver.findElement(By.xpath("(//a[@class='remove_fields dynamic'])[2]/i")).click();
		Thread.sleep(1000);
		// continue
		driver.findElement(By.cssSelector("button.waves-effect.waves-dark.btn.green.btnContinue.next-step.right"))
				.click();
		Thread.sleep(2000);

//		// active
//		driver.findElement(By.xpath("(//label[text()='Active'])[2]")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		driver.findElement(By.xpath("(//label[text()='Active'])[2]")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		// continue
//		driver.findElement(By.xpath("(//button[text()='Continue'])[1]")).click();
//		Thread.sleep(1000);
		// cost
		driver.findElement(By.id("diagnostic_test_lab_detail_cost")).sendKeys("100");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// price
		driver.findElement(By.id("diagnostic_test_lab_detail_price")).sendKeys("200");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// save
		driver.findElement(By.xpath("(//input[@name='commit'])[2]")).click();
		Thread.sleep(1000);
		// adding test
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(3000);
		WebElement ind1 = driver.findElement(By.xpath("(//label[text()='Individual'])[1]"));
		ind1.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// radilogy
		WebElement rad = driver.findElement(By.xpath("(//label[text()='Radiology'])[1]"));
		rad.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// OPG
		driver.findElement(By.xpath("//li[text()='OPG']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// active
		for (int i = 0; i <= 1; i++) {
			driver.findElement(By.xpath("(//label[text()='Active'])[2]")).click();
		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		// continue
		driver.findElement(By.xpath("(//button[text()='Continue'])[1]")).click();
		Thread.sleep(1000);
		// cost
		driver.findElement(By.id("diagnostic_test_lab_detail_cost")).sendKeys("1000");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// price
		driver.findElement(By.id("diagnostic_test_lab_detail_price")).sendKeys("2500");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// save
		driver.findElement(By.xpath("(//input[@name='commit'])[2]")).click();
		Thread.sleep(1000);
		// adding test
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(3000);
		WebElement pkg = driver.findElement(By.xpath("(//label[text()=' Popular Package'])[1]"));
		pkg.click();
		// test name
		driver.findElement(By.id("diagnostic_test_lab_detail_test_name")).sendKeys("testpackage");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the dropdown
		driver.findElement(By.xpath("(//span[@class='selection'])[8]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='FBS']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// add
		driver.findElement(By.xpath("(//i[text()='add'])[4]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the dropdown
		driver.findElement(By.xpath("(//span[@class='selection'])[9]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='PPBS']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// add
		driver.findElement(By.xpath("(//i[text()='add'])[4]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the dropdown
		driver.findElement(By.xpath("(//span[@class='selection'])[10]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='ECG']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// continue
		driver.findElement(By.xpath("(//button[text()='Continue'])[1]")).click();
		Thread.sleep(1000);
		// cost
		driver.findElement(By.id("diagnostic_test_lab_detail_cost")).sendKeys("1000");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// price
		driver.findElement(By.id("diagnostic_test_lab_detail_price")).sendKeys("2000");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// save
		driver.findElement(By.xpath("(//input[@name='commit'])[2]")).click();
		Thread.sleep(2000);
		//////////////////////////////////////////////////////////////////////////////////////////////
		// EDIT
		driver.findElement(By.xpath("(//I[@class='fa fa-pencil'])[1]")).click();
		Thread.sleep(3000);
		Robot robot11 = new Robot();
		robot11.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		// removing
		driver.findElement(By.xpath("(//a[@class='remove_fields existing'])[3]/i")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// add
		driver.findElement(By.xpath("(//i[text()='add'])[3]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the dropdown
		driver.findElement(By.xpath("(//span[@class='selection'])[9]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='Lipid Profile']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// continue
		driver.findElement(By.xpath("(//button[text()='Continue'])[1]")).click();
		Thread.sleep(1000);
		// cost
		driver.findElement(By.id("diagnostic_test_lab_detail_cost")).clear();
		driver.findElement(By.id("diagnostic_test_lab_detail_cost")).sendKeys("1500");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// price
		driver.findElement(By.id("diagnostic_test_lab_detail_price")).clear();
		driver.findElement(By.id("diagnostic_test_lab_detail_price")).sendKeys("3000");
		Thread.sleep(3000);
		// save
		driver.findElement(By.xpath("(//input[@value='Save'])[1]")).click();
		Thread.sleep(3000);
		// EDIT
		driver.findElement(By.xpath("(//I[@class='fa fa-pencil'])[2]")).click();
		Thread.sleep(2000);
		// continue
		driver.findElement(By.xpath("(//button[text()='Continue'])[1]")).click();
		Thread.sleep(1000);
		// price
		driver.findElement(By.id("diagnostic_test_lab_detail_price")).clear();
		driver.findElement(By.id("diagnostic_test_lab_detail_price")).sendKeys("2800");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// save
		driver.findElement(By.xpath("(//input[@name='commit'])[2]")).click();
		Thread.sleep(1000);
		// EDIT
		driver.findElement(By.xpath("(//I[@class='fa fa-pencil'])[3]")).click();
		Thread.sleep(2000);
		// continue
		driver.findElement(By.xpath("(//button[text()='Continue'])[1]")).click();
		Thread.sleep(1000);
		// price
		driver.findElement(By.id("diagnostic_test_lab_detail_price")).clear();
		driver.findElement(By.id("diagnostic_test_lab_detail_price")).sendKeys("300");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// save
		driver.findElement(By.xpath("(//input[@name='commit'])[2]")).click();
		Thread.sleep(1000);
		Actions action1 = new Actions(driver);
		action1.moveToElement(
				driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/table/tbody/tr[1]/td[2]/span/img")))
				.build().perform();
		Thread.sleep(1000);
		Actions action2 = new Actions(driver);
		action2.moveToElement(driver
				.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/table/tbody/tr[1]/td[2]/div/span/i")))
				.build().perform();
		Thread.sleep(1000);
		Actions action3 = new Actions(driver);
		action3.moveToElement(
				driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/table/tbody/tr[2]/td[2]/span/img")))
				.build().perform();
		Thread.sleep(1000);
		Actions action4 = new Actions(driver);
		action4.moveToElement(
				driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/table/tbody/tr[3]/td[2]/span/img")))
				.build().perform();
		Thread.sleep(1000);

		///////////////////////////////////////////////////////////////////////////////////////////////////////
		// searching
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='FBS']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// SEARCH
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Thread.sleep(1000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(1000);
		// searching
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='OPG']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// SEARCH
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Thread.sleep(1000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(1000);
		// searching
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='testpackage']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// SEARCH
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Thread.sleep(1000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(1000);
		// link-hospitals
		driver.findElement(By.xpath("//i[@class='fa fa-link']")).click();
		Thread.sleep(1000);
		// add
		driver.findElement(By.xpath("(//i[text()='add'])[2]")).click();
		Thread.sleep(1000);
		Robot robot2 = new Robot();
		robot2.keyPress(KeyEvent.VK_DOWN);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		robot2.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(1000);
		// save
		driver.findElement(By.xpath("(//input[@name='commit'])[2]")).click();
		Thread.sleep(1000);
		// link-hospitals
		driver.findElement(By.xpath("//i[@class='fa fa-link']")).click();
		Thread.sleep(1000);
		// remove
		driver.findElement(By.xpath("(//i[@class='fa fa-times-circle'])[2]")).click();
		Thread.sleep(3000);
		// closing
		driver.findElement(By.xpath("(//div[@class='header_patch'])[4]/span/i")).click();
		Thread.sleep(2000);
		// back
		driver.findElement(By.xpath("//a[text()='Back']")).click();
		Thread.sleep(2000);
		///////////////////////////////////////////////////////////////////////////////////////
		// clicking on the slots
		driver.findElement(By.xpath("(//a[@data-tooltip='Slots'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//a[@data-tooltip='Add New Slots'])[1]/i")).click();
		Thread.sleep(1000);
		// clicking on the drop-down
		driver.findElement(By.xpath("(//input[@type='search'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@type='search'])[1]")).sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// clicking on the drop-down
		driver.findElement(By.xpath("(//input[@type='search'])[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@type='search'])[2]")).sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		for (int i = 0; i <= 0; i++) {
			driver.findElement(By.xpath("(//input[@type='search'])[2]")).sendKeys(Keys.DOWN);
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		}
		driver.findElement(By.xpath("(//input[@type='search'])[2]")).sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		for (int i = 0; i <= 1; i++) {
			driver.findElement(By.xpath("(//input[@type='search'])[2]")).sendKeys(Keys.DOWN);
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		}
		driver.findElement(By.xpath("(//input[@type='search'])[2]")).sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		for (int i = 0; i <= 2; i++) {
			driver.findElement(By.xpath("(//input[@type='search'])[2]")).sendKeys(Keys.DOWN);
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		}
		driver.findElement(By.xpath("(//input[@type='search'])[2]")).sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		for (int i = 0; i <= 3; i++) {
			driver.findElement(By.xpath("(//input[@type='search'])[2]")).sendKeys(Keys.DOWN);
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		}
		driver.findElement(By.xpath("(//input[@type='search'])[2]")).sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		for (int i = 0; i <= 4; i++) {
			driver.findElement(By.xpath("(//input[@type='search'])[2]")).sendKeys(Keys.DOWN);
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		}
		driver.findElement(By.xpath("(//input[@type='search'])[2]")).sendKeys(Keys.ENTER);
		Thread.sleep(2000);
		// removing the selected monday
		driver.findElement(By.xpath("(//span[@class='select2-selection__choice__remove'])[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@type='search'])[2]")).click();
		Thread.sleep(1000);
		// clicking on the time
		driver.findElement(By.xpath("(//span[@class='selection'])[5]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='07:00 AM']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("//li[text()='30']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("//li[text()='10:00 PM']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("//li[text()='00']")).click();
		Thread.sleep(1000);
		// save
		driver.findElement(By.cssSelector("input.btn.green.right")).click();
		Thread.sleep(2000);
		// closing
		// driver.findElement(By.cssSelector("div#slot-modal>div>div>span>i")).click();
		// Thread.sleep(1000);
		////////////////////////////////////////////////////////////////////////////////////////////////////////
		// clicking on the tests
		driver.findElement(By.xpath("//a[text()='Tests']")).click();
		Thread.sleep(1000);
		// clicking on the drop-down
		driver.findElement(By.xpath("(//span[@class='selection'])[2]/span")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='FBS']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// search
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(1000);
		driver.navigate().to("https://customer.nanohealthplan.com/master_data_dashboard");
		// driver.navigate().to("https://nhtestserver.ap-south-1.elasticbeanstalk.com/master_data_dashboard");
		Thread.sleep(1000);
	}

	@Test(priority = 5)
	public void screenszie() {

	}

	@Test(priority = 6)

	public void Staffmembers() throws Exception {
		/*
		 * Robot robot1 = new Robot(); for(int i=0; i<1; i++) {
		 * robot1.keyPress(KeyEvent.VK_CONTROL); robot1.keyPress(KeyEvent.VK_ADD);
		 * robot1.keyRelease(KeyEvent.VK_ADD); robot1.keyPress(KeyEvent.VK_CONTROL);
		 * Thread.sleep(1000); }
		 */
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[9]/a")).click();
		Thread.sleep(1000);
		// clicking on the add new user icon +
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div[1]/div[1]/div/form/div[6]/a/i")).click();
		Thread.sleep(1000);
		// entering the first name
		driver.findElement(By.cssSelector("input#user_frst_nm")).sendKeys("Automation");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the second name
		driver.findElement(By.cssSelector("input#user_lst_nm")).sendKeys("Staffmember1");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the mail id
		driver.findElement(By.cssSelector("input#user_email")).sendKeys("Automationstaffmem1@gmail.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the mobile number
		driver.findElement(By.cssSelector("input#usr_mobile")).sendKeys("8899002188");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// selecting the gender
		WebElement gender = driver.findElement(By.xpath("//label[text()='Male']"));
		gender.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		// selecting the role
		driver.findElement(By.xpath(
				"/html/body/main/div/div[2]/div[3]/div/div[2]/div/div[2]/form/div[4]/div/div/div[1]/span/span[1]/span"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Doctor']")).click();
		Thread.sleep(2000);
		// selecting the provider
		driver.findElement(By.xpath("//li[text()='NH_IP+OP']")).click();
		// selecting the dashboard
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div[3]/div/div[2]/div/div[2]/form/div[4]/div/div/div[3]/span/span[1]/span")).click();
		// Thread.sleep(1000);
		// driver.findElement(By.xpath("//li[text()='CorporateManager']")).click();
		// Thread.sleep(1000);
		// selecting the checkboxes
		WebElement cbox1 = driver.findElement(By.xpath("(//label[text()='Full Access'])[1]"));
		cbox1.click();
		Thread.sleep(1000);
		WebElement cbox2 = driver.findElement(By.xpath("(//label[text()='Master Data Access'])[1]"));
		cbox2.click();
		Thread.sleep(1000);
		// clicking on the add button
		driver.findElement(By.xpath("(//i[text()='add'])[2]")).click();
		Thread.sleep(1000);
		// clicking on the drop down for role
		driver.findElement(By.xpath(
				"/html/body/main/div/div[2]/div[3]/div/div[2]/div/div[2]/form/div[4]/div[2]/div/div[1]/span/span[1]/span"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Dietitian']")).click();
		Thread.sleep(2000);
		// selecting from the drop down for provider
		Robot robot1 = new Robot();
		robot1.keyPress(KeyEvent.VK_DOWN);
		Thread.sleep(1000);
		robot1.keyPress(KeyEvent.VK_ENTER);
		// driver.findElement(By.xpath("//li[text()='NH_IP+OP']")).click();
		Thread.sleep(1000);
		// clicking on the dashboard
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div[3]/div/div[2]/div/div[2]/form/div[4]/div[2]/div/div[3]/span/span[1]/span")).click();
		// Thread.sleep(1000);
		// driver.findElement(By.xpath("//li[text()='Clinic_Manager']")).click();
		// Thread.sleep(1000);
		// selecting the checkboxes
		WebElement cbox3 = driver.findElement(By.xpath("(//label[text()='Full Access'])[2]"));
		cbox3.click();
		Thread.sleep(1000);
		WebElement cbox4 = driver.findElement(By.xpath("(//label[text()='Master Data Access'])[2]"));
		cbox4.click();
		Thread.sleep(1000);
		// clicking on the submit button
		driver.findElement(By.cssSelector("input#submit_btn3")).click();
		Thread.sleep(3000);
		// clicking on the edit
		driver.findElement(By.xpath("(//i[@class='fa fa-pencil'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#usr_mobile")).clear();
		Thread.sleep(1000);
		// entering the mobile number
		driver.findElement(By.cssSelector("input#usr_mobile")).sendKeys("8114331158");
		Thread.sleep(1000);
		// clicking on the submit button
		driver.findElement(By.cssSelector("input#submit_btn3")).click();
		Thread.sleep(3000);
		// searching with the name
		driver.findElement(By.cssSelector("input#q_frst_nm_or_lst_nm_cont")).sendKeys("Automation");
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(1000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(1000);
		driver.navigate().to("https://customer.nanohealthplan.com/master_data_dashboard");
		// driver.navigate().to("https://nhtestserver.ap-south-1.elasticbeanstalk.com/master_data_dashboard");
		Thread.sleep(1000);
	}

	@Test(priority = 8)
	public void OPProcedure() throws Exception {
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[11]/a")).click();
		Thread.sleep(1000);
		// service name search
		driver.findElement(By.xpath("(//span[@class='selection'])[2]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='test']")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(1000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(1000);
		// active
		driver.findElement(By.xpath("(//span[@class='selection'])[3]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='Yes']")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(1000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(1000);
		driver.navigate().to("https://customer.nanohealthplan.com/master_data_dashboard");
		// driver.navigate().to("https://nhtestserver.ap-south-1.elasticbeanstalk.com/master_data_dashboard");
		Thread.sleep(1000);
	}

	@Test(enabled = false)
	public void Chargemasters() throws Exception {
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[12]/a")).click();
		Thread.sleep(1000);
		// clicking on the add new charge code detail
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/form/div/div/a/i")).click();
		Thread.sleep(1000);
		// selecting the service type
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[1]/span/span[1]/span"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[1]/span/span[1]/span"))
				.sendKeys(Keys.DOWN);
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[1]/span/span[1]/span"))
				.sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		// selecting the service detail
		driver.findElement(By.xpath("//li[text()='Covid19 Basic']")).click();
		Thread.sleep(1000);
		// entering the hospital service name
		driver.findElement(By.id("hospital_surgery_mapping_master_alias")).sendKeys("service");
		Thread.sleep(1000);
		// entering the charge code
		driver.findElement(By.id("hospital_surgery_mapping_master_charge_code_master_id")).sendKeys("100");
		Thread.sleep(1000);
		// selecting the room type
		driver.findElement(By.xpath(
				"/html/body/main/div/div[3]/div/div[2]/form/div[2]/div/div/div/div[1]/span/span[1]/span/span[1]"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Single Room']")).click();
		Thread.sleep(1000);
		// selecting the department
		driver.findElement(By.xpath(
				"/html/body/main/div/div[3]/div/div[2]/form/div[2]/div/div/div/div[2]/span/span[1]/span/span[1]"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Emergency']")).click();
		Thread.sleep(1000);
		// selecting the payment mode
		driver.findElement(By.xpath(
				"/html/body/main/div/div[3]/div/div[2]/form/div[2]/div/div/div/div[3]/span/span[1]/span/span[1]"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Self']")).click();
		Thread.sleep(1000);
		// entering the price
		driver.findElement(
				By.id("hospital_surgery_mapping_master_ip_charge_configuration_details_attributes_0_final_price"))
				.sendKeys("2000");
		// clicking on the save button
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[4]/input")).click();
		Thread.sleep(3000);
		driver.navigate().to("https://customer.nanohealthplan.com/master_data_dashboard");
		Thread.sleep(1000);
	}

	@Test(priority = 9)

	public void Roommasters() throws Exception {
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[13]/a")).click();
		Thread.sleep(2000);
		// clicking on the room type details
		driver.findElement(By.xpath("//a[text()='Room Type Details']")).click();
		Thread.sleep(1000);
		// clicking on the plus - add room type
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(1000);
		// room-type
		driver.findElement(By.cssSelector("input#clinic_room_type_master_room_type"))
				.sendKeys("Automation room types1");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// description
		driver.findElement(By.cssSelector("input#clinic_room_type_master_desc")).sendKeys("Test description1");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// clicking on the drop-down
		driver.findElement(By.xpath("//span[@class='selection']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// clicking on the save
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(1000);
		// clicking on the edit
		driver.findElement(By.xpath("(//i[@class='fa fa-pencil'])[1]")).click();
		Thread.sleep(1000);
		// room-type
		driver.findElement(By.cssSelector("input#clinic_room_type_master_room_type")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#clinic_room_type_master_room_type"))
				.sendKeys("Automation room types1");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// clicking on the save
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(2000);

		// clicking on the room details
		driver.findElement(By.xpath("//a[text()='Room Details']")).click();
		Thread.sleep(2000);
		// click on add room + button
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Automation room types1']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// entering the room no
		driver.findElement(By.id("clinic_room_master_room_number")).sendKeys("1A");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("clinic_room_master_desc")).sendKeys("Automation test room1");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("clinic_room_master_price")).sendKeys("2000");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(
				By.xpath("/html/body/main/div/div[4]/div/div[2]/form/div[2]/div/div/div[2]/div/div[1]/div/input"))
				.sendKeys("1A");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(
				By.xpath("/html/body/main/div/div[4]/div/div[2]/form/div[2]/div/div/div[2]/div/div[2]/div/input"))
				.sendKeys("Automation test room one");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(
				By.xpath("/html/body/main/div/div[4]/div/div[2]/form/div[2]/div/div/div[2]/div/div[3]/div/input"))
				.clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(
				By.xpath("/html/body/main/div/div[4]/div/div[2]/form/div[2]/div/div/div[2]/div/div[3]/div/input"))
				.sendKeys("1000");
		Thread.sleep(1000);

		// clicking on the add button
		driver.findElement(By.xpath("(//i[text()='add'])[2]")).click();
		Thread.sleep(1000);
		driver.findElement(
				By.xpath("/html/body/main/div/div[4]/div/div[2]/form/div[2]/div[2]/div/div[2]/div/div[1]/div/input"))
				.sendKeys("1B");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(
				By.xpath("/html/body/main/div/div[4]/div/div[2]/form/div[2]/div[2]/div/div[2]/div/div[2]/div/input"))
				.sendKeys("Automation test room two");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(
				By.xpath("/html/body/main/div/div[4]/div/div[2]/form/div[2]/div[2]/div/div[2]/div/div[3]/div/input"))
				.clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(
				By.xpath("/html/body/main/div/div[4]/div/div[2]/form/div[2]/div[2]/div/div[2]/div/div[3]/div/input"))
				.sendKeys("1200");
		Thread.sleep(1000);
		// save
		driver.findElement(By.xpath("/html/body/main/div/div[4]/div/div[2]/form/div[4]/input[1]")).click();
		Thread.sleep(3000);
		// clicking on the edit
		driver.findElement(By.xpath("(//i[@class='fa fa-pencil'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(
				By.xpath("/html/body/main/div/div[4]/div/div[2]/form/div[2]/div[2]/div/div[2]/div/div[3]/div/input"))
				.clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(
				By.xpath("/html/body/main/div/div[4]/div/div[2]/form/div[2]/div[2]/div/div[2]/div/div[3]/div/input"))
				.sendKeys("1000");
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[4]/div/div[2]/form/div[4]/input[1]")).click();
		Thread.sleep(5000);
		driver.navigate().to("https://customer.nanohealthplan.com/master_data_dashboard");
		// driver.navigate().to("https://nhtestserver.ap-south-1.elasticbeanstalk.com/master_data_dashboard");
		Thread.sleep(1000);
	}

	@Test(priority = 10)
	public void Homecareservices() throws Exception {
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[14]/a")).click();
		Thread.sleep(2000);
		// clicking on the service name
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='Home service1']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// search
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(1000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(1000);
		// searching through the active
		driver.findElement(By.xpath("(//span[@class='selection'])[2]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='Yes']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// search
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(1000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(1000);
		driver.navigate().to("https://customer.nanohealthplan.com/master_data_dashboard");
		// driver.navigate().to("https://nhtestserver.ap-south-1.elasticbeanstalk.com/master_data_dashboard");
		Thread.sleep(1000);

	}

	@Test(priority = 11)

	public void Brandmasters() throws Exception {
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[15]/a")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[1]/div/span/span[1]/span"))
				.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("//li[text()='Vaccine']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='ALCON']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Tablet']")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#brand_master_brand_name")).sendKeys("Automation brandmaster3");
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#brand_master_brand_desc")).sendKeys("ABCDE7123487");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@id='brand_master_tax_service_mapping_master_attributes_hsncode']"))
				.sendKeys("1234");
		Thread.sleep(1000);
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		driver.findElement(
				By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[3]/div[1]/div/span/span[1]/span/ul/li/input"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Covid19']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@id='brand_master_mrp']")).sendKeys("200");
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#brand_master_tax_service_mapping_master_attributes_igst"))
				.sendKeys(Keys.PAGE_DOWN);
		Thread.sleep(2000);
		WebElement checkbox1 = driver.findElement(By.xpath("//label[text()='Active']"));
		checkbox1.click();
		Thread.sleep(1000);
		WebElement checkbox2 = driver.findElement(By.xpath("//label[text()='Verified']"));
		checkbox2.click();
		Thread.sleep(1000);
		// save
		driver.findElement(By.xpath("//input[@value='Save']")).click();
		Thread.sleep(3000);
		// clicking on the edit
		driver.findElement(By.xpath("(//i[@class='fa fa-pencil'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#brand_master_brand_desc")).clear();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#brand_master_brand_desc")).sendKeys("ABC007123435");
		Thread.sleep(1000);
		// save
		driver.findElement(By.xpath("//input[@value='Save']")).click();
		Thread.sleep(3000);
		// searching with the brand name
		driver.findElement(By.cssSelector("input#q_brand_name_start")).sendKeys("Automation brandmaster3");
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(1000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(1000);
		driver.navigate().to("https://customer.nanohealthplan.com/master_data_dashboard");
		// driver.navigate().to("https://nhtestserver.ap-south-1.elasticbeanstalk.com/master_data_dashboard");
		Thread.sleep(1000);

	}

	@Test(priority = 12)

	public void Diseaseprograms() throws Exception {
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[16]/a")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(1000);
		// entering the program name
		driver.findElement(By.cssSelector("input#package_master_pckg_nm")).sendKeys("Automationdiseaseprogram1");
		Thread.sleep(1000);
		// selecting the effective date
		driver.findElement(By.cssSelector("input.pick-date.stdt ")).click();
		Thread.sleep(1000);
		// 20
		driver.findElement(By.xpath("//button[text()='1']")).click();
		Thread.sleep(1000);
		// selecting the end date
		driver.findElement(By.cssSelector("input.pick-date.endt ")).click();
		Thread.sleep(1000);
		// 28
		driver.findElement(By.xpath("(//button[text()='30'])[2]")).click();
		Thread.sleep(1000);
		// entering the duration
		driver.findElement(By.cssSelector("input#duration")).sendKeys("4");
		Thread.sleep(1000);
		// selecting the months
		driver.findElement(
				By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[5]/div/span/span[1]/span/span[1]"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Weeks']")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("textarea#package_master_pckg_desc"))
				.sendKeys("Automationdiseaseprogram descriptionn");
		Thread.sleep(1000);
		// sending the demo pro.image
		driver.findElement(By.cssSelector("input#package_image_url"))
				.sendKeys("C:\\Users\\Lenovo\\OneDrive\\images\\program.png");
		Thread.sleep(1000);
		WebElement print = driver.findElement(By.xpath("//label[text()='Print description']"));
		print.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		WebElement radio = driver.findElement(By.xpath("//label[text()='Is Visible Web']"));
		radio.click();
		Thread.sleep(1000);
		driver.findElement(
				By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[2]/div[5]/div/span/span[1]/span/span[1]"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='CardiologyPackage s']")).click();
		Thread.sleep(1000);
		driver.findElement(
				By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[3]/div/div/div[1]/span/span[1]/span")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Doctor Consultation']")).click();
		Thread.sleep(1000);
		// selecting the service name
		// driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[3]/div/div/div[2]/span/span[1]/span")).click();
		Thread.sleep(2000);
		// WebElement we = driver.findElement(By.xpath("//li[text()='Cardiology']"));
		// JavascriptExecutor js = (JavascriptExecutor) driver;
		// js.executeScript("arguments[0].click();", we);
		// WebElement we = driver.findElement(By.xpath("//li[text()='Cardiology']"));
		// we.click();
		driver.findElement(By.xpath("//li[text()='Cardiology']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Clinic']")).click();
		Thread.sleep(1000);
		// selecting the whose resp
		// driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[3]/div/div/div[4]/div[2]/span/span[1]/span")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Doctor']")).click();
		// entering the cost
		driver.findElement(By.id("package_master_patient_package_details_attributes_0_service_cost")).sendKeys("2000");
		Thread.sleep(1000);
		// entering the gst
		driver.findElement(By.id("package_master_patient_package_details_attributes_0_gst_amt")).clear();
		Thread.sleep(1000);
		driver.findElement(By.id("package_master_patient_package_details_attributes_0_gst_amt")).sendKeys("6");
		Thread.sleep(1000);
		// entering the pay %
		driver.findElement(By.id("package_master_patient_package_details_attributes_0_min_pay")).sendKeys("4");
		Thread.sleep(1000);
		// entering the time cycle
		// driver.findElement(By.id("package_master_patient_package_details_attributes_0_time_cycle")).sendKeys("1");
		// Thread.sleep(1000);
		// every
		driver.findElement(By.id("package_master_patient_package_details_attributes_0_time_cycle")).sendKeys("1");
		Thread.sleep(1000);
		// selecting the time cycle type i.e dys,weeks,months etc.
		driver.findElement(
				By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[3]/div/div/div[5]/div[6]/span/span[1]/span"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Weeks']")).click();
		Thread.sleep(1000);
		// entering the time
		driver.findElement(By.id("package_master_patient_package_details_attributes_0_service_time")).click();
		Thread.sleep(1000);
		// driver.findElement(By.xpath("//div[text()='12']")).click(); //12
		// Thread.sleep(1000);
		// driver.findElement(By.xpath("//div[text()='30']")).click(); //30 mins
		// Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='Ok'])[1]")).click();
		Thread.sleep(1000);
		// clicking on the add button
		driver.findElement(By.xpath("(//i[text()='add'])[2]")).click();
		Thread.sleep(1000);
		// clicking on the what dropdown
		driver.findElement(
				By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[3]/div[2]/div/div[1]/span/span[1]/span"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Lab']")).click();
		Thread.sleep(1000);
		// selectinging the service name
		driver.findElement(By.xpath("//li[text()='HbA1c']")).click();
		Thread.sleep(1000);
		// selecting the where
		driver.findElement(By.xpath("//li[text()='Clinic']")).click();
		Thread.sleep(1000);
		// selecting the whose responsible
		driver.findElement(By.xpath("//li[text()='Doctor']")).click();
		Thread.sleep(1000);
		// cost
		// driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[3]/div[2]/div/div[4]/div[3]/input")).sendKeys("1000");
		// Thread.sleep(1000);
		// gst
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[3]/div[2]/div/div[5]/div[1]/input"))
				.clear();
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[3]/div[2]/div/div[5]/div[1]/input"))
				.sendKeys("6");
		Thread.sleep(1000);
		// pay
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[3]/div[2]/div/div[5]/div[2]/input"))
				.sendKeys("1");
		Thread.sleep(1000);
		// entering the when
		// driver.findElement(By.xpath("(//input[@class='time_cycle'])[2]")).sendKeys("1");
		// Thread.sleep(1000);
		// selecting the time cycle type i.e dys,weeks,months etc.
		driver.findElement(By.xpath(
				"/html/body/main/div/div[3]/div/div[2]/form/div[3]/div[2]/div/div[5]/div[6]/span/span[1]/span/span[1]"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Weeks']")).click();
		Thread.sleep(1000);
		// time
		driver.findElement(By.xpath("(//input[@class='service_time timepicker'])[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='Ok'])[4]")).click();
		Thread.sleep(1000);
		// clicking on the submit btn
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[6]/input[1]")).click();
		Thread.sleep(3000);
		// clicking on the edit
		driver.findElement(By.xpath("(//i[@class='fa fa-pencil'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("package_master_pckg_desc")).clear();
		Thread.sleep(1000);
		driver.findElement(By.id("package_master_pckg_desc")).sendKeys("Automationdiseaseprogram description");
		Thread.sleep(1000);
		// clicking on the submit btn
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[6]/input[1]")).click();
		Thread.sleep(3000);
		// searching with the name
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Automationdiseaseprogram1']")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(1000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(1000);
		driver.navigate().to("https://customer.nanohealthplan.com/master_data_dashboard");
		// driver.navigate().to("https://nhtestserver.ap-south-1.elasticbeanstalk.com/master_data_dashboard");
		Thread.sleep(1000);

	}

	@Test(priority = 13)

	public void Promocode() throws Exception {
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[17]/a")).click();
		Thread.sleep(1000);
		// clicking on the add new icon +
		driver.findElement(By.xpath("//i[text()='add']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// entering the promo code
		driver.findElement(By.cssSelector("input#promo_code_master_promo_code")).sendKeys("Automation codee3");
		Thread.sleep(1000);
		// selecting the start date -
		driver.findElement(By.cssSelector("input#promo_code_master_start_date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='1']")).click();
		Thread.sleep(1000);
		// selecting the end date
		driver.findElement(By.cssSelector("input#promo_code_master_end_date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='30'])[2]")).click();
		Thread.sleep(1000);
		// selecting the program
		driver.findElement(By.xpath(
				"/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[5]/div/div/div/div[1]/div/div/span/span[1]/span/ul/li/input"))
				.click();
		driver.findElement(By.xpath("//li[text()='NanoHealth-HYD']")).click();
		Thread.sleep(1000);
		// selecting the status master
		driver.findElement(By.xpath(
				"/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[5]/div/div/div/div[2]/div/div/span/span[1]/span/ul/li/input"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Registered Users']")).click();
		Thread.sleep(1000);
		// selecting the service master
		driver.findElement(By.xpath(
				"/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[5]/div/div/div/div[3]/div/div/span/span[1]/span/ul/li/input"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Doctor Consultation']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath(
				"/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[5]/div/div/div/div[3]/div/div/span/span[1]/span/ul/li/input"))
				.click();
		driver.findElement(By.xpath("//li[text()='Dietician Consultation']")).click();
		Thread.sleep(1000);
//		// entering the logic
//		driver.findElement(By.id("promo_code_master_promo_code_service_details_attributes_0_custom_logic"))
//				.sendKeys("Demo Logic");
//		Thread.sleep(1000);
		// entering the discount
		driver.findElement(By.id("promo_code_master_promo_code_service_details_attributes_0_discount")).clear();
		driver.findElement(By.className("discount")).sendKeys("5");
		Thread.sleep(1000);
		// entering the flat discount
		// driver.findElement(By.className("amount")).sendKeys("5");
		// Thread.sleep(1000);
		// entering the max discount
		// driver.findElement(By.className("max_disc_amt")).sendKeys("8");
		// Thread.sleep(1000);
		// entering the max utilization
		// driver.findElement(By.className("max_utilisation")).sendKeys("5");
		// Thread.sleep(1000);
		// clicking on the checkbox-family
		WebElement fam = driver.findElement(By.xpath("//label[text()='Family?']"));
		Thread.sleep(1000);
		fam.click();
		// clicking on the save button
		driver.findElement(By.xpath("//input[@value='Save']")).click();
		Thread.sleep(3000);
		// edit
		driver.findElement(By.xpath("(//i[@class='fa fa-pencil'])[1]")).click();
		Thread.sleep(1000);
		// entering the promo code
		driver.findElement(By.cssSelector("input#promo_code_master_promo_code")).clear();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#promo_code_master_promo_code")).sendKeys("Automation code3");
		Thread.sleep(1000);
		// clicking on the save button
		driver.findElement(By.xpath("//input[@value='Save']")).click();
		Thread.sleep(3000);
		// searching with the promo code
		driver.findElement(By.xpath("//span[@class='selection']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Automation code3']")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(1000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(1000);
		driver.navigate().to("https://customer.nanohealthplan.com/master_data_dashboard");
		// driver.navigate().to("https://nhtestserver.ap-south-1.elasticbeanstalk.com/master_data_dashboard");
		Thread.sleep(1000);
	}

	@Test(priority = 14)

	public void Districts() throws Exception {
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[18]/a")).click();
		Thread.sleep(2000);
		// click on the add new district icon +
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(1000);
		// clicking on the state
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[1]/span/span[1]/span"))
				.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[1]/span/span[1]/span"))
				.sendKeys(Keys.DOWN);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[1]/span/span[1]/span"))
				.sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.cssSelector("input#district_master_district_name")).sendKeys("Automation district1");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.cssSelector("input#district_master_district_code")).sendKeys("500001");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		WebElement active = driver.findElement(By.xpath("//label[text()='Active']"));
		active.click();
		Thread.sleep(1000);
		// save
		driver.findElement(By.xpath("//input[@value='Save']")).click();
		Thread.sleep(3000);
		// edit
		driver.findElement(By.xpath("(//i[@class='fa fa-pencil'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#district_master_district_code")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.cssSelector("input#district_master_district_code")).sendKeys("500075");
		Thread.sleep(1000);
		// save
		driver.findElement(By.xpath("//input[@value='Save']")).click();
		Thread.sleep(3000);

//		// clicking on the dropdown
//		driver.findElement(By.xpath("//span[@class='selection']")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("//li[text()='Automation district']")).click();
//		Thread.sleep(1000);
//		// search
//		driver.findElement(By.xpath("//input[@name='commit']")).click();
//		Thread.sleep(1000);
//		// reset
//		driver.findElement(By.xpath("//a[text()='Reset']")).click();
//		Thread.sleep(3000);
		driver.navigate().to("https://customer.nanohealthplan.com/master_data_dashboard");
		// driver.navigate().to("https://nhtestserver.ap-south-1.elasticbeanstalk.com/master_data_dashboard");
		Thread.sleep(1000);
	}

	@Test(priority = 15)

	public void UserAdDetails() throws Exception {
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[19]/a")).click();
		Thread.sleep(1000);
		// clicking on the new userad details icon +
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(1000);
		// service
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[2]/span/span[1]/span"))
				.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[2]/span/span[1]/span"))
				.sendKeys(Keys.DOWN);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[2]/span/span[1]/span"))
				.sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Diabetes Prevention Program']")).click();
		Thread.sleep(1000);
		// appointment type
		driver.findElement(By.xpath("//li[text()='Clinic']")).click();
		Thread.sleep(1000);
		// description
		driver.findElement(By.cssSelector("textarea#user_add_detail_desc")).sendKeys("Automation descriptionn1");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[2]/div[3]/input"))
				.sendKeys("White");
		Thread.sleep(2000);
		// sending the url
		driver.findElement(By.cssSelector("input#add_url"))
				.sendKeys("C:\\Users\\Lenovo\\Pictures\\Screenshots\\Screenshot (1).png");
		Thread.sleep(1000);
		// sending the link url
		driver.findElement(By.cssSelector("input#link_url"))
				.sendKeys("C:\\Users\\Lenovo\\Pictures\\Screenshots\\Screenshot (1).png");
		Thread.sleep(2000);
		// clicking on the save button
		driver.findElement(By.xpath("//input[@value='Save']")).click();
		Thread.sleep(3000);
		// edit
		driver.findElement(By.xpath("(//i[@class='fa fa-pencil'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("textarea#user_add_detail_desc")).clear();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("textarea#user_add_detail_desc")).sendKeys("Automation descriptionn1");
		Thread.sleep(1000);
		// clicking on the save button
		driver.findElement(By.xpath("//input[@value='Save']")).click();
		Thread.sleep(3000);
		// searching witht the service
		driver.findElement(By.xpath("//span[@class='selection']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("//li[text()='Lab']")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(1000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(1000);
		driver.navigate().to("https://customer.nanohealthplan.com/master_data_dashboard");
		// driver.navigate().to("https://nhtestserver.ap-south-1.elasticbeanstalk.com/master_data_dashboard");
		Thread.sleep(1000);

	}

	@Test(priority = 16)

	public void Taxservice() throws Exception {
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[20]/a")).click();
		Thread.sleep(1000);
		// clicking on the add new tax service= +
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(1000);
		// entering the hsncode
		driver.findElement(By.cssSelector("input#tax_service_mapping_master_hsncode")).sendKeys("879001");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the cgst
		driver.findElement(By.cssSelector("input#tax_service_mapping_master_cgst")).sendKeys("6");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the sgst
		driver.findElement(By.cssSelector("input#tax_service_mapping_master_sgst")).sendKeys("6");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the igst
		driver.findElement(By.cssSelector("input#tax_service_mapping_master_igst")).sendKeys("12");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		// clicking on the save button
		driver.findElement(By.xpath("//input[@value='Save']")).click();
		Thread.sleep(3000);
		// edit
		driver.findElement(By.xpath("(//i[@class='fa fa-pencil'])[1]")).click();
		Thread.sleep(1000);
		// entering the hsncode
		driver.findElement(By.cssSelector("input#tax_service_mapping_master_hsncode")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the hsncode
		driver.findElement(By.cssSelector("input#tax_service_mapping_master_hsncode")).sendKeys("879000");
		Thread.sleep(1000);
		// clicking on the save button
		driver.findElement(By.xpath("//input[@value='Save']")).click();
		Thread.sleep(3000);
		// searching with the hsn code
		driver.findElement(By.xpath("//span[@class='selection']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='879000']")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(1000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(1000);
		driver.navigate().to("https://customer.nanohealthplan.com/master_data_dashboard");
		// driver.navigate().to("https://nhtestserver.ap-south-1.elasticbeanstalk.com/master_data_dashboard");
		Thread.sleep(1000);

	}

	@Test(priority = 17)

	public void Forms() throws Exception {
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[21]/a")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(1000);
		// entering the template name
		driver.findElement(By.cssSelector("input#custom_template_pdf_detail_template_name"))
				.sendKeys("Automation testformm1");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// selecting the service
		driver.findElement(By.xpath("//span[@class='selection']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='Doctor Consultation']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// sending the header image [demo]
		driver.findElement(By.cssSelector("input#custom_template_pdf_detail_template_header_url"))
				.sendKeys("C:\\Users\\Lenovo\\OneDrive\\images\\header.png");
		Thread.sleep(2000);
		// sending the footer image [demo]
		driver.findElement(By.cssSelector("input#custom_template_pdf_detail_footer_header_url"))
				.sendKeys("C:\\Users\\Lenovo\\OneDrive\\images\\footer.png");
		Thread.sleep(1000);
		// entering the header height
		driver.findElement(By.cssSelector("input#custom_template_pdf_detail_template_header_height")).sendKeys("80");
		Thread.sleep(1000);
		// entering the footer height
		driver.findElement(By.cssSelector("input#custom_template_pdf_detail_template_footer_height")).sendKeys("30");
		Thread.sleep(1000);
		// clicking on the save
		driver.findElement(By.xpath("//input[@value='Save']")).click();
		Thread.sleep(3000);
		// edit
		driver.findElement(By.xpath("(//i[@class='fa fa-pencil'])[1]")).click();
		Thread.sleep(1000);
		// entering the template name
		driver.findElement(By.cssSelector("input#custom_template_pdf_detail_template_name")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the template name
		driver.findElement(By.cssSelector("input#custom_template_pdf_detail_template_name"))
				.sendKeys("Automation testform");
		Thread.sleep(1000);
		// clicking on the save
		driver.findElement(By.xpath("//input[@value='Save']")).click();
		Thread.sleep(3000);
		// searching with the template name
		driver.findElement(By.cssSelector("input#q_template_name_eq")).sendKeys("Automation testform1");
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(1000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(1000);
		driver.navigate().to("https://customer.nanohealthplan.com/master_data_dashboard");
		// driver.navigate().to("https://nhtestserver.ap-south-1.elasticbeanstalk.com/master_data_dashboard");
		Thread.sleep(1000);
	}

//
//	@Test(priority = 18)
//	public void Sc() {
//
//	}

	// screening camps
	@Test(priority = 18)
	public void Screeningcamps() throws Exception {
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[22]/a")).click();
		Thread.sleep(1000);
		// clicking on the add
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(1000);
		// entering the camp name
		driver.findElement(By.cssSelector("input#camp_name")).sendKeys("Automation testcamp2");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the drop-down for selecting location
		driver.findElement(By.xpath("(//span[@class='selection'])[5]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='Gachibowli']")).click();
		Thread.sleep(2000);
		// clicking on the drop-down for selecting program
		driver.findElement(By.xpath("(//span[@class='selection'])[6]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//span[@class='selection'])[6]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='NanoHealth-HYD']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the promocode
		driver.findElement(By.xpath("(//span[@class='selection'])[8]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='FREE']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the capacity
		driver.findElement(By.cssSelector("input#capacity")).sendKeys("300");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the start date
		driver.findElement(By.cssSelector("input#starting-date")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// present date
		driver.findElement(By.xpath("//td[@class='is-today']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// selecting the camp start time
		driver.findElement(By.cssSelector("input#screening_camp_master_start_time")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// 8
		driver.findElement(By.xpath("(//div[@class='timepicker-canvas'])[1]//following-sibling::div[1]/div[8]"))
				.click();
		Thread.sleep(1000);
		// clicking on the am
		driver.findElement(By.xpath("(//div[@class='timepicker-span-am-pm'])[1]/div[1]")).click();
		Thread.sleep(1000);
		// 00 minutes
		driver.findElement(By.xpath("//div[@class='timepicker-dial timepicker-minutes']/div[1]")).click();
		Thread.sleep(1000);
		// clicking on the ok
		driver.findElement(By.xpath("(//div[@class='confirmation-btns'])[1]/button[2]")).click();
		Thread.sleep(1000);
		// clicking on the end date
		driver.findElement(By.cssSelector("input#end-date")).click();
		Thread.sleep(1000);
		// end date
		driver.findElement(By.xpath("(//button[text()='30'])[2]")).click();
		Thread.sleep(1000);
		// clicking on the end time
		driver.findElement(By.cssSelector("input#screening_camp_master_end_time")).click();
		Thread.sleep(1000);
		// 5
		driver.findElement(By.xpath("(//div[@class='timepicker-canvas'])[2]//following-sibling::div[1]/div[5]"))
				.click();
		Thread.sleep(1000);
		// pm
		driver.findElement(By.xpath("(//div[@class='timepicker-span-am-pm'])[2]/div[2]")).click();
		Thread.sleep(1000);
		// 30 minutes
		driver.findElement(By.xpath("(//div[@class='timepicker-dial timepicker-minutes'])[2]/div[7]")).click();
		Thread.sleep(1000);
		// clicking on the ok
		driver.findElement(By.xpath("(//div[@class='confirmation-btns'])[2]/button[2]")).click();
		Thread.sleep(1000);
		Robot robot = new Robot();
		for (int i = 0; i <= 2; i++) {
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_SUBTRACT);
		}
		// entering the age from
		driver.findElement(By.cssSelector("input#age_lwr_lmt")).sendKeys("20");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the age to
		driver.findElement(By.cssSelector("input#age_upr_lmt")).sendKeys("1000");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// selecting the check box
		WebElement ispub = driver.findElement(By.xpath("//label[text()='Is Public']"));
		ispub.click();
		Thread.sleep(1000);
		// clicking on the submit button
		driver.findElement(By.cssSelector("input#submit")).click();
		Thread.sleep(3000);
		// clicking on the edit
		driver.findElement(By.xpath("(//i[@class='fa fa-pencil'])[1]")).click();
		Thread.sleep(2000);
		// entering the capacity
		driver.findElement(By.cssSelector("input#capacity")).clear();
		driver.findElement(By.cssSelector("input#capacity")).sendKeys("400");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the age to
		driver.findElement(By.cssSelector("input#age_upr_lmt")).clear();
		driver.findElement(By.cssSelector("input#age_upr_lmt")).sendKeys("9000");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the submit button
		driver.findElement(By.cssSelector("input#submit")).click();
		Thread.sleep(2000);
		driver.navigate().to("https://customer.nanohealthplan.com/master_data_dashboard");
		// driver.navigate().to("https://nhtestserver.ap-south-1.elasticbeanstalk.com/master_data_dashboard");
		Thread.sleep(1000);

	}

	@Test(priority = 19)

	public void Vaccines() throws Exception {
		Robot robot = new Robot();
		for (int i = 0; i <= 2; i++) {
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_ADD);
		}
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[23]/a")).click();
		Thread.sleep(1000);
		// clicking on the add new vaccine
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(1000);
		// entering the vaccine name
		driver.findElement(By.cssSelector("input#vaccine_master_vaccine_name")).sendKeys("Automation vaccinee2");
		Thread.sleep(1000);
		// selecting the FormMasters
		driver.findElement(By.xpath("(//span[@class='selection'])[2]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='Screening-1']")).click();
		// entering the description
		driver.findElement(By.cssSelector("textarea#vaccine_master_desc")).sendKeys("Demo Description");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// selecting the effective start date
		driver.findElement(By.cssSelector("input#vaccine_master_effctv_start_dt")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//button[text()='1']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// selecting the effective end date
		driver.findElement(By.cssSelector("input#vaccine_master_effctv_end_dt")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//div[@class='selects-container'])[2]/div[2]/input")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//span[text()='2026'])[2]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// day =30
		driver.findElement(By.xpath("(//button[text()='30'])[2]")).click();
		Thread.sleep(2000);
		// clicking on the save button
		driver.findElement(By.xpath("//input[@value='Save']")).click();
		Thread.sleep(3000);
		// edit
		driver.findElement(By.xpath("(//i[@class='fa fa-pencil'])[1]")).click();
		Thread.sleep(1000);
		// entering the vaccine name
		driver.findElement(By.cssSelector("input#vaccine_master_vaccine_name")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the vaccine name
		driver.findElement(By.cssSelector("input#vaccine_master_vaccine_name")).sendKeys("Automation vaccine2");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the save button
		driver.findElement(By.xpath("//input[@value='Save']")).click();
		Thread.sleep(3000);
		// searching with the vaccine name
		driver.findElement(By.xpath("//span[@class='selection']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Automation vaccine2']")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(1000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(1000);
		driver.navigate().to("https://customer.nanohealthplan.com/master_data_dashboard");
		// driver.navigate().to("https://nhtestserver.ap-south-1.elasticbeanstalk.com/master_data_dashboard");
		Thread.sleep(1000);

	}

	@Test(priority = 20)

	public void Medicinetypes() throws Exception {
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[24]/a")).click();
		Thread.sleep(1000);
		// clicking on the add new vaccine +
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(1000);
		// entering the medicine name
		driver.findElement(By.cssSelector("input#medicine_type_master_medicine_type_name"))
				.sendKeys("Automation medicine typee1");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// selecting the start date
		driver.findElement(By.cssSelector("input#medicine_type_master_effctv_dt")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// 18
		driver.findElement(By.xpath("//button[text()='1']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// selecting the end date
		driver.findElement(By.cssSelector("input#medicine_type_master_trmntn_dt")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//div[@class='selects-container'])[2]/div[2]/input")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// 2026
		driver.findElement(By.xpath("/html/body/ul[3]/li[14]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// apr 1
		driver.findElement(By.xpath("(//button[text()='1'])[2]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// sending the medicine image
		driver.findElement(By.cssSelector("input#icon_img_url")).sendKeys("C:\\Users\\Lenovo\\Downloads\\medicine.jpg");
		Thread.sleep(1000);
		// clicking on the save button
		driver.findElement(By.xpath("//input[@value='Save']")).click();
		Thread.sleep(3000);
		// edit
		driver.findElement(By.xpath("(//i[@class='fa fa-pencil'])[1]")).click();
		Thread.sleep(1000);
		// entering the medicine name
		driver.findElement(By.cssSelector("input#medicine_type_master_medicine_type_name")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the medicine name
		driver.findElement(By.cssSelector("input#medicine_type_master_medicine_type_name"))
				.sendKeys("Automation medicine type1");
		Thread.sleep(1000);
		// clicking on the save button
		driver.findElement(By.xpath("//input[@value='Save']")).click();
		Thread.sleep(3000);
		// searching with the medicine types
		driver.findElement(By.xpath("//span[@class='selection']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Automation medicine type1']")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(1000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(1000);
		driver.navigate().to("https://customer.nanohealthplan.com/master_data_dashboard");
		// driver.navigate().to("https://nhtestserver.ap-south-1.elasticbeanstalk.com/master_data_dashboard");
		Thread.sleep(1000);

	}

	@Test(priority = 21)

	public void Devicemanagement() throws Exception {
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[25]/a")).click();
		Thread.sleep(1000);
		// clicking on the device type details
		driver.findElement(By.xpath("//a[text()='Device Type Details']")).click();
		Thread.sleep(1000);
		// clicking on the plus icon
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(1000);
		// device type
		driver.findElement(By.cssSelector("input#device_type_master_device_type")).sendKeys("Automation device typee1");
		// description
		driver.findElement(By.cssSelector("input#device_type_master_desc"))
				.sendKeys("Automation device type description");
		Thread.sleep(1000);
		// save
		driver.findElement(By.xpath("(//input[@name='commit'])[2]")).click();
		Thread.sleep(1000);
		// edit
		driver.findElement(By.xpath("(//i[@class='fa fa-pencil'])[1]")).click();
		Thread.sleep(1000);
		// device type
		driver.findElement(By.cssSelector("input#device_type_master_device_type")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// device type
		driver.findElement(By.id("device_type_master_device_type")).sendKeys("Automation device type1");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// save
		driver.findElement(By.xpath("(//input[@name='commit'])[2]")).click();
		Thread.sleep(1000);
		// searching with the device type name
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("//li[text()='Automation device type1']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// clicking on the search
		driver.findElement(By.xpath("(//input[@name='commit'])[1]")).click();
		Thread.sleep(2000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);

		// clicking on the device details
		driver.findElement(By.xpath("//a[text()='Device Details']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(1000);
		// selecting the device type
		driver.findElement(By.xpath(
				"/html/body/main/div/div[3]/div/div/div[2]/div/div[2]/form/div[1]/div[1]/div/div/span/span[1]/span"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Automation device type1']")).click();
		// entering the device id
		driver.findElement(By.cssSelector("input#device_master_device_id")).sendKeys("109376");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the device name
		driver.findElement(By.cssSelector("input#device_master_device_name")).sendKeys("Automation testdevice1");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the UUID
		driver.findElement(By.cssSelector("input#device_master_uuid")).sendKeys("UUID0012");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the major
		driver.findElement(By.cssSelector("input#device_master_major")).sendKeys("demo maojor");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the minor
		driver.findElement(By.cssSelector("input#device_master_minor")).sendKeys("demo minor");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the rent p.day
		driver.findElement(By.cssSelector("input#device_master_rent_per_day")).sendKeys("1000");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the sale price
		driver.findElement(By.cssSelector("input#device_master_sale_price")).sendKeys("60000");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the save button
		driver.findElement(By.xpath("//input[@value='Save']")).click();
		Thread.sleep(3000);
		// edit
		driver.findElement(By.xpath("(//i[@class='fa fa-pencil'])[1]")).click();
		Thread.sleep(1000);
		// entering the rent p.day
		driver.findElement(By.cssSelector("input#device_master_rent_per_day")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the rent p.day
		driver.findElement(By.cssSelector("input#device_master_rent_per_day")).sendKeys("2000");
		Thread.sleep(1000);
		// clicking on the save button
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div/div[2]/div/div[2]/form/div[4]/input[1]"))
				.click();
		Thread.sleep(3000);
		// searching with the device type
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Automation device type']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// clicking on the search
		driver.findElement(By.xpath("(//input[@name='commit'])[1]")).click();
		Thread.sleep(2000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);
		// searching with the device ID
		driver.findElement(By.xpath("(//span[@class='selection'])[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='109376']")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(1000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(1000);
		// searching with the device avaible
		driver.findElement(By.xpath("(//span[@class='selection'])[3]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Available Only']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// search
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(1000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(1000);
		driver.navigate().to("https://customer.nanohealthplan.com/master_data_dashboard");
		// driver.navigate().to("https://nhtestserver.ap-south-1.elasticbeanstalk.com/master_data_dashboard");
		Thread.sleep(1000);

	}

	@Test(priority = 22)

	public void Personalizedfeeds() throws Exception {
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[26]/a")).click();
		Thread.sleep(1000);
		// clicking on the add new personalized feeds
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(1000);
		// entering the title
		driver.findElement(By.cssSelector("input#personalized_feed_title")).sendKeys("Automation bloodpressur1");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// selecting the disease
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='Hypertension (BP)']")).click();
		Thread.sleep(1000);
		// entering the description
		driver.findElement(By.cssSelector("textarea#personalized_feed_feed_desc")).sendKeys(
				"High blood pressure is a common condition that affects the body's arteries. It's also called hypertension. If you have high blood pressure, the force of the blood pushing against the artery walls is consistently too high. The heart has to work harder to pump blood.\r\n"
						+ "\r\n"
						+ "Blood pressure is measured in millimeters of mercury (mm Hg). In general, hypertension is a blood pressure reading of 130/80 mm Hg or higher.\r\n"
						+ "\r\n"
						+ "The American College of Cardiology and the American Heart Association divide blood pressure into four general categories. Ideal blood pressure is categorized as normal.)\r\n"
						+ "\r\n" + "Normal blood pressure. Blood pressure is 120/80 mm Hg or lower.\r\n"
						+ "Elevated blood pressure. The top number ranges from 120 to 129 mm Hg and the bottom number is below, not above, 80 mm Hg.\r\n"
						+ "Stage 1 hypertension. The top number ranges from 130 to 139 mm Hg or the bottom number is between 80 and 89 mm Hg.\r\n"
						+ "Stage 2 hypertension. The top number is 140 mm Hg or higher or the bottom number is 90 mm Hg or higher.\r\n"
						+ "Blood pressure higher than 180/120 mm Hg is considered a hypertensive emergency or crisis. Seek emergency medical help for anyone with these blood pressure numbers.\r\n"
						+ "\r\n"
						+ "Untreated, high blood pressure increases the risk of heart attack, stroke and other serious health problems. It's important to have your blood pressure checked at least every two years starting at age 18. Some people need more-frequent checks.\r\n"
						+ "\r\n"
						+ "Healthy lifestyle habits —such as not smoking, exercising and eating well — can help prevent and treat high blood pressure. Some people need medicine to treat high blood pressure.");
		Thread.sleep(2000);
		// sending the feed url - demo url
		driver.findElement(By.cssSelector("input#feed_url")).sendKeys("C:\\Users\\Lenovo\\OneDrive\\images\\feed.jpg");
		Thread.sleep(1000);
		// sending the feed img
		driver.findElement(By.cssSelector("input#image_url")).sendKeys("C:\\Users\\Lenovo\\OneDrive\\images\\feed.jpg");
		Thread.sleep(1000);
		// clicking on the save button
		driver.findElement(By.xpath("//input[@value='Save']")).click();
		Thread.sleep(2000);
		// edit
		driver.findElement(By.xpath("(//i[@class='fa fa-pencil'])[1]")).click();
		Thread.sleep(1000);
		// entering the title
		driver.findElement(By.cssSelector("input#personalized_feed_title")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the title
		driver.findElement(By.cssSelector("input#personalized_feed_title")).sendKeys("Automation bp1");
		Thread.sleep(1000);
		// clicking on the save button
		driver.findElement(By.xpath("//input[@value='Save']")).click();
		Thread.sleep(3000);
		// searching with the title
		driver.findElement(By.cssSelector("input#q_title_cont")).sendKeys("Automation bp1");
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(1000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(1000);
		driver.navigate().to("https://customer.nanohealthplan.com/master_data_dashboard");
		// driver.navigate().to("https://nhtestserver.ap-south-1.elasticbeanstalk.com/master_data_dashboard");
		Thread.sleep(2000);

	}

	@Test(priority = 23)

	public void Languages() throws Exception {
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[27]/a")).click();
		Thread.sleep(1000);
		// clicking on the add new language
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(1000);
		// entering the language
		driver.findElement(By.cssSelector("input#language_master_language")).sendKeys("Automation languagee1");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the local language
		driver.findElement(By.cssSelector("input#language_master_local_language")).sendKeys("Automation language1");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the save button
		driver.findElement(By.xpath("//input[@value='Save']")).click();
		Thread.sleep(2000);
		// edit
		driver.findElement(By.xpath("(//i[@class='fa fa-pencil'])[1]")).click();
		Thread.sleep(1000);
		// entering the language
		driver.findElement(By.cssSelector("input#language_master_language")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the language
		driver.findElement(By.cssSelector("input#language_master_language")).sendKeys("Automation language1");
		Thread.sleep(1000);
		// clicking on the save button
		driver.findElement(By.xpath("//input[@value='Save']")).click();
		Thread.sleep(3000);
		// searching with the lang.name
		driver.findElement(By.xpath("//span[@class='selection']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Automation language1']")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(1000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(1000);
		driver.navigate().to("https://customer.nanohealthplan.com/master_data_dashboard");
		// driver.navigate().to("https://nhtestserver.ap-south-1.elasticbeanstalk.com/master_data_dashboard");
		Thread.sleep(1000);
	}

	@Test(priority = 24)

	public void Specialisationmasters() throws Exception {
		Thread.sleep(1000);
		// hover the mouse on Reports
		Actions action = new Actions(driver);
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("admin-reports"))).build().perform();
		action.moveToElement(driver.findElement(By.xpath("//a[text()='Master Data']"))).build().perform();
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("room_masters"))).build().perform();
		Thread.sleep(1000);
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("specialisation_master"))).click().build().perform();
		Thread.sleep(1000);
		// clicking on the add new specialization master icon = +
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(1000);
		// entering the specialization code
		driver.findElement(By.cssSelector("input#specialisation_master_specialisation_code")).sendKeys("1234567");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the specialization description
		driver.findElement(By.cssSelector("input#specialisation_master_specialisation_desc"))
				.sendKeys("Automation spec.codee");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the specialist
		driver.findElement(By.cssSelector("input#specialisation_master_specialist")).sendKeys("Automation specialist1");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the symptoms
		driver.findElement(By.cssSelector("input#specialisation_master_symptoms")).sendKeys("abcd");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the meta title
		driver.findElement(By.cssSelector("input#specialisation_master_meta_title")).sendKeys("lmno");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the meta description
		driver.findElement(By.cssSelector("input#specialisation_master_meta_description")).sendKeys("Meta desc");
		Thread.sleep(1000);
		Robot robot3 = new Robot();
		for (int i = 0; i < 3; i++) {
			robot3.keyPress(KeyEvent.VK_CONTROL);
			robot3.keyPress(KeyEvent.VK_SUBTRACT);
			robot3.keyRelease(KeyEvent.VK_SUBTRACT);
			robot3.keyRelease(KeyEvent.VK_CONTROL);
		}
		// icon img
		driver.findElement(By.cssSelector("input#icon_img"))
				.sendKeys("C:\\Users\\Lenovo\\Downloads\\specializationmasters.jpg");
		Thread.sleep(1000);
		// icon img
		driver.findElement(By.cssSelector("input#og_image"))
				.sendKeys("C:\\Users\\Lenovo\\Downloads\\specializationmasters.jpg");
		Thread.sleep(1000);
		// clicking on the save button
		driver.findElement(By.xpath("//input[@value='Save']")).click();
		Thread.sleep(3000);
		// edit
		driver.findElement(By.xpath("(//i[@class='fa fa-pencil'])[2]")).click();
		Thread.sleep(1000);
		// entering the specialization description
		driver.findElement(By.cssSelector("input#specialisation_master_specialisation_desc")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the specialization description
		driver.findElement(By.cssSelector("input#specialisation_master_specialisation_desc"))
				.sendKeys("Automation specialization code");
		Thread.sleep(1000);
		// clicking on the save button
		driver.findElement(By.xpath("//input[@value='Save']")).click();
		Thread.sleep(3000);
		// searching with the specialist
		driver.findElement(By.xpath("//span[@class='selection']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Automation specialist1']")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(1000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(1000);
		driver.navigate().to("https://customer.nanohealthplan.com/master_data_dashboard");
		// driver.navigate().to("https://nhtestserver.ap-south-1.elasticbeanstalk.com/master_data_dashboard");
		Thread.sleep(1000);
	}

	@Test(priority = 25)
	// change the phone & location
	public void Healthcoach() throws Exception {
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[8]/a")).click();
		Thread.sleep(1000);
		// clicking on the add staff member
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(1000);
		// entering the first name
		driver.findElement(By.id("first_name")).sendKeys("Automation");
		// entering the last name
		driver.findElement(By.id("lst_name")).sendKeys("healthcoach");
		// selecting the gender
		WebElement gender = driver.findElement(By.xpath("//label[text()='M']"));
		gender.click();
		// selecting the dob
		driver.findElement(By.id("saathi_master_dob")).click();
		Thread.sleep(1000);
		// year
		driver.findElement(By.xpath("//div[@class='selects-container']/div[2]/input")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// 1971
		driver.findElement(By.xpath("/html/body/ul[1]/li[49]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// month
		driver.findElement(By.xpath("//div[@class='selects-container']/div[1]/input")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// march
		driver.findElement(By.xpath("/html/body/ul[2]/li[3]/span")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// date-1
		driver.findElement(By.xpath("//button[text()='1']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the phone number
		driver.findElement(By.id("nmbr")).sendKeys("7123812404");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// // entering the mail id
		// driver.findElement(By.id("email")).sendKeys("automationhcone@gmail.com");
		// driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the address line1
		driver.findElement(By.id("address-line1")).sendKeys("telangana");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the address line2
		driver.findElement(By.name("adrs_line2")).sendKeys("gachibowli");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the lamdmark
		driver.findElement(By.id("landmark")).sendKeys("near care hospital");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the city
		driver.findElement(By.id("city")).sendKeys("hyderabad");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the district
		driver.findElement(By.id("district")).sendKeys("hyderabad");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the pincode
		driver.findElement(By.id("pn_cd")).sendKeys("500034");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Thread.sleep(1000);
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);
		// selecting the martial status
		WebElement gndr = driver.findElement(By.xpath("//label[text()='Single']"));
		gndr.click();
		Thread.sleep(1000);
		// selecting the designation
		driver.findElement(By.xpath("(//span[@class='selection'])[6]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Technician']")).click();
		Thread.sleep(1000);
		// entering the location
		driver.findElement(By.id("imei_location")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("imei_location")).sendKeys("tehealthcoach");
		Thread.sleep(1000);
		// entering the qualification
		driver.findElement(By.id("education")).sendKeys("Ug");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the experience
		driver.findElement(By.id("saathi_master_experience")).sendKeys("Demo Exp");
		Thread.sleep(1000);
		// sending the img
		driver.findElement(By.id("saathi_master_saathi_pht_file_name"))
				.sendKeys("C:\\Users\\Lenovo\\OneDrive\\images\\healthcoach.png");
		Thread.sleep(1000);
		// entering the profile
		driver.findElement(By.id("saathi_master_description")).sendKeys("demo profile");
		Thread.sleep(2000);
		Robot robot1 = new Robot();
		for (int i = 0; i < 1; i++) {
			robot1.keyPress(KeyEvent.VK_CONTROL);
			robot1.keyPress(KeyEvent.VK_SUBTRACT);
			robot1.keyRelease(KeyEvent.VK_SUBTRACT);
			robot1.keyPress(KeyEvent.VK_CONTROL);
			Thread.sleep(1000);
		}
		// selecting the demand program
		driver.findElement(By.xpath(
				"/html/body/main/div/div[3]/div/div/div[2]/div/div[2]/form/div/div[13]/div[2]/span/span[1]/span/ul/li/input"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='NanoHealth-HYD']")).click();
		Thread.sleep(1000);
		// clicking on the checkbox
		for (int i = 0; i <= 1; i++) {
			WebElement active = driver.findElement(By.xpath("(//label[text()='Active'])[2]"));
			active.click();
			Thread.sleep(1000);
		}
		// entering the location
		driver.findElement(By.id("imei_location")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("imei_location")).sendKeys("aute");
		Thread.sleep(1000);
		// driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div/div[2]/div/div[2]/form/div/div[13]/div[2]/span/span[1]/span/ul/li/input")).sendKeys(Keys.DOWN);
		// sdriver.findElement(By.xpath("/html/body/main/div/div[3]/div/div/div[2]/div/div[2]/form/div/div[13]/div[2]/span/span[1]/span/ul/li/input")).sendKeys(Keys.ENTER);
		// clicking on the submit
		driver.findElement(By.xpath("/html/body/main/div /div[3]/div/div/div[2]/div/div[2]/form/div/div[14]/input[1]"))
				.click();
		Thread.sleep(2000);
		// closing the alert
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div[12]/div/div[1]/span/i")).click();
		Thread.sleep(3000);
//		// clicking on the NO
//		driver.findElement(By.xpath("(//span[text()='No'])[1]")).click();
//		Thread.sleep(2000);
		driver.navigate().to("https://customer.nanohealthplan.com/staff_masters");
		Thread.sleep(1000);
		// clicking on the edit
		driver.findElement(By.xpath("(//i[@class='fa fa-pencil'])[1]")).click();
		Thread.sleep(1000);
		// entering the phone number
		driver.findElement(By.id("nmbr")).clear();
		driver.findElement(By.id("nmbr")).sendKeys("7123812398");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("email")).click();
		Thread.sleep(1000);
		// clicking on the submit
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div/div[2]/div/div[2]/form/div/div[14]/input[1]"))
				.click();
		Thread.sleep(2000);
		driver.navigate().to("https://customer.nanohealthplan.com/master_data_dashboard");
		Thread.sleep(1000);

	}

	@BeforeClass
	public void beforeClass() throws Exception {
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "\\driver\\chromedriver120.exe");
		ChromeOptions co = new ChromeOptions();
		co.addArguments("--remote-allow-origins=*");
		driver = new ChromeDriver(co);
		driver.get("https://customer.nanohealthplan.com/users/sign_in");
		// driver.get("https://nhtestserver.ap-south-1.elasticbeanstalk.com/users/sign_in");

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("user_login")).sendKeys("sunilcm@gmail.com");
		driver.findElement(By.id("user_password")).sendKeys("Demo@1234");
		driver.findElement(By.name("commit")).click();
		Thread.sleep(1000);
		// selecting Role clicking on Clinic manager Role
		driver.findElement(By.xpath("//*[@id=\"account-selection\"]/div/div[2]/a[9]/div/div/div/div[2]")).click();
		Thread.sleep(1000);
//		Robot robot = new Robot();
//		robot.keyPress(KeyEvent.VK_WINDOWS);
//		robot.keyPress(KeyEvent.VK_ALT);
//		robot.keyPress(KeyEvent.VK_R);
//		robot.keyRelease(KeyEvent.VK_WINDOWS);
//		robot.keyRelease(KeyEvent.VK_ALT);
//		robot.keyRelease(KeyEvent.VK_R);
	}

	@AfterClass(enabled = false)
	public void afterClass(){
		 
	}

}
