package Adding_Patients;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
//change details to run
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.htmlunit.HtmlUnitDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Add_Patients {
	WebDriver driver;
	SoftAssert sa = new SoftAssert();

	@Test(priority = 0)
	public void AddingFamMember() throws Exception {
		Thread.sleep(2000);
		driver.findElement(By.id("frst_nm")).sendKeys("Demomrfam" + Keys.ENTER);
		Thread.sleep(2000);
		// clicking on the name
		driver.findElement(By.xpath("//a[text()='Demo Mrfam']")).click();
		Thread.sleep(2000);
		// close for pending amount
		if (driver.findElement(By.xpath("/html/body/main/div/div[2]/div[21]/div/div[1]/span/i")).isDisplayed()) {
			driver.findElement(By.xpath("/html/body/main/div/div[2]/div[21]/div/div[1]/span/i")).click();
			Thread.sleep(1000);
			driver.findElement(By.id("admin-billing-tab")).click();
			// clicking on the delete
			driver.findElement(By.xpath("/html/body/header/div[1]/nav[2]/div/ul/li[7]/a/i")).click();
			Thread.sleep(1000);
		} else {
			// clicking on the delete
			driver.findElement(By.xpath("/html/body/header/div[1]/nav[2]/div/ul/li[7]/a/i")).click();
			Thread.sleep(1000);
		}

		/*
		 * else if(driver.findElement(By.id("admin-billing-tab")).isDisplayed()) {
		 * driver.findElement(By.id("admin-billing-tab")).click(); }
		 */

		// deleteing
		driver.findElement(By.xpath("//button[text()='Confirm!']")).click();
		Thread.sleep(1000);

		// ADDING FAMILY MEMBER FOR A NEW PATIENT//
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
		driver.findElement(By.id("lst_name")).sendKeys("Mrfam");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		// selecting the age
//		driver.findElement(By.id("patient_master_dob")).click();
//		Thread.sleep(1000);
//		// year
//		driver.findElement(By.xpath("//div[@class='selects-container']/div[2]/input")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		driver.findElement(By.xpath("(//span[text()='1999'])[2]")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		// month
//		driver.findElement(By.xpath("//div[@class='selects-container']/div[1]/input")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		driver.findElement(By.xpath("(//span[text()='April'])")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		// 13
//		driver.findElement(By.xpath("//button[text()='13']")).click();
//		Thread.sleep(1000);
		// entering the age
		driver.findElement(
				By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[2]/div[5]/div[1]/span/span[1]/span"))
				.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys("6");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys("Jan"); // april
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys("1999");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// country code
		driver.findElement(
				By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[3]/div[2]/span/span[1]/span/span[1]"))
				.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='+91']")).click();//
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("nmbr")).sendKeys("8790098555");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("email")).sendKeys("demofam@gmail.com");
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
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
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
//		////////////////////////////
//		// Referred by
//		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[10]/div[2]/a")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		driver.findElement(By.xpath("/html/body/main/div/form/div[3]/div/div[2]/div/div[1]/div/div[5]/div/div"))
//				.click(); // others
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		// entering the name
//		driver.findElement(By.id("other_name")).sendKeys("jay");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		// entering the note
//		driver.findElement(By.id("other_note")).sendKeys("demo notes");
//		// clicking on the submit
//		driver.findElement(By.xpath("/html/body/main/div/form/div[3]/div/div[2]/div/div[7]/span")).click();
//		// profile picture
//		driver.findElement(By.id("patient_master_patient_questnr_value_details_attributes_4_result_value"))
//				.sendKeys("C:\\Users\\Lenovo\\Pictures\\Screenshots\\Screenshot (1).png");
//		Thread.sleep(1000);
//		// id
//		driver.findElement(By.id("patient_master_patient_questnr_value_details_attributes_5_result_value"))
//				.sendKeys("C:\\Users\\Lenovo\\Pictures\\Screenshots\\Screenshot (2).png");
//		Thread.sleep(2000);
		// submit
		driver.findElement(By.id("update_submit")).click();
		Thread.sleep(3000);

		// deleting the already added family member
		driver.findElement(By.id("frst_nm")).sendKeys("kmkm" + Keys.ENTER);
		Thread.sleep(2000);
		// clicking on the name
		driver.findElement(By.xpath("(//a[text()='Km Km'])[1]")).click();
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
			driver.findElement(By.xpath("/html/body/header/div[1]/nav[2]/div/ul/li[7]/a/i")).click();
			Thread.sleep(1000);
		}
		// deleteing
		driver.findElement(By.xpath("//button[text()='Confirm!']")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("frst_nm")).sendKeys("Demomrfam" + Keys.ENTER);
		Thread.sleep(2000);
		// clicking on the name
		driver.findElement(By.xpath("//a[text()='Demo Mrfam']")).click();
		Thread.sleep(2000);

		// clicking on the add family member
		driver.findElement(By.xpath("//a[@data-tooltip='Add Family Member']/i")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the first name
		driver.findElement(By.xpath("/html/body/main/div/div[4]/div/div[2]/div/div[3]/form/div[1]/div[2]/input"))
				.sendKeys("km");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the last name
		driver.findElement(By.xpath("/html/body/main/div/div[4]/div/div[2]/div/div[3]/form/div[1]/div[3]/input"))
				.sendKeys("km");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// selecting the radio button
		// WebElement f =
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div[29]/div/div[2]/div/div[3]/form/div[2]/div[3]/label"));
		// f.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the age
		driver.findElement(By.xpath("/html/body/main/div/div[4]/div/div[2]/div/div[3]/form/div[2]/div[6]/input"))
				.sendKeys("68");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the number
		driver.findElement(By.xpath("/html/body/main/div/div[4]/div/div[2]/div/div[3]/form/div[3]/div[3]/input"))
				.sendKeys("8008117650");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the gmail
		driver.findElement(By.xpath("/html/body/main/div/div[4]/div/div[2]/div/div[3]/form/div[3]/div[4]/input"))
				.sendKeys("testfamilymember@gmail.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// selecting the relation
		driver.findElement(By.xpath("(//div[@class='col s8'])[3]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Mother']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[4]/div/div[2]/div/div[3]/form/div[3]/div[4]/input"))
				.sendKeys(Keys.PAGE_DOWN);
		Thread.sleep(1000);
		// clicking on the checkbox
		WebElement cb = driver
				.findElement(By.xpath("/html/body/main/div/div[4]/div/div[2]/div/div[3]/form/div[5]/div/div[1]/label"));
		cb.click();
		Thread.sleep(1000);
		// save
		driver.findElement(By.xpath("/html/body/main/div/div[4]/div/div[2]/div/div[3]/form/div[6]/input[1]")).click();
		Thread.sleep(5000);
//		// navigate
//		driver.navigate().to("https://customer.nanohealthplan.com/user_health_assessment/new?form_id=1");
//		Thread.sleep(2000);
	}

	@Test(priority = 1)
	public void Editrelationship() throws Exception {
		driver.navigate().refresh();
		Thread.sleep(1000);
		// mouse-hovering to the edit relationship
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("//li[@class='patient_card']/a/i"))).build().perform();
		Thread.sleep(1000);
		// clicking on the edit relationship
		driver.findElement(By.xpath("//li[@class='patient_card']/a/i")).click();
		Thread.sleep(1000);
		// clicking on the drop-down
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='Father']")).click();
		Thread.sleep(1000);
		// submit
		driver.findElement(By.xpath("(//div[@class='modal-footer'])[1]/input[1]")).click();
		Thread.sleep(2000);
//		// clicking on the edit profile
//		driver.findElement(By.xpath("(//div[@class='nav-wrapper'])[2]/ul/li[6]/a/i")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.id("nmbr")).clear();
//		Thread.sleep(1000);
//		driver.findElement(By.id("nmbr")).sendKeys("8888822222");
//		Thread.sleep(1000);
//		// submit
//		driver.findElement(By.id("update_submit")).click();
//		Thread.sleep(2000);
	}

	@Test(priority = 2)
	public void IDcopy() throws Exception {
		Thread.sleep(2000);
		driver.findElement(By.id("frst_nm")).sendKeys("Demoidcopy" + Keys.ENTER);
		Thread.sleep(2000);
		// clicking on the name
		driver.findElement(By.xpath("//a[text()='Demo Idcopy']")).click();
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
			driver.findElement(By.xpath("/html/body/header/div[1]/nav[2]/div/ul/li[7]/a/i")).click();
			Thread.sleep(1000);
		}

		/*
		 * else if(driver.findElement(By.id("admin-billing-tab")).isDisplayed()) {
		 * driver.findElement(By.id("admin-billing-tab")).click(); }
		 */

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
		driver.findElement(By.id("lst_name")).sendKeys("Idcopy");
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
		driver.findElement(By.id("nmbr")).sendKeys("8790098566");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("email")).sendKeys("demoidcopyy@gmail.com");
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
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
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
		driver.navigate().to("https://customer.nanohealthplan.com/admin/search_patients");
		// driver.navigate().to("https://nhtestserver.ap-south-1.elasticbeanstalk.com/admin/search_patients");
		Thread.sleep(2000);
		// mouse hover on the patients name
		Actions action1 = new Actions(driver);
		action1.moveToElement(driver
				.findElement(By.xpath("/html/body/main/div[1]/div[3]/div/div/div/form/table/tbody/tr[1]/td[3]/div/a")))
				.build().perform();
		Thread.sleep(1000);
		action1.moveToElement(driver.findElement(By.xpath(
				"/html/body/main/div[1]/div[3]/div/div/div/form/table/tbody/tr[1]/td[3]/div/div/div/div[2]/div[3]/img")))
				.click().build().perform();
		Thread.sleep(5000);

		// searching the id by pasting id
		driver.findElement(By.id("frst_nm")).click();
		Thread.sleep(1000);
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		Thread.sleep(2000);
		robot.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(3000);
		// clicking on the patient name
		driver.findElement(By.xpath("//a[text()='Demo Idcopy']")).click();
		Thread.sleep(3000);
		// edit profile
		driver.findElement(By.xpath("(//i[@class='fa fa-pencil'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("nmbr")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("nmbr")).sendKeys("8888833333");
		Thread.sleep(1000);
		// email
		driver.findElement(By.id("email")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("email")).sendKeys("demoidcopy@gmail.com");
		Thread.sleep(1000);
		// submit
		driver.findElement(By.id("update_submit")).click();
		Thread.sleep(3000);

	}

	// HtmlUnitDriver driver;
	@Test(enabled = false)
	public void Baby() throws InterruptedException, AWTException {
		// add patient
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("/html/body/header/nav/ul/span[1]/li[1]/div/a/img")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// driver.findElement(By.xpath("//*[@id=\"search_bar_panel\"]/span[1]/li[1]/div/a")).click();
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[3]/div[2]/span/span[1]/span"))
				.sendKeys(Keys.DOWN);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[3]/div[2]/span/span[1]/span"))
				.sendKeys(Keys.DOWN);
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[3]/div[2]/span/span[1]/span"))
				.sendKeys(Keys.DOWN);
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[3]/div[2]/span/span[1]/span"))
				.sendKeys(Keys.DOWN);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[3]/div[2]/span/span[1]/span"))
				.sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		driver.findElement(By.id("first_name")).sendKeys("Demoo");
		driver.findElement(By.id("lst_name")).sendKeys("Baby");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		WebElement m = driver.findElement(By.xpath("//label[text()='F']"));
		m.click();
		// driver.findElement(By.id("patient_master_dob")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the age
		driver.findElement(By.id("age")).sendKeys("3");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// country code
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[5]/div[2]/span/span[1]/span"))
				.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='+91']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("nmbr")).sendKeys("838546684");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("email")).sendKeys("demobaby@gmail.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("address-line1")).sendKeys("Hyderabad");
		driver.findElement(By.name("adrs_line2")).sendKeys("Hyderabad");
		driver.findElement(By.id("landmark")).sendKeys("Ameerpet");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// profession
		// driver.findElement(By.name("patient_master[profession]")).sendKeys("Student");
		// Referred by - web
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[10]/div[2]/a")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/main/div/form/div[3]/div/div[2]/div/div[1]/div/div[2]/div/div"))
				.click(); // web
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// selecting facebook from web
		driver.findElement(By.xpath("/html/body/main/div/form/div[3]/div/div[2]/div/div[6]/div/div[1]/i")).click(); // facebook
		// clicking on the submit
		driver.findElement(By.xpath("/html/body/main/div/form/div[3]/div/div[2]/div/div[7]/span")).click();
		// Insurance
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[11]/div[2]/a")).click();
		driver.findElement(By.id("policy_no")).sendKeys("12345");
		driver.findElement(By.name("id_card")).sendKeys("13");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/main/div/form/div[4]/div/div[2]/div[4]/span")).click();
		Thread.sleep(2000);
		// submit
		driver.findElement(By.id("update_submit")).click();
		Thread.sleep(3000);
		// navigate
		driver.navigate().to("https://customer.nanohealthplan.com/user_health_assessment/new?form_id=1");
		Thread.sleep(2000);
		// driver.close();
	}

	@Test(enabled = false)
	public void master() throws Exception {
		// add patient
		driver.findElement(By.xpath("/html/body/header/nav/ul/span[1]/li[1]/div/a/img")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// driver.findElement(By.xpath("//*[@id=\"search_bar_panel\"]/span[1]/li[1]/div/a")).click();
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[3]/div[2]/span/span[1]/span"))
				.sendKeys(Keys.DOWN);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[3]/div[2]/span/span[1]/span"))
				.sendKeys(Keys.DOWN);
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[3]/div[2]/span/span[1]/span"))
				.sendKeys(Keys.DOWN);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[3]/div[2]/span/span[1]/span"))
				.sendKeys(Keys.ENTER);
		// details
		driver.findElement(By.id("first_name")).sendKeys("demo");
		driver.findElement(By.id("lst_name")).sendKeys("master");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		WebElement m1 = driver.findElement(By.xpath("//label[text()='M']"));
		m1.click();
		// driver.findElement(By.id("patient_master_dob")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the age
		driver.findElement(By.id("age")).sendKeys("4");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// country code
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[5]/div[2]/span/span[1]/span"))
				.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='+91']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("nmbr")).sendKeys("8776383504");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("email")).sendKeys("demomasterboy@gmail.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("address-line1")).sendKeys("Hyderabad");
		driver.findElement(By.name("adrs_line2")).sendKeys("Hyderabad");
		driver.findElement(By.id("landmark")).sendKeys("Ameerpet");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// profession
		// driver.findElement(By.name("patient_master[profession]")).sendKeys("Student");
		// Referred by - local clinic
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[10]/div[2]/a")).click();
		driver.findElement(By.xpath("/html/body/main/div/form/div[3]/div/div[2]/div/div[1]/div/div[1]/div/div"))
				.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the referral name
		driver.findElement(By.id("referral_name")).sendKeys("Dr.Tester");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the referral clinic name
		driver.findElement(By.id("referral_clinic")).sendKeys("NH clinic");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the submit
		driver.findElement(By.xpath("/html/body/main/div/form/div[3]/div/div[2]/div/div[7]/span")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// Insurance
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[11]/div[2]/a")).click();
		driver.findElement(By.id("policy_no")).sendKeys("12345");
		driver.findElement(By.name("id_card")).sendKeys("13");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/main/div/form/div[4]/div/div[2]/div[4]/span")).click();
		Thread.sleep(3000);
		// submit
		driver.findElement(By.id("update_submit")).click();
		Thread.sleep(3000);
		// navigate
		driver.navigate().to("https://customer.nanohealthplan.com/user_health_assessment/new?form_id=1");
		Thread.sleep(2000);
	}

	@Test(enabled = false)
	public void mr() throws Exception {
		// add patient
		driver.findElement(By.xpath("/html/body/header/nav/ul/span[1]/li[1]/div/a/img")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// driver.findElement(By.xpath("//*[@id=\"search_bar_panel\"]/span[1]/li[1]/div/a")).click();
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[3]/div[2]/span/span[1]/span"))
				.sendKeys(Keys.DOWN);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[3]/div[2]/span/span[1]/span"))
				.sendKeys(Keys.ENTER);
		// details
		driver.findElement(By.id("first_name")).sendKeys("Demo");
		driver.findElement(By.id("lst_name")).sendKeys("Mister");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the age
		driver.findElement(
				By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[4]/div[5]/div[1]/span/span[1]/span"))
				.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys("1");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys("Apr"); // april
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys("1995");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// country code
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[5]/div[2]/span/span[1]/span"))
				.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='+91']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("nmbr")).sendKeys("7752591224");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("email")).sendKeys("demom0123@gmail.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("address-line1")).sendKeys("Hyderabad");
		driver.findElement(By.name("adrs_line2")).sendKeys("Hyderabad");
		driver.findElement(By.id("landmark")).sendKeys("Ameerpet");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// profession
		driver.findElement(By.name("patient_master[profession]")).sendKeys("Student");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_PAGE_DOWN);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the referred by
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[10]/div[2]/a")).click();
		// Referred by - existing patient
		driver.findElement(By.xpath("/html/body/main/div/form/div[3]/div/div[2]/div/div[1]/div/div[4]/div/div"))
				.click(); // existing patient
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20)); // entering the name
		driver.findElement(By.id("patient_data")).sendKeys("838546684");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// searching for the existing patient
		driver.findElement(By.id("search_patient_ref")).click();
		Thread.sleep(2000);
		// clicking on the submit
		try {
			driver.findElement(By.xpath("/html/body/main/div/form/div[3]/div/div[2]/div/div[7]/span")).click();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		} catch (Exception e) {
			// TODO: handle exception
		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// Insurance
		driver.findElement(By.xpath("(//a[text()='Add'])[2]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("policy_no")).sendKeys("12345");
		driver.findElement(By.name("id_card")).sendKeys("13");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/main/div/form/div[4]/div/div[2]/div[4]/span")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("update_submit")).click();
		Thread.sleep(3000);
		// navigate
		driver.navigate().to("https://customer.nanohealthplan.com/user_health_assessment/new?form_id=1");
		Thread.sleep(2000);
	}

	@Test(enabled = false)
	public void mrs() throws Exception {
		// add patient
		driver.findElement(By.xpath("/html/body/header/nav/ul/span[1]/li[1]/div/a/img")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// driver.findElement(By.xpath("//*[@id=\"search_bar_panel\"]/span[1]/li[1]/div/a")).click();
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[3]/div[2]/span/span[1]/span"))
				.sendKeys(Keys.DOWN);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[3]/div[2]/span/span[1]/span"))
				.sendKeys(Keys.DOWN);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[3]/div[2]/span/span[1]/span"))
				.sendKeys(Keys.ENTER);
		// details
		driver.findElement(By.id("first_name")).sendKeys("Demo");
		driver.findElement(By.id("lst_name")).sendKeys("Mrs");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// WebElement m = driver.findElement(By.xpath("//label[text()='F']"));
		// m.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// driver.findElement(By.id("patient_master_dob")).click();
		// Thread.sleep(1000);
		// entering the age
		driver.findElement(
				By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[4]/div[5]/div[1]/span/span[1]/span"))
				.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys("4");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys("Jun"); // april
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys("1999");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// country code
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[5]/div[2]/span/span[1]/span"))
				.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='+91']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("nmbr")).sendKeys("863512987");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("email")).sendKeys("demomr012@gmail.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("address-line1")).sendKeys("Hyderabad");
		driver.findElement(By.name("adrs_line2")).sendKeys("Hyderabad");
		driver.findElement(By.id("landmark")).sendKeys("Ameerpet");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// profession
		driver.findElement(By.name("patient_master[profession]")).sendKeys("Student");
		// Referred by - web
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[10]/div[2]/a")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/main/div/form/div[3]/div/div[2]/div/div[1]/div/div[5]/div/div"))
				.click(); // others
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the name
		driver.findElement(By.id("other_name")).sendKeys("jay");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the note
		driver.findElement(By.id("other_note")).sendKeys("demo notes");
		// clicking on the submit
		driver.findElement(By.xpath("/html/body/main/div/form/div[3]/div/div[2]/div/div[7]/span")).click();
		// Insurance
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[11]/div[2]/a")).click();
		driver.findElement(By.id("policy_no")).sendKeys("12345");
		driver.findElement(By.name("id_card")).sendKeys("13");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/main/div/form/div[4]/div/div[2]/div[4]/span")).click();
		Thread.sleep(3000); // submit
		driver.findElement(By.id("update_submit")).click();
		Thread.sleep(3000);
		// navigate
		driver.navigate().to("https://customer.nanohealthplan.com/user_health_assessment/new?form_id=1");
		Thread.sleep(2000);
	}

	@Test(enabled = false)
	public void Existingfammember() throws InterruptedException, AWTException {
		// Adding Family Member Through Existing Number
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
		driver.findElement(By.id("lst_name")).sendKeys("Mrfam");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the age
		driver.findElement(
				By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[2]/div[5]/div[1]/span/span[1]/span"))
				.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys("6");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys("Jan"); // april
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys("1999");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// country code
		driver.findElement(
				By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[3]/div[2]/span/span[1]/span/span[1]"))
				.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='+91']")).click();//
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("nmbr")).sendKeys("8790098505");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("email")).click();
		Thread.sleep(2000);
		// clicking on the click here to add as a family member
		driver.findElement(By.xpath("//span[@id='family_btn']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the number
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/div/div[3]/form/div[3]/div[3]/input"))
				.sendKeys("7766551100");
		Thread.sleep(1000);
		// selecting the relation
		driver.findElement(
				By.xpath("/html/body/main/div/div[3]/div/div[2]/div/div[3]/form/div[4]/div[2]/span/span[1]/span"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Mother']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/div/div[3]/form/div[3]/div[4]/input"))
				.sendKeys(Keys.PAGE_DOWN);
		Thread.sleep(1000);
		// clicking on the checkbox
		WebElement cb = driver.findElement(By.xpath("//*[@id=\"address-91723\"]/div[1]/label"));
		cb.click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/div/div[3]/form/div[6]/input[1]")).click();
		Thread.sleep(5000);
	}

	@BeforeClass
	public void launch() throws Exception {
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "\\driver\\chromedriver120.exe");
		ChromeOptions co = new ChromeOptions();
		co.addArguments("--remote-allow-origins=*");
		// WebDriver driver = new ChromeDriver(co);
		driver = new ChromeDriver(co);
		// HtmlUnitDriver driver = new HtmlUnitDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://customer.nanohealthplan.com/users/sign_in");
		// driver.get("https://nhtestserver.ap-south-1.elasticbeanstalk.com/users/sign_in");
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
	public void quit() {
		driver.quit();
	}
}