package Bookings;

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

public class Booking_AssignDevice {
	public static void main(String[] args) throws InterruptedException, Exception {
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "\\driver\\chromedriver120.exe");
		ChromeOptions co = new ChromeOptions();
		co.addArguments("--remote-allow-origins=*");
		WebDriver driver = new ChromeDriver(co);
		co.setPageLoadStrategy(PageLoadStrategy.NONE);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://customer.nanohealthplan.com/users/sign_in");
		driver.manage().window().maximize();
		driver.findElement(By.id("user_login")).sendKeys("sunilcm@gmail.com");
		driver.findElement(By.id("user_password")).sendKeys("Demo@1234");
		// driver.findElement(By.xpath("/html/body/main/div[2]/div/div/div[2]/form/div[2]/i[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.name("commit")).click();
		// selecting Role clicking on Clinic manager Role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[9]/div/div/div/div[2]")).click();
		Thread.sleep(1000);

//		

//		// mouse hovering to the masterdata
//		Actions action = new Actions(driver);
//		action.moveToElement(driver.findElement(By.id("admin-reports"))).build().perform();
//		Thread.sleep(1000);
//		action.moveToElement(driver.findElement(By.xpath("/html/body/header/div[1]/nav[1]/div/ul/li[3]/ul/li[7]/a")))
//				.click().build().perform();
//		Thread.sleep(1000);
//		// clicking on the device management
//		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[25]/a")).click();
//		Thread.sleep(1000);
//		// clicking on the device type details
//		driver.findElement(By.xpath("//a[text()='Device Type Details']")).click();
//		Thread.sleep(1000);
//		// clicking on the plus icon
//		driver.findElement(By.xpath("//i[text()='add']")).click();
//		Thread.sleep(1000);
//		// device type
//		driver.findElement(By.id("device_type_master_device_type")).sendKeys("demo device type");
//		// description
//		driver.findElement(By.id("device_type_master_desc")).sendKeys("demo device type description");
//		Thread.sleep(1000);
//		// save
//		driver.findElement(By.xpath("(//input[@name='commit'])[2]")).click();
//		Thread.sleep(1000);
//		// clicking on the device details
//		driver.findElement(By.xpath("//a[text()='Device Details']")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("//i[text()='add']")).click();
//		Thread.sleep(1000);
//		// selecting the device type
//		driver.findElement(By.xpath(
//				"/html/body/main/div/div[3]/div/div/div[2]/div/div[2]/form/div[1]/div[1]/div/div/span/span[1]/span"))
//				.click();
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("//li[text()='demo device type']")).click();
//		// entering the device id
//		driver.findElement(By.id("device_master_device_id")).sendKeys("87900");
//		// entering the device name
//		driver.findElement(By.id("device_master_device_name")).sendKeys("Demo Device87900");
//		// entering the UUID
//		driver.findElement(By.id("device_master_uuid")).sendKeys("UUID0012");
//		// entering the major
//		driver.findElement(By.id("device_master_major")).sendKeys("demo maojor");
//		// entering the minor
//		driver.findElement(By.id("device_master_minor")).sendKeys("demo minor");
//		// entering the rent p.day
//		driver.findElement(By.id("device_master_rent_per_day")).sendKeys("1000");
//		// entering the sale price
//		driver.findElement(By.id("device_master_sale_price")).sendKeys("30000");
//		// clicking on the save button
//		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div/div[2]/div/div[2]/form/div[4]/input[1]"))
//				.click();
//		Thread.sleep(3000);

		// deleting the already existing patient
//		Thread.sleep(2000);
//		driver.findElement(By.id("frst_nm")).sendKeys("Automationassigndevice" + Keys.ENTER);
//		Thread.sleep(2000);
//		// clicking on the name
//		driver.findElement(By.xpath("//a[text()='Automation Assigndevice']")).click();
//		Thread.sleep(2000);
//		// close for pending amount
//		if (driver.findElement(By.xpath("/html/body/main/div/div[2]/div[21]/div/div[1]/span/i")).isDisplayed()) {
//			driver.findElement(By.xpath("/html/body/main/div/div[2]/div[21]/div/div[1]/span/i")).click();
//			Thread.sleep(1000);
//			driver.findElement(By.id("admin-billing-tab")).click();
//			// clicking on the delete
//			driver.findElement(By.xpath("/html/body/header/div[1]/nav[2]/div/ul/li[7]/a")).click();
//			Thread.sleep(1000);
//		} else {
//			// clicking on the delete
//			driver.findElement(By.xpath("/html/body/header/div[1]/nav[2]/div/ul/li[7]/a")).click();
//			Thread.sleep(1000);
//		}
//
//		// deleteing
//		driver.findElement(By.xpath("//button[text()='Confirm!']")).click();
//		Thread.sleep(3000);

		// add patient
		driver.findElement(By.xpath("/html/body/header/nav/ul/span[1]/li[1]/div/a/img")).click();
		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[1]/div[2]/span/span[1]/span"))
				.sendKeys(Keys.DOWN);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[1]/div[2]/span/span[1]/span"))
				.sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("first_name")).sendKeys("Automation");
		driver.findElement(By.id("lst_name")).sendKeys("Assigndevice");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// age
		driver.findElement(By.id("age")).sendKeys("45");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// phone
		driver.findElement(By.id("nmbr")).sendKeys("9876556781");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// email
		driver.findElement(By.id("email")).sendKeys("assigndevice@gmail.com");
		// addressline
		driver.findElement(By.id("address-line1")).sendKeys("test1");
		driver.findElement(By.id("autocomplete-input")).sendKeys("test2");
		driver.findElement(By.id("landmark")).sendKeys("test3");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// landmark
		driver.findElement(
				By.cssSelector("input#patient_master_patient_questnr_value_details_attributes_0_result_value"))
				.sendKeys("test lm");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// distict
		driver.findElement(
				By.cssSelector("input#patient_master_patient_questnr_value_details_attributes_1_result_value"))
				.sendKeys("test district");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// pincode
		driver.findElement(
				By.cssSelector("input#patient_master_patient_questnr_value_details_attributes_2_result_value"))
				.sendKeys("878787");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// aadharcardnumber
		driver.findElement(
				By.cssSelector("input#patient_master_patient_questnr_value_details_attributes_4_result_value"))
				.sendKeys("8365858345874587");
		// abhacard
		WebElement ac = driver.findElement(By.xpath("(//label[text()='Yes'])[1]"));
		ac.click();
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
		Thread.sleep(1000);
		// submit
		driver.findElement(By.id("update_submit")).click();
		Thread.sleep(5000);
		// clicking on the assign device
		driver.findElement(By.cssSelector("div.bkng_services_prfl>div>a:nth-of-type(8)>img")).click();
		Thread.sleep(2000);
		// clicking on the sale r.btn
		WebElement sale = driver.findElement(By.xpath("(//label[text()='Sale'])[1]"));
		sale.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the device type
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// selecting the device
		driver.findElement(By.xpath("(//li[text()='Cucumber device type'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// selecting the device from dropdown
		driver.findElement(By.xpath("(//li[text()='cucumberid123'])[1]")).click();
		Thread.sleep(1000);
		// clicking on the selling date
		driver.findElement(By.cssSelector("input#patient_device_assignment_detail_updated_at")).click();
		Thread.sleep(1000);
		// selecting the date
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]/button")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the transport charges
		driver.findElement(By.cssSelector("input#transport_charges")).sendKeys("1000");
		Thread.sleep(1000);
		// clicking on the save btn
		driver.findElement(By.xpath("//input[@value='Save']")).click();
		Thread.sleep(3000);
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		// clicking on the cash r.btn
		WebElement cash = driver.findElement(By.xpath("//label[text()='Cash']"));
		cash.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the amount
		driver.findElement(By.id("advance_field")).sendKeys("61000");
		Thread.sleep(1000);
		// clicking on the comment
		driver.findElement(By.id("paymentComment")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// comment
		driver.findElement(By.id("payment_cmnt")).sendKeys("test receipt comment 1");
		Thread.sleep(1000);
		// submit
		driver.findElement(By.xpath("(//a[text()='Ok'])[2]")).click();
		Thread.sleep(1000);
		// clicking on the submit
		driver.findElement(By.cssSelector("button#bookNowBtn")).click();
		Thread.sleep(2000);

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
		Thread.sleep(5000);
		driver.findElement(By.id("emails")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("phone")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("emails")).sendKeys("sunil.kommayella@nanohealth.in");
		Thread.sleep(1000);
		// submit
		WebElement submit1 = driver.findElement(By.xpath("/html/body/main/div/div[12]/div/div[2]/form/div[2]/input"));
		submit1.click();
		Thread.sleep(20000);

		// clicking on the patient name
		driver.findElement(By.xpath("(//a[text()='Automation Assigndevice'])[1]")).click();
		Thread.sleep(3000);

		// clicking on the assign device again
		Thread.sleep(2000);
		// clicking on the rent r.btn
		WebElement rent = driver.findElement(By.xpath("(//label[text()='Rent'])[1]"));
		rent.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the device type
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// selecting the device
		driver.findElement(By.xpath("(//li[text()='Cucumber device type'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// selecting the device from dropdown
		driver.findElement(By.xpath("(//li[text()='cucumberid123'])[1]")).click();
		Thread.sleep(1000);
		// clicking on the selling date
		driver.findElement(By.cssSelector("input#patient_device_assignment_detail_start_date")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// selecting the start date
		driver.findElement(By.xpath("//button[text()='1']")).click(); // 9
		Thread.sleep(1000);
		// selecting the end date
		driver.findElement(By.cssSelector("input#patient_device_assignment_detail_end_date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[3]/button")).click();
		Thread.sleep(1000);
		// entering the transport charges
		driver.findElement(By.cssSelector("input#transport_charges")).clear();
		driver.findElement(By.cssSelector("input#transport_charges")).sendKeys("1000");
		Thread.sleep(1000);
		// clicking on the save btn
		driver.findElement(By.xpath("//input[@value='Save']")).click();
		Thread.sleep(3000);
		Robot robot1 = new Robot();
		robot1.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		// clicking on the cash r.btn
		WebElement cash1 = driver.findElement(By.xpath("//label[text()='Cash']"));
		cash1.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the amount
		driver.findElement(By.id("advance_field")).sendKeys("21000");
		Thread.sleep(1000);
		// clicking on the comment
		driver.findElement(By.id("paymentComment")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// comment
		driver.findElement(By.id("payment_cmnt")).sendKeys("test receipt comment 1");
		Thread.sleep(1000);
		// submit
		driver.findElement(By.xpath("(//a[text()='Ok'])[2]")).click();
		Thread.sleep(1000);
		// clicking on the submit
		driver.findElement(By.cssSelector("button#bookNowBtn")).click();
		Thread.sleep(3000);
		Robot robot3 = new Robot();
		robot3.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		// clicking on the cash r.btn
		WebElement cash3 = driver.findElement(By.xpath("//label[text()='Cash']"));
		cash3.click();
		Thread.sleep(1000);
		// entering the amount
		driver.findElement(By.id("advance_field")).sendKeys("21000");
		Thread.sleep(1000);
		// clicking on the comment
		driver.findElement(By.id("paymentComment")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// comment
		driver.findElement(By.id("payment_cmnt")).sendKeys("test receipt comment 1");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// submit
		driver.findElement(By.xpath("(//a[text()='Ok'])[2]")).click();
		Thread.sleep(1000);
		// clicking on the submit btn
		driver.findElement(By.cssSelector("button#bookNowBtn")).click();
		Thread.sleep(2000);

		// OP invoice pdf
		driver.findElement(By.cssSelector("a.tooltipped.service_wise_pdf>img")).click();
		Thread.sleep(2000);
		Robot robot4 = new Robot();
		robot4.keyPress(KeyEvent.VK_PAGE_DOWN);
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
		Thread.sleep(5000);
		driver.findElement(By.id("emails")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("phone")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("emails")).sendKeys("sunil.kommayella@nanohealth.in");
		Thread.sleep(1000);
		// submit
		WebElement submit2 = driver.findElement(By.xpath("/html/body/main/div/div[12]/div/div[2]/form/div[2]/input"));
		submit2.click();
		Thread.sleep(20000);
		driver.close();
	}
}
