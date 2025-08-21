package Bookings;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class IPNurse {
	WebDriver driver;

	@Test
	public void patientregistration() throws Exception {
		Thread.sleep(2000);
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
		driver.findElement(By.xpath("//input[@id='first_name' and contains(@placeholder, 'First Name')]"))
				.sendKeys("Demo");
		driver.findElement(By.id("lst_name")).sendKeys("suniltestt");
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
		driver.findElement(By.id("nmbr")).sendKeys("7754491234");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("email")).sendKeys("demom012345@gmail.com");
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
		Thread.sleep(2000);

		// clicking on the ipprocedures
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("//div[@class='upld_dropdown_ip']"))).build().perform();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		action.moveToElement(driver.findElement(By.xpath("(//div[@class='upld_dropdown_ip']/div/a)[1]"))).click()
				.build().perform();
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
		driver.findElement(By.xpath("(//li[text()='Dr. sn eha'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// selecting the surgery
		WebElement mgnt = driver.findElement(By.xpath("//label[text()=' Surgery']"));
		mgnt.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//span[@class='selection'])[7]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='NH_IP Ward']")).click();
		Thread.sleep(2000);
		// submit
		driver.findElement(By.id("update_submit")).click();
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
		driver.findElement(By.xpath("//button[text()='28']")).click();
		Thread.sleep(1000);
		// admission time
		driver.findElement(By.name("in_patient_detail[admission_time]")).click();
		Thread.sleep(1000);
		// 11
		driver.findElement(By.xpath("(//div[@class='timepicker-dial timepicker-hours'])[2]/div[11]")).click();
		// Thread.sleep(1000);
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
		driver.findElement(By.xpath("(//button[text()='30'])[1]")).click();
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
		Robot robot3 = new Robot();
		robot3.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		// radio - cash
		WebElement cash = driver.findElement(By.xpath("//label[text()='Cash']"));
		cash.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the amount
		driver.findElement(By.id("advance_field")).sendKeys("7000");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// receipt comments icon
		driver.findElement(
				By.xpath("/html/body/main/div[1]/div[2]/div/div/div/form/div[6]/div[2]/div[4]/span[3]/span[1]/i"))
				.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("payment_cmnt")).sendKeys("test payment comment");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/main/div[1]/div[2]/div/div/div/div[4]/div/div[3]/div/a")).click();
		Thread.sleep(1000);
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
		driver.findElement(By.id("phone")).sendKeys("8790098500");
		Thread.sleep(2000);
		// submit
		driver.findElement(By.xpath("/html/body/main/div/div[12]/div/div[2]/form/div[2]/input")).click();
		Thread.sleep(10000);
		WebElement pp = driver.findElement(By.xpath("//a[text()='Demo Suniltestt']"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", pp);
		Thread.sleep(2000);
		// assign room
		driver.findElement(By.xpath("//div[@class='bkng_services_prfl']/div/a[7]")).click();
		Thread.sleep(2000);
		// selecting the room
		driver.findElement(By.xpath("//li[text()='108']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='108B']")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("in_patient_detail_admitted_days")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("in_patient_detail_admitted_days")).sendKeys("2");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the total price
		driver.findElement(By.id("total_price")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// assign
		driver.findElement(
				By.xpath("/html/body/main/div/div[2]/div[24]/div/div[2]/div/div/div[3]/form/div/div[9]/input")).click();
		Thread.sleep(3000);
		// mouse - hovering to the assign room
		Actions action1 = new Actions(driver);
		action1.moveToElement(driver.findElement(By.xpath("//div[@class='bkng_services_prfl']/div/a[7]"))).build()
				.perform();
		Thread.sleep(2000);
		// hover the mouse on Appointments
		Actions action3 = new Actions(driver);
		Thread.sleep(1000);
		action3.moveToElement(driver.findElement(By.id("admin-apmnts"))).build().perform();
		Thread.sleep(1000);
		action3.moveToElement(driver.findElement(By.id("admin-rooms"))).click().build().perform();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='Single Room']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//span[@class='selection'])[2]")).click();
		driver.findElement(By.xpath("//li[text()='108']")).click();
		Thread.sleep(2000);
		// search
		driver.findElement(
				By.xpath("/html/body/main/div/div[2]/div/div[1]/div/div/form/div/div/div[3]/div/div[1]/div/input"))
				.click();
		Thread.sleep(2000);
		Robot robot5 = new Robot();
		robot5.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);
		robot5.keyPress(KeyEvent.VK_PAGE_UP);
		Thread.sleep(2000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);
		// clicking on the logo
		driver.findElement(By.xpath("//a[@class='brand-logo']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//div[@class='row role-block'])[8]")).click();
		Thread.sleep(5000);
		// closing the alert
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[1]/span/a/i")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Demo Suniltest']")).click();
		Thread.sleep(2000);
		Actions form = new Actions(driver);
		form.moveToElement(driver.findElement(By.xpath("(//div[@class='upld_dropdown'])[2]/a/img"))).build().perform();
		Thread.sleep(1000);
		form.moveToElement(driver.findElement(By.xpath("//a[text()='ER Initial assessment-By Nurse Adult']"))).build()
				.perform();
		Thread.sleep(1000);
		form.moveToElement(driver.findElement(
				By.xpath("//a[text()='ER Initial assessment-By Nurse Adult']//following-sibling::div/a[1]"))).click()
				.build().perform();
		Thread.sleep(2000);
		WebElement walking = driver.findElement(By.xpath("//label[text()='Walking']"));
		walking.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// f2f
		WebElement f2f = driver.findElement(By.xpath("//label[text()='F2F']"));
		f2f.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//div[@class='row square-box'])[3]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='All']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// languages
		driver.findElement(By.id("patient_master_patient_questnr_value_details_attributes_3_result_value"))
				.sendKeys("English,telugu,hindi");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// temp
		driver.findElement(By.id("patient_master_patient_questnr_value_details_attributes_4_result_value"))
				.sendKeys("103");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// height
		driver.findElement(By.id("Cms_")).sendKeys("170");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// rbs
		driver.findElement(By.id("patient_master_patient_questnr_value_details_attributes_5_result_value"))
				.sendKeys("50");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// father
		WebElement father = driver.findElement(By.xpath("//label[text()='Father']"));
		father.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// pulse
		driver.findElement(By.id("patient_master_patient_questnr_value_details_attributes_7_result_value"))
				.sendKeys("100");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// weight
		driver.findElement(By.id("weight_pnds")).sendKeys("70");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		WebElement painscore = driver.findElement(By.xpath("//label[text()='1']"));
		painscore.click();
		Thread.sleep(1000);
		// submit
		driver.findElement(By.id("update_submit")).click();
		Thread.sleep(2000);
		// add vitals
		Actions vitals = new Actions(driver);
		vitals.moveToElement(driver.findElement(By.xpath("(//div[@class='upld_dropdown'])[2]/a/img"))).build()
				.perform();
		Thread.sleep(1000);
		vitals.moveToElement(driver.findElement(By.xpath("//a[text()='IP Vitals']"))).build().perform();
		Thread.sleep(1000);
		vitals.moveToElement(driver.findElement(By.xpath("//a[text()='IP Vitals']//following-sibling::div/a[1]")))
				.click().build().perform();
		Thread.sleep(2000);
		// feet
		driver.findElement(By.id("patient_master_patient_questnr_value_details_attributes_0_result_value"))
				.sendKeys("6");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// weight
		driver.findElement(By.id("weight_pnds")).sendKeys("70");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// hip
		driver.findElement(By.id("patient_master_patient_questnr_value_details_attributes_2_result_value"))
				.sendKeys("32");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// pulse
		driver.findElement(By.id("patient_master_patient_questnr_value_details_attributes_3_result_value"))
				.sendKeys("100");
		Thread.sleep(1000);
		// submit
		driver.findElement(By.id("update_submit")).click();
		Thread.sleep(2000);
		Robot robot13 = new Robot();
		robot13.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		driver.findElement(By.id("patientHistoryBtn")).click();
		Thread.sleep(1000);
		// ip vitals
		driver.findElement(By.xpath("//span[text()='IP Vitals']")).click();
		Thread.sleep(1000);
		// download
		driver.findElement(By.xpath("(//a[@class='right tooltipped'])[2]/img")).click();
		Thread.sleep(1000);
		// ip vitals
		driver.findElement(By.xpath("//span[text()='IP Vitals']")).click();
		Thread.sleep(1000);
		// download
		driver.findElement(
				By.xpath("/html/body/main/div/div[2]/div[30]/div[2]/div[2]/div/ul/li[1]/div[2]/div[5]/a/img")).click();
		Thread.sleep(1000);
		// er initial assessment form
		driver.findElement(By.xpath("//span[text()='ER Initial assessment-By Nurse Adult']")).click();
		Thread.sleep(1000);
		// download
		driver.findElement(By.xpath("(//a[@class='right tooltipped'])[3]/img")).click();
		Thread.sleep(1000);
		// er initial assessment form
		driver.findElement(By.xpath("//span[text()='ER Initial assessment-By Nurse Adult']")).click();
		Thread.sleep(1000);
		// download
		driver.findElement(
				By.xpath("/html/body/main/div/div[2]/div[30]/div[2]/div[2]/div/ul/li[2]/div[2]/div[12]/a/img")).click();
		Thread.sleep(3000);
		Robot robot14 = new Robot();
		robot14.keyPress(KeyEvent.VK_PAGE_UP);
		Thread.sleep(1000);
		driver.navigate().refresh();
		// add medicine
		driver.findElement(By.xpath("(//div[@class='heading-bar'])[1]/a/img")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//div[@class='input-field'])[1]/input[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//div[@class='input-field'])[1]/input[1]")).sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@class='mrng numeric autocmplt']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Robot robot15 = new Robot();
		for (int i = 0; i <= 2; i++) {
			robot15.keyPress(KeyEvent.VK_DOWN);
		}
		robot15.keyPress(KeyEvent.VK_ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// frequency
		driver.findElement(By.xpath("//input[@class='frequency']")).sendKeys("D");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Robot robot16 = new Robot();
		robot16.keyPress(KeyEvent.VK_DOWN);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		robot16.keyPress(KeyEvent.VK_ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// duration
		driver.findElement(By.id("patient_prescription_header_patient_prescription_lines_attributes_0_end_duration"))
				.sendKeys("20");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// notes
		driver.findElement(By.xpath("//a[@class='show_note']/img")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//input[@class='medication_notes'])[1]")).sendKeys("test notes");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// notes closing
		driver.findElement(By.xpath("//a[@class='show_note']/img[2]")).click();
		Thread.sleep(2000);
		////////////////////////////////////////////////////////////////////////
		// another medicine
		driver.findElement(By.xpath("(//i[text()='add'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//div[@class='col s12 m12 l3'])[5]/div/input[1]"));
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//div[@class='col s12 m12 l3'])[5]/div/input[1]")).sendKeys("Dola");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='DOLAMIDE ']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@class='mrng numeric autocmplt'])[2]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Robot robot161 = new Robot();
		for (int i = 0; i <= 2; i++) {
			robot161.keyPress(KeyEvent.VK_DOWN);
		}
		robot161.keyPress(KeyEvent.VK_ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// frequency
		driver.findElement(By.xpath("(//input[@class='frequency'])[2]")).sendKeys("A");
		Robot robot17 = new Robot();
		robot17.keyPress(KeyEvent.VK_DOWN);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		robot17.keyPress(KeyEvent.VK_ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// duration
		driver.findElement(By.xpath("(//div[@class='col s4 m12 l1'])[4]/div/input[1]")).sendKeys("10");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//
		driver.findElement(By.xpath("(//span[@class='selection'])[6]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='Weeks']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// notes
		driver.findElement(By.xpath("(//a[@class='show_note'])[2]/img[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//input[@class='medication_notes'])[2]")).sendKeys("test notes2");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// notes closing
		driver.findElement(By.xpath("(//a[@class='show_note'])[2]/img[2]")).click();
		Thread.sleep(1000);
		// removing
		driver.findElement(By.xpath("(//i[@class='fa fa-times-circle'])[3]")).click();
		Thread.sleep(1000);
		// add and request
		driver.findElement(By.xpath("//input[@name='request']")).click();
		Thread.sleep(2000);
		// clicking on the profile img
		driver.findElement(By.xpath("(//div[@class='profile-img'])[1]/img")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//i[@class='fa fa-sign-out'])[1]")).click();
		Thread.sleep(1000);
		driver.navigate().to("https://customer.nanohealthplan.com/users/sign_in");
		Thread.sleep(1000);
		driver.findElement(By.id("user_login")).sendKeys("dr@yourclinic.com");
		Thread.sleep(2000);
		driver.findElement(By.id("user_password")).sendKeys("Demo@123");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@value='Sign In']")).click();
		Thread.sleep(2000);
		// mouse-hover on the ip patients
		Actions action13 = new Actions(driver);
		action13.moveToElement(driver.findElement(By.id("doctor-iplist"))).build().perform();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		action.moveToElement(driver.findElement(By.xpath("(//li[@id='doctor-ip-hospital'])[2]/a"))).click().build()
				.perform();
		Thread.sleep(2000);
		// clicking on the patient name
		// driver.findElement(By.xpath("//a[text()='Demo Suniltest']")).click();
		// Thread.sleep(2000);
		Actions action2 = new Actions(driver);
		action2.moveToElement(driver.findElement(By.xpath("(//div[@class='upld_dropdown'])[4]"))).build().perform();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		action2.moveToElement(driver.findElement(By.xpath("(//a[text()='ER Doctor Assessment'])[2]"))).click().build()
				.perform();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("patient_master_patient_questnr_value_details_attributes_0_result_value"))
				.sendKeys("test");
		Thread.sleep(1000);
		// submit
		driver.findElement(By.id("update_submit")).click();
		Thread.sleep(2000);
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
		Thread.sleep(1000);
		// selecting Role clicking on Clinic manager Role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[3]/div/div/div/div[2]")).click();
		Thread.sleep(2000);
	}

	@AfterClass
	public void close() {
		driver.close();
	}

}
