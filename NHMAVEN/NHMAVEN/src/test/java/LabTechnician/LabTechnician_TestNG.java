package LabTechnician;

//508
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class LabTechnician_TestNG {
	WebDriver driver;

	@Test(priority = 0)
	public void Labtechnician() throws Exception {
		Thread.sleep(1000);
		driver.findElement(By.id("frst_nm")).sendKeys("Demolabtechnician" + Keys.ENTER);
		Thread.sleep(2000); // clicking on the name
		driver.findElement(By.xpath("//a[text()='Demo Labtechnician']")).click();
		Thread.sleep(2000); // close for pending amount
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
		driver.findElement(By.id("lst_name")).sendKeys("Labtechnician");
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
		driver.findElement(By.id("nmbr")).sendKeys("8790098667");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("email")).sendKeys("demolt@gmail.com");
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
//		// social media
//		driver.findElement(By.xpath("/html/body/main/div/form/div[3]/div/div[2]/div/div[1]/div/div[2]/div/div"))
//				.click();
//		Thread.sleep(1000);
//		// google
//		driver.findElement(By.xpath("//div[@class='row referral-type social_ref_type']/div/div[2]/i")).click();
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
//		driver.findElement(By.id("nmbr")).sendKeys("8888844444");
//		Thread.sleep(1000);
//		// submit
//		driver.findElement(By.id("update_submit")).click();
//		Thread.sleep(3000);

//		// clicking on the advance
//		driver.findElement(
//				By.xpath("//div[@class='invoice_container patientLoadBalance']/a[contains(text(),'Advance: ')]"))
//				.click();
//		Thread.sleep(2000);
//		// entering amount
//		driver.findElement(By.id("load_amount")).sendKeys("1250");
//		Thread.sleep(1000);
//		WebElement other = driver.findElement(By.xpath("//label[text()='Other']"));
//		other.click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		// selecting phonepe
//		driver.findElement(By.xpath("//li[text()='PhonePe']")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		// entering other transaction id
//		driver.findElement(By.id("other_txn_id")).sendKeys("123456");
//		Thread.sleep(1000);
//		// clicking on the save
//		driver.findElement(By.xpath("//input[@id='save']")).click();
//		Thread.sleep(2000);

		// clicking on the book diagonstic appointment
		driver.findElement(By.cssSelector("div.bkng_services_prfl>div>a:nth-of-type(4)>img")).click();
		Thread.sleep(2000);
		// clicking on the drop down
		driver.findElement(By.cssSelector("span.selection")).click();
		Thread.sleep(2000);
		// thyrocare
		driver.findElement(By.xpath("//li[text()='Thyrocare']")).click();
		Thread.sleep(10000);
		// clicking on the plus
		driver.findElement(By.xpath("(//a/i[text()='add'])[1]")).click();
		Thread.sleep(3000);

		// driver.findElement(By.xpath("(//a/i[text()='add'])[1]")).click();
		// Thread.sleep(2000);
		// driver.findElement(By.xpath("(//a/i[text()='add'])[1]")).click();
		// Thread.sleep(2000); // removing last added
		// driver.findElement(By.xpath("(//a/i[text()='remove'])[3]")).click();
		// Thread.sleep(2000);
		// clicking on the checkout button
		driver.findElement(By.cssSelector("a.btn-loader.btn.checkout.btn-block")).click();
		Thread.sleep(2000);
		// selecting the type - Lab-visit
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
		// slots-selection
		// afternoon
		if (driver.findElement(By.xpath("(//div[@class='slots-container'])[1]/div[2]/div[2]/div[1]/div[1]"))
				.isDisplayed()) {
			driver.findElement(By.xpath("(//div[@class='slots-container'])[1]/div[2]/div[2]/div[1]/div[1]")).click();
			Thread.sleep(1000);
		} else {
			// 5pm - evening
			driver.findElement(By.xpath("(//div[@class='slots-container'])[1]/div[3]/div[2]/div[1]/div[1]")).click();
		}
		// clicking on the date and time - today -5pm.
		// driver.findElement(By.xpath("(//div[@class='slots-container'])[1]/div[3]/div[2]/div[1]/div[1]")).click();
		Thread.sleep(1000);

		// driver.findElement(By.xpath("(//div[@class='row
		// dates-container'])[1]/div[2]")).click(); // 09-12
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
		Thread.sleep(2000);
		// clicking on the submit
		driver.findElement(By.id("btn-loader")).click();
		Thread.sleep(3000);

		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		// clicking on the redeem r.btn
		WebElement cash = driver.findElement(By.xpath("//label[text()='Cash']"));
		cash.click();
		Thread.sleep(1000);
		// entering the amount
		driver.findElement(By.id("advance_field")).sendKeys("1250");
		Thread.sleep(2000);
		// clicking on the comment
		driver.findElement(By.id("paymentComment")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// comment
		driver.findElement(By.id("payment_cmnt")).sendKeys("test receipt comment 1");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// submit
		driver.findElement(By.xpath("(//a[text()='Ok'])[2]")).click();
		Thread.sleep(1000);
		// clicking on the submit
		driver.findElement(By.id("bookNowBtn")).click();
		Thread.sleep(2000);
		// clicking on the datewise
		driver.findElement(By.xpath("//input[@id='date_wise_btn']")).click();
		Thread.sleep(2000);
		// clicking on the service wise
		driver.findElement(By.xpath("//input[@id='service_wise_btn']")).click();
		Thread.sleep(2000);
		// // OP invoice
		// driver.findElement(By.xpath("//div[@class='card'][1]/div[1]/div[1]/div[1]/div/div[1]/a/img")).click();
		// Thread.sleep(2000);
		// Robot robot4 = new Robot();
		// robot4.keyPress(KeyEvent.VK_PAGE_DOWN);
		// Thread.sleep(2000);
		// // clicking on the receipt id
		// driver.findElement(By.xpath("//div[@class='card'][1]/div/div[5]/div[2]/div[2]/a")).click();
		// Thread.sleep(3000);
		// // clicking on the total advance
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[5]/div[3]/div[1]/strong/span/a/img"))
		// .click();
		// Thread.sleep(3000);
		// // clicking on the print
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[9]/a[1]/i")).click();
		// Thread.sleep(2000);
		Robot robot1 = new Robot();
		robot1.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
//		// clicking on the share invoice
//		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[9]/a[3]")).click();
//		Thread.sleep(2000);
//		// entering the mail
//		// driver.findElement(By.id("emails")).sendKeys("test123@gmail.com");
//		// Thread.sleep(1000);
//		// entering the phone number
//		driver.findElement(By.id("emails")).clear();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
//		driver.findElement(By.id("phone")).clear();
//		Thread.sleep(1000);
//		driver.findElement(By.id("emails")).sendKeys("sunil.kommayella@nanohealth.in");
//		Thread.sleep(1000);
//		// clicking on the submit button
//		driver.findElement(By.xpath("/html/body/main/div/div[12]/div/div[2]/form/div[2]/input")).click();
//		Thread.sleep(18000);
		// clicking on the brand logo
		driver.findElement(By.xpath("//a[@class='brand-logo']/img")).click();
		Thread.sleep(2000);
		// clickin on the labtechnician role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[8]/div/div/div/div[2]")).click();
		Thread.sleep(5000);

//		// clicking on the profile img
//		driver.findElement(By.xpath("(//div[@class='profile-img'])[1]")).click();
//		Thread.sleep(2000);
//		// signout
//		driver.findElement(By.xpath("(//i[@class='fa fa-sign-out'])[1]")).click();
//		Thread.sleep(2000);
//		// navigating
//		driver.navigate().to("https://customer.nanohealthplan.com/users/sign_in");
//		// driver.get("https://nhtestserver.ap-south-1.elasticbeanstalk.com/users/sign_in");
//
//		Thread.sleep(3000);
//		driver.findElement(By.id("user_login")).clear();
//		Thread.sleep(1000);
//		driver.findElement(By.id("user_login")).sendKeys("Lt@yourclinic.com");
//		Thread.sleep(1000);
//		driver.findElement(By.id("user_password")).clear();
//		Thread.sleep(1000);
//		driver.findElement(By.id("user_password")).sendKeys("Demo@123");
//		Thread.sleep(1000);
//		// sign in
//		driver.findElement(By.xpath("//input[@name='commit']")).click();
//		Thread.sleep(3000);

//		driver.navigate().refresh();
//		Thread.sleep(2000);

		// clicking on the first apt id
		driver.findElement(By.cssSelector("tbody>tr>td>a:nth-of-type(1)")).click();
		Thread.sleep(1000);
		// collected
		driver.findElement(By.xpath("//a[text()='Collected']")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("a#admin-dashboard")).click();
		Thread.sleep(2000);
		// clicking on the collected
		driver.findElement(By.cssSelector("ul.tabs.card>li:nth-of-type(2)>a")).click();
		Thread.sleep(2000);
		// clicking on the first appt id
		driver.findElement(By.cssSelector("tbody>tr>td>a:nth-of-type(1)")).click();
		Thread.sleep(2000);
		// delivered
		driver.findElement(By.xpath("//a[text()='Delivered']")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("a#admin-dashboard")).click();
		Thread.sleep(2000);
		// clicking on the delivered
		driver.findElement(By.cssSelector("ul.tabs.card>li:nth-of-type(3)>a")).click();
		Thread.sleep(2000);
		// clicking on the first appt id
		driver.findElement(By.cssSelector("tbody>tr>td>a:nth-of-type(1)")).click();
		Thread.sleep(2000);
		// adding new diagnostic test
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(2000);
		// drop down clicking
		driver.findElement(By.xpath("//span[@class='selection']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='Sodium']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(2000);
		// adding new diagnostic test
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(2000);
		// drop down clicking
		driver.findElement(By.xpath("//span[@class='selection']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='Chloride']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(2000);
		// deleting the test = FBS
		driver.findElement(By.xpath("//table[@id='example']/tbody/tr[2]/td[6]/a/i")).click();
		Thread.sleep(1000);
		// clicking on the yes
		driver.findElement(By.xpath("//a[text()='Yes']")).click();
		Thread.sleep(1000);
		// uploading the reports
		driver.findElement(By.xpath("//a[text()='Upload Reports']")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("files_constr")).sendKeys("C:\\Users\\Lenovo\\Downloads\\MedicalCondition (3).pdf");
		Thread.sleep(1000);
		// save
		driver.findElement(By.xpath("/html/body/main/div/div[4]/div/div[2]/form/div[2]/input")).click();
		Thread.sleep(5000);
		//////////////////////////////////////////////////////////////////////////////////////////////////////
		// adding new diagnostic test
		// driver.findElement(By.xpath("//i[text()='add']")).click();
		// Thread.sleep(2000);
		// drop down clicking
		// driver.findElement(By.xpath("//span[@class='selection']")).click();
		// Thread.sleep(1000);
		// driver.findElement(By.xpath("//li[text()='FBS']")).click();
		// Thread.sleep(1000);
		// driver.findElement(By.xpath("//input[@name='commit']")).click();
		// Thread.sleep(2000);
		//////////////////////////////////////////////////////////////////////////////////////////////////////

		// clicking on the EDIT
		driver.findElement(By.xpath("(//a[@class='btn green'])[1]")).click();
		Thread.sleep(3000);
		Robot robot33 = new Robot();
		robot33.keyPress(KeyEvent.VK_PAGE_UP);
		Thread.sleep(2000);
		// clicking on the dropdown
		driver.findElement(By.xpath("//span[@class='selection']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='Thyrocare'])[1]")).click();
		Thread.sleep(1000);

		// technology
		driver.findElement(By.xpath("(//div[@class='nested-fields'])[1]/div/div[1]/div[2]/input[2]")).sendKeys("test1");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// result
		driver.findElement(By.xpath("(//div[@class='nested-fields'])[1]/div/div[1]/div[3]/input")).sendKeys("80");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// units
		driver.findElement(By.xpath("(//div[@class='nested-fields'])[1]/div/div[1]/div[4]/input")).sendKeys("20");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// idealrange
		driver.findElement(By.xpath("(//div[@class='nested-fields'])[1]/div/div[1]/div[5]/input")).sendKeys("70-120");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

		/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
		// technology
		driver.findElement(By.xpath("(//div[@class='nested-fields'])[2]/div/div[1]/div[2]/input[2]")).sendKeys("test2");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// result
		driver.findElement(By.xpath("(//div[@class='nested-fields'])[2]/div/div[1]/div[3]/input")).sendKeys("90");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// units
		driver.findElement(By.xpath("(//div[@class='nested-fields'])[2]/div/div[1]/div[4]/input")).sendKeys("20");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// idealrange
		driver.findElement(By.xpath("(//div[@class='nested-fields'])[2]/div/div[1]/div[5]/input")).sendKeys("70-120");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

		/////////////////////////////////////////////////////////////////////////////////////////////////////
		// entering the comments for the tests
		driver.findElement(By.xpath("(//div[@class='nested-fields'])[1]/div/div[1]/div[6]/a/img[1]")).click();
		Thread.sleep(1000);
		// entering the comment
		driver.findElement(By.xpath("(//div[@class='nested-fields'])[1]/div/div[2]/div[2]/input"))
				.sendKeys("test comment one");
		Thread.sleep(1000);
		// clicking again on the icon to close
		driver.findElement(By.xpath("(//div[@class='nested-fields'])[1]/div/div[1]/div[6]/a/img[2]")).click();
		Thread.sleep(1000);

		// entering the comments for the tests
		driver.findElement(By.xpath("(//div[@class='nested-fields'])[2]/div/div[1]/div[6]/a/img[1]")).click();
		Thread.sleep(1000);
		// entering the comment
		driver.findElement(By.xpath("(//div[@class='nested-fields'])[2]/div/div[2]/div[2]/input"))
				.sendKeys("test comment two");
		Thread.sleep(1000);
		// clicking again on the icon to close
		driver.findElement(By.xpath("(//div[@class='nested-fields'])[2]/div/div[1]/div[6]/a/img[2]")).click();
		Thread.sleep(1000);
		Robot robot3 = new Robot();
		robot3.keyPress(KeyEvent.VK_PAGE_DOWN);

		////////////////////////////////////////////////////////////////////////////////////////////////////////

		driver.findElement(By.id("prescriptionComments")).sendKeys("demo test comments");
		Thread.sleep(1000);
		// submit
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(3000);
		Robot robot6 = new Robot();
		robot6.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);
		// clicking on the pdf img
		driver.findElement(By.xpath("//img[@class='responsive-img photo img']")).click();
		Thread.sleep(2000);
		Robot robot13 = new Robot();
		robot13.keyPress(KeyEvent.VK_CONTROL);
		Thread.sleep(1000);
		robot13.keyPress(KeyEvent.VK_W);
		Thread.sleep(1000);
		// clicking on the preview
		driver.findElement(By.xpath("(//a[text()='Preview'])[1]")).click();
		Thread.sleep(2000);
		// print with header & footer
		driver.findElement(By.xpath("(//a[@data-tooltip='Print With Header & Footer'])[2]/img")).click();
		Thread.sleep(5000);
		// clicking on the preview
		driver.findElement(By.xpath("(//a[text()='Preview'])[1]")).click();
		Thread.sleep(2000);
		// print without header & footer
		driver.findElement(By.xpath("(//a[@data-tooltip='Print Without Header & Footer'])[2]/img")).click();
		Thread.sleep(5000);
		// forward
		driver.findElement(By.xpath("//a[text()='Forward']")).click();
		Thread.sleep(3000);

		// clicking on the lab masters
		driver.findElement(By.id("lab_masters")).click();
		Thread.sleep(3000);
		// clicking on the tests
		driver.findElement(By.xpath("//a[text()='Tests']")).click();
		Thread.sleep(2000);
		// clicking on the drop-down
		driver.findElement(By.xpath("(//span[@class='selection'])[2]/span")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='ECG']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// search
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(2000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);

//		// clicking on the profile img
//		driver.findElement(By.xpath("(//div[@class='profile-img'])[1]")).click();
//		Thread.sleep(1000);
//		// signout
//		driver.findElement(By.xpath("(//i[@class='fa fa-sign-out'])[1]")).click();
//		Thread.sleep(1000);
//		// navigate
//		driver.navigate().to("https://customer.nanohealthplan.com/users/sign_in");
//		// driver.get("https://nhtestserver.ap-south-1.elasticbeanstalk.com/users/sign_in");
//
//		Thread.sleep(1000);
//		driver.findElement(By.id("user_login")).clear();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		driver.findElement(By.id("user_login")).sendKeys("sunilcm@gmail.com");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		driver.findElement(By.id("user_password")).clear();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		driver.findElement(By.id("user_password")).sendKeys("Demo@1234");
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("//input[@name='commit']")).click();
//		Thread.sleep(2000);

		// clicking on the brand logo
		driver.findElement(By.xpath("(//a[@class='brand-logo'])[1]")).click();
		Thread.sleep(2000);
		// clicking on the pathologist
		driver.findElement(By.xpath("(//div[@class='col s3 m2'])[3]")).click();
		Thread.sleep(2000);
		// clicking on the digitalized
		driver.findElement(By.cssSelector("ul.tabs.card>li:nth-of-type(4)>a")).click();
		Thread.sleep(2000);
		// clicking on the first apt id
		driver.findElement(By.cssSelector("tbody>tr>td>a:nth-of-type(1)")).click();
		Thread.sleep(2000);
		Robot robot7 = new Robot();
		robot7.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);
		// clicking on the EDIT
		driver.findElement(By.xpath("(//a[@class='btn green'])[1]")).click();
		Thread.sleep(5000);
//		Robot robot34 = new Robot();
//		robot34.keyPress(KeyEvent.VK_PAGE_UP);
//		Thread.sleep(3000);
//		// clicking on the dropdown
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
//		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//span[@class='selection']")))).click();
//		// driver.findElement(By.xpath("//span[@class='selection']")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("(//li[text()='Thyrocare'])[1]")).click();
//		Thread.sleep(1000);
//		Robot robot123 = new Robot();
//		robot123.keyPress(KeyEvent.VK_PAGE_DOWN);
//		Thread.sleep(1000);
		// clicking on the pdf img
		driver.findElement(By.xpath("//img[@class='responsive-img photo img']")).click();
		Thread.sleep(5000);
		Robot robot14 = new Robot();
		robot14.keyPress(KeyEvent.VK_CONTROL);
		Thread.sleep(1000);
		robot14.keyPress(KeyEvent.VK_W);
		Thread.sleep(1000);
		driver.findElement(By.id("prescriptionComments")).clear();
		Thread.sleep(1000);
		driver.findElement(By.id("prescriptionComments")).sendKeys("Updated from the pathologist role comments");
		Thread.sleep(1000);
		// submit
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(3000);
		Robot robot35 = new Robot();
		robot35.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);
		// clicking on the preview
		driver.findElement(By.xpath("(//a[text()='Preview'])[1]")).click();
		Thread.sleep(2000);
		// print with header & footer
		driver.findElement(By.xpath("(//a[@data-tooltip='Print With Header & Footer'])[2]/img")).click();
		Thread.sleep(5000);
		// clicking on the preview
		driver.findElement(By.xpath("(//a[text()='Preview'])[1]")).click();
		Thread.sleep(2000);
		// print without header & footer
		driver.findElement(By.xpath("(//a[@data-tooltip='Print Without Header & Footer'])[2]/img")).click();
		Thread.sleep(5000);

		// clicking on the pdf img
		driver.findElement(By.xpath("//img[@class='responsive-img photo img']")).click();
		Thread.sleep(2000);
		Robot robot15 = new Robot();
		robot15.keyPress(KeyEvent.VK_CONTROL);
		Thread.sleep(1000);
		robot15.keyPress(KeyEvent.VK_W);
		Thread.sleep(1000);

		// clicking on the approve
		driver.findElement(By.xpath("//a[text()='Approve']")).click();
		Thread.sleep(3000);
		// clicking on the logo
		driver.findElement(By.xpath("//a[@class='brand-logo']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//div[@class='col s3 m2'])[9]")).click();
		Thread.sleep(2000);
		Actions action = new Actions(driver);
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("admin-apmnts"))).build().perform();
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("admin-diagnostics"))).click().build().perform();
		Thread.sleep(1000);
		// approved status
		driver.findElement(By.xpath("(//li[@class='tab col s2'])[4]")).click();
		Thread.sleep(2000);
		// clicking on the appointment id
		driver.findElement(By.cssSelector("tbody>tr>td>a:nth-of-type(1)")).click();
		Thread.sleep(2000);
		// print with header & footer
		driver.findElement(By.xpath("(//a[@data-tooltip='Print With Header & Footer'])[1]/img")).click();
		Thread.sleep(5000);
		// print without header & footer
		driver.findElement(By.xpath("(//a[@data-tooltip='Print Without Header & Footer'])[1]/img")).click();
		Thread.sleep(5000);
		// clicking on the complete
		driver.findElement(By.xpath("(//a[text()='Complete'])[1]")).click();
		Thread.sleep(5000);
		// yes
		driver.findElement(By.xpath("(//a[text()='Yes'])[1]")).click();
		Thread.sleep(10000);
		// clicking on the complete status
		driver.findElement(By.xpath("(//li[@class='tab col s2'])[5]")).click();
		Thread.sleep(8000);
		// clicking on the appointment id
		driver.findElement(By.cssSelector("tbody>tr>td>a:nth-of-type(1)")).click();
		Thread.sleep(2000);
		// clicking on the proforma invoice
		driver.findElement(By.xpath("(//a[@class='right tooltipped service_wise_pdf'])[1]/img")).click();
		Thread.sleep(2000);
		// print with header & footer
		driver.findElement(By.xpath("(//a[@data-tooltip='Print With Header & Footer'])[1]/img")).click();
		Thread.sleep(2000);
		// print without header & footer
		driver.findElement(By.xpath("(//a[@data-tooltip='Print Without Header & Footer'])[1]/img")).click();
		Thread.sleep(2000);
//		// clicking on the complete status
//		WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(30));
//		wait2.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("(//li[@class='tab col s2'])[5]"))))
//				.click();
//		Thread.sleep(3000);
//		// clicking on the appointment id
//		driver.findElement(By.cssSelector("tbody>tr>td>a:nth-of-type(1)")).click();
//		Thread.sleep(2000);
//		// print with header & footer
//		driver.findElement(By.xpath("(//a[@data-tooltip='Print With Header & Footer'])[1]/img")).click();
//		Thread.sleep(2000);
//		// print without header & footer
//		driver.findElement(By.xpath("(//a[@data-tooltip='Print Without Header & Footer'])[1]/img")).click();
//		Thread.sleep(3000);
		// clicking on the close popup
		driver.findElement(By.xpath("(//div[@id='modalApmntShow'])[1]/div/div[1]/span/i")).click();
		Thread.sleep(3000);
//		// clicking on the profile img
//		driver.findElement(By.xpath("(//div[@class='profile-img'])[1]")).click();
//		Thread.sleep(2000);
//		// signout
//		driver.findElement(By.xpath("(//i[@class='fa fa-sign-out'])[1]")).click();
//		Thread.sleep(2000);
		// clicking on the brand logo
		driver.findElement(By.xpath("//a[@class='brand-logo']/img")).click();
		Thread.sleep(2000);
		// clickin on the labtechnician role
		driver.findElement(By.xpath("(//div[@class='col s3 m2'])[8]")).click();
		Thread.sleep(2000);

		// navigating
		// driver.navigate().to("https://customer.nanohealthplan.com/users/sign_in");
		// driver.get("https://nhtestserver.ap-south-1.elasticbeanstalk.com/users/sign_in");

		Thread.sleep(2000);
//		driver.findElement(By.id("user_login")).clear();
//		Thread.sleep(1000);
//		driver.findElement(By.id("user_login")).sendKeys("Lt@yourclinic.com");
//		Thread.sleep(1000);
//		driver.findElement(By.id("user_password")).clear();
//		Thread.sleep(1000);
//		driver.findElement(By.id("user_password")).sendKeys("Demo@123");
//		Thread.sleep(1000);
//		// sign in
//		driver.findElement(By.xpath("//input[@name='commit']")).click();
//		Thread.sleep(2000);
	}

	@Test(priority = 1)
	public void Managereports() throws Exception {
		Thread.sleep(1000);
		driver.findElement(By.id("admin-dashboard")).click();
		Thread.sleep(2000);
		// clicking on the manage reports
		driver.findElement(By.id("labTechOrders")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("q_appointment_id_cont")).sendKeys("854296");
		Thread.sleep(2000);
		driver.findElement(By.name("commit")).click();
		Thread.sleep(2000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(5000);
		// searching through name
		driver.findElement(By.id("q_patient_master_frst_nm_or_patient_master_lst_nm_cont")).sendKeys("test");
		Thread.sleep(3000);
		driver.findElement(By.name("commit")).click();
		Thread.sleep(2000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(5000);
		// searching through appointment status
		driver.findElement(By.id("q_apmnt_status_cont")).sendKeys("confirmed");
		Thread.sleep(2000);
		driver.findElement(By.name("commit")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(5000);
		// status
		driver.findElement(By.id("q_apmnt_status_cont")).sendKeys("completed");
		Thread.sleep(3000);
		driver.findElement(By.name("commit")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(5000);

//		driver.findElement(By.xpath("//a[text()='Collected']")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("//a[text()='Delivered']")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.xpath("//a[text()='Digitalized']")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.xpath("//a[text()='Approved']")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.xpath("//a[text()='Completed']")).click();
//		Thread.sleep(3000);
	}

//	@Test(priority = 2)
//	public void Inventory() throws Exception {
//		driver.findElement(By.xpath("//a[text()='Inventory']")).click();
//		Thread.sleep(2000);
//		
//	}

	@BeforeClass
	public void Login() throws Exception {
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "\\driver\\chromedriver120.exe");
		ChromeOptions co = new ChromeOptions();
		co.addArguments("--remote-allow-origins=*");
		driver = new ChromeDriver(co);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		co.setPageLoadStrategy(PageLoadStrategy.NONE);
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
		// Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[9]/div/div/div/div[2]")).click();
		Thread.sleep(1000);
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
