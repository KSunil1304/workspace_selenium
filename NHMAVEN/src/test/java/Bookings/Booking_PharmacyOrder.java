package Bookings;

//done-getting error on clicking deliver button
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Booking_PharmacyOrder {
	public static void main(String[] args) throws InterruptedException, Exception {
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "\\driver\\chromedriver120.exe");
		ChromeOptions co = new ChromeOptions();
		co.addArguments("--remote-allow-origins=*");
		WebDriver driver = new ChromeDriver(co);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://customer.nanohealthplan.com/users/sign_in");
		driver.manage().window().maximize();
		driver.findElement(By.id("user_login")).sendKeys("sunilcm@gmail.com");
		driver.findElement(By.id("user_password")).sendKeys("Demo@1234");
		// driver.findElement(By.xpath("/html/body/main/div[2]/div/div/div[2]/form/div[2]/i[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.name("commit")).click();
		Thread.sleep(3000);
		// selecting Role clicking on Clinic manager Role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[9]/div/div/div/div[2]")).click();
		Thread.sleep(3000);

		Thread.sleep(2000);
//		driver.findElement(By.id("frst_nm")).sendKeys("Testsunilorder" + Keys.ENTER);
//		Thread.sleep(10000);
//		// clicking on the name
//		driver.findElement(By.xpath("(//a[text()='Test Sunilorder'])[1]")).click();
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
//		// deleteing
//		driver.findElement(By.xpath("//button[text()='Confirm!']")).click();
//		Thread.sleep(10000);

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
		driver.findElement(By.id("lst_name")).sendKeys("sunilorder");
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
		driver.findElement(By.id("nmbr")).sendKeys("7654321234");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("email")).sendKeys("sunilpharmorder@gmail.com");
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
		Thread.sleep(2000);
		// height
		driver.findElement(By.cssSelector("input#Cms_")).sendKeys("180");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// weight
		driver.findElement(By.xpath("//input[@placeholder='kgs']")).sendKeys("70");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//				// state
//				driver.findElement(By.xpath("(//span[@class='selection'])[6]")).click();
//				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//				driver.findElement(By.xpath("//li[text()=' Andhra Pradesh']")).click();
//				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//				// country
//				driver.findElement(By.xpath("(//span[@class='selection'])[7]")).click();
//				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//				driver.findElement(By.xpath(" //li[text()='India']")).click();
//				Thread.sleep(1000);
//				// referred by
//				driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[10]/div[2]/a")).click();
//				Thread.sleep(1000);
//				driver.findElement(By.xpath("/html/body/main/div/form/div[3]/div/div[2]/div/div[1]/div/div[3]/div/div"))
//						.click();
//				Thread.sleep(1000);
//				// submit
//				driver.findElement(By.xpath("(//div[@class='modal-footer'])[1]/span")).click();
//				Thread.sleep(1000);
//				// profile picture
//				driver.findElement(By.id("patient_master_patient_questnr_value_details_attributes_4_result_value"))
//						.sendKeys("C:\\Users\\Lenovo\\Pictures\\Screenshots\\Screenshot (1).png");
//				Thread.sleep(1000);
//				// id
//				driver.findElement(By.id("patient_master_patient_questnr_value_details_attributes_5_result_value"))
//						.sendKeys("C:\\Users\\Lenovo\\Pictures\\Screenshots\\Screenshot (2).png");
//				Thread.sleep(1000);
		Thread.sleep(2000);
		// submit
		driver.findElement(By.id("update_submit")).click();
		Thread.sleep(3000);

//		// clicking on the edit profile
//		driver.findElement(By.xpath("(//div[@class='nav-wrapper'])[2]/ul/li[6]/a/i")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.cssSelector("input#nmbr")).clear();
//		Thread.sleep(1000);
//		driver.findElement(By.cssSelector("input#nmbr")).sendKeys("8877665544");
//		Thread.sleep(1000);
//		// submit
//		driver.findElement(By.cssSelector("input#update_submit")).click();
//		Thread.sleep(2000);

		// clicking on the book pharmacy order
		driver.findElement(By.cssSelector("div.bkng_services_prfl>div>a:nth-of-type(6)>img")).click();
		Thread.sleep(2000);
		// enterng the doctor name
		driver.findElement(By.cssSelector("input#prescription_sale_order_header_doctor_name")).sendKeys("Nh");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input#prescription_sale_order_header_doctor_name")).sendKeys(Keys.DOWN);
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input#prescription_sale_order_header_doctor_name")).sendKeys(Keys.ENTER);
		Thread.sleep(2000);
		// entering the brand name
		driver.findElement(By.id("prescription_sale_order_header_prescription_order_lines_attributes_0_brand_name"))
				.sendKeys("Dola");
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//a[text()='DOLAMIDE'])[1]")).click();
		Thread.sleep(2000);
		if (driver.findElement(By.xpath("/html/body/main/div[1]/div[2]/form/div[4]/div[4]/ul/li[1]/div/div[2]/a"))
				.isDisplayed()) {
			driver.findElement(By.xpath("/html/body/main/div[1]/div[2]/form/div[4]/div[4]/ul/li[1]/div/div[2]/a"))
					.click();
			Thread.sleep(2000);
		} else {
			// quantity
			driver.findElement(By.id("prescription_sale_order_header_prescription_order_lines_attributes_0_quantity"))
					.sendKeys("1");
			Thread.sleep(2000);
		}
//		Robot robot6 = new Robot();
//		robot6.keyPress(KeyEvent.VK_ENTER);
//		Thread.sleep(2000);
		// selecting the batch
		// driver.findElement(By.xpath("(//li[@class='collection-item'])[2]/div/div[2]/a")).click();
		// Thread.sleep(2000);
		// clicking on the batch field
//		driver.findElement(By.xpath("(//div[@class='nested-fields new-fields'])[1]/div/div[3]/div/input[1]")).click();
//		Thread.sleep(2000);
//		Robot robot7 = new Robot();
//		robot7.keyPress(KeyEvent.VK_ENTER);
//		Thread.sleep(2000);
		// selecting the a2l
		// driver.findElement(By.xpath("/html/body/main/div[1]/div[2]/form/div[4]/div[3]/ul/li[1]/div/div[2]/a")).click();
		// Thread.sleep(2000);
//		// selecting the batch
//		driver.findElement(By.xpath("/html/body/main/div[1]/div[2]/form/div[4]/div[4]/ul/li[1]/div/div[2]/a")).click();
//		Thread.sleep(2000);
		// quantity
		driver.findElement(By.id("prescription_sale_order_header_prescription_order_lines_attributes_0_quantity"))
				.clear();
		Thread.sleep(1000);
		// quantity
		driver.findElement(By.id("prescription_sale_order_header_prescription_order_lines_attributes_0_quantity"))
				.sendKeys("1");
		Thread.sleep(2000);
		// clicking on the add plus
		driver.findElement(By.cssSelector("a.btn-floating.red.medicine_add.add_fields>i")).click();
		Thread.sleep(1000);
//		driver.findElement(By.xpath("(//div[@class='input-field'])[12]/textarea")).sendKeys("Dolo");
//		Thread.sleep(1000);
//		Robot robot1 = new Robot();
//		robot1.keyPress(KeyEvent.VK_ENTER);
//		Thread.sleep(1000);
//		// qunatity
//		driver.findElement(By.xpath("(//div[@class=\"input-field\"])[15]/input")).sendKeys("2");
//		Thread.sleep(1000);
		// removing last added
		driver.findElement(By.xpath("(//a[@class='remove_fields dynamic'])[2]/i")).click();
		Thread.sleep(2000);
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		// clicking on the deliver
		driver.findElement(By.id("saveBtn")).click();
		Thread.sleep(2000);
		// refill date
		driver.findElement(By.cssSelector("input#refill-date")).click();
		Thread.sleep(1000);
		// 28
		driver.findElement(By.xpath("//button[text()='28']")).click();
		Thread.sleep(2000);
		// submit
		driver.findElement(By.cssSelector("input#refillButton")).click();
		Thread.sleep(2000);
		Robot robot2 = new Robot();
		robot2.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		// cash
		WebElement cash = driver.findElement(By.xpath("//label[text()='Cash']"));
		cash.click();
		Thread.sleep(1000);
		// amount entering
		driver.findElement(By.cssSelector("input#advance_field")).sendKeys("1");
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
		// submit
		driver.findElement(By.cssSelector("button#bookNowBtn")).click();
		Thread.sleep(2000);
//		// clicking on the appointment id
//		driver.findElement(By.xpath("(//div[@class='row summary'])[1]/div[2]/a")).click();
//		Thread.sleep(2000);
//		Robot robot3 = new Robot();
//		for (int i = 0; i < 4; i++) {
//			robot3.keyPress(KeyEvent.VK_CONTROL);
//			robot3.keyPress(KeyEvent.VK_SUBTRACT);
//			robot3.keyRelease(KeyEvent.VK_SUBTRACT);
//			robot3.keyRelease(KeyEvent.VK_CONTROL);
//		}
//		Thread.sleep(1000);
//		// proforma invoice
//		driver.findElement(By.xpath("(//div[@class='price-block'])[1]/div[1]/div[2]/a[2]")).click();
//		Thread.sleep(1000);
//		// clicking on the view
//		driver.findElement(By.xpath("(//a[text()='View'])[1]")).click();
//		Thread.sleep(1000);
//		Robot robot4 = new Robot();
//		for (int i = 0; i < 4; i++) {
//			robot4.keyPress(KeyEvent.VK_CONTROL);
//			robot4.keyPress(KeyEvent.VK_ADD);
//			robot4.keyRelease(KeyEvent.VK_ADD);
//			robot4.keyRelease(KeyEvent.VK_CONTROL);
//		}
//		Thread.sleep(1000);
//		// closing the popup
//		driver.findElement(By.cssSelector("div#modalApmntShow>div>div>span:nth-of-type(1)")).click();
//		Thread.sleep(1000);
		// printing
		driver.findElement(By.cssSelector("a.tooltipped.service_wise_pdf>img")).click();
		Thread.sleep(2000);
		Robot robot5 = new Robot();
		robot5.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		// clicking on the receipt id
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[5]/div[2]/div[2]/a")).click();
		Thread.sleep(2000);
		// print pdf
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[5]/div[3]/div[1]/strong/span/a")).click();
		Thread.sleep(2000);
		// print
		driver.findElement(By.cssSelector("a.btn.green.right.tooltipped.service_wise_pdf")).click();
		Thread.sleep(2000);
		// share invoice
		driver.findElement(By.cssSelector("a.btn.green.right.btn-loader2.service_wise_pdf")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("emails")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("phone")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("emails")).sendKeys("sunil.kommayella@nanohealth.in");
		Thread.sleep(1000);
		// submit
		WebElement sub = driver.findElement(By.xpath("/html/body/main/div/div[12]/div/div[2]/form/div[2]/input"));
		sub.click();
		Thread.sleep(18000);
	}
}
