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

public class ALabMasters {
	public static void main(String[] args) throws Exception {
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "\\driver\\chromedriver120.exe");
		ChromeOptions co = new ChromeOptions();
		co.addArguments("--remote-allow-origins=*");
		WebDriver driver = new ChromeDriver(co);
		driver.get("https://customer.nanohealthplan.com/users/sign_in");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("user_login")).sendKeys("sunilcm@gmail.com");
		driver.findElement(By.id("user_password")).sendKeys("Demo@1234");
		driver.findElement(By.name("commit")).click();
		Thread.sleep(1000);
//		Robot robot = new Robot();
//		robot.keyPress(KeyEvent.VK_WINDOWS);
//		robot.keyPress(KeyEvent.VK_ALT);
//		robot.keyPress(KeyEvent.VK_R);
//		robot.keyRelease(KeyEvent.VK_WINDOWS);
//		robot.keyRelease(KeyEvent.VK_ALT);
//		robot.keyRelease(KeyEvent.VK_R);
		// selecting Role clicking on Clinic manager Role
		driver.findElement(By.xpath("//*[@id=\"account-selection\"]/div/div[2]/a[2]/div/div/div/div[2]")).click();
		// hover the mouse on Reports
		Actions action = new Actions(driver);
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("admin-reports"))).build().perform();
		action.moveToElement(driver.findElement(By.id("admin-reports"))).build().perform();
		action.moveToElement(driver.findElement(By.xpath("//a[text()='Master Data']"))).click().build().perform();
		Thread.sleep(3000);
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
		// searching on the lab name
		driver.findElement(By.id("q_lab_name_cont")).sendKeys("Automationtestlab");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// search
		driver.findElement(By.xpath("(//div[@class='col s2'])[2]/input")).click();
		Thread.sleep(1000);
		// clicking on the lab name
		driver.findElement(By.xpath("//a[text()='Automationtestlab']")).click();
		Thread.sleep(1000);
		// adding test
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(1000);
		// pathology
		WebElement ind = driver.findElement(By.xpath("(//label[text()='Individual'])[1]"));
		ind.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// pathology
		driver.findElement(By.xpath("//label[text()='Pathology']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// fbs
		driver.findElement(By.xpath("//li[text()='FBS']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// active
		driver.findElement(By.xpath("(//label[text()='Active'])[2]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//label[text()='Active'])[2]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// continue
		driver.findElement(By.xpath("(//button[text()='Continue'])[1]")).click();
		Thread.sleep(1000);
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
		Thread.sleep(1000);
		WebElement ind1 = driver.findElement(By.xpath("(//label[text()='Individual'])[1]"));
		ind1.click();
		// radilogy
		WebElement rad = driver.findElement(By.xpath("(//label[text()='Radiology'])[1]"));
		rad.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// ECG
		driver.findElement(By.xpath("//li[text()='ECG']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// active
		driver.findElement(By.xpath("(//label[text()='Active'])[2]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//label[text()='Active'])[2]")).click();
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
		Thread.sleep(1000);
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
		Thread.sleep(2000);
		Robot robot1 = new Robot();
		robot1.keyPress(KeyEvent.VK_PAGE_DOWN);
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
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// save
		driver.findElement(By.xpath("(//input[@name='commit'])[2]")).click();
		Thread.sleep(2000);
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
		driver.findElement(By.xpath("//li[text()='ECG']")).click();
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

		// linked labs
//		driver.findElement(By.xpath("//i[@class='fa fa-link']")).click();
//		Thread.sleep(1000);
//		Robot robot3 = new Robot();
//		robot3.keyPress(KeyEvent.VK_PAGE_DOWN);
//		Thread.sleep(1000);
//		// add
//		driver.findElement(By.xpath("(//i[text()='add'])[2]")).click();
//		Thread.sleep(1000);
//		// clicking on the drop-down
//		driver.findElement(By.xpath("(//span[@class='selection'])[13]")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		// selecting the lab
//		driver.findElement(By.xpath("//li[text()='NH Lab 62']")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		// cost
//		driver.findElement(By.xpath(
//				"/html/body/main/div/div[8]/div/div[2]/div/form/div[1]/div/div[10]/div/table/tbody/tr/td[2]/input"))
//				.sendKeys("100");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		// price
//		driver.findElement(By.xpath(
//				"/html/body/main/div/div[8]/div/div[2]/div/form/div[1]/div/div[10]/div/table/tbody/tr/td[3]/input"))
//				.sendKeys("200");
//		Thread.sleep(1000);
//		// save
//		driver.findElement(By.xpath("(//input[@name='commit'])[2]")).click();
//		Thread.sleep(2000);
//		System.out.println("lab masters");

	}

}
