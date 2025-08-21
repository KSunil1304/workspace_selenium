package Bookings;

//done-change pat.details
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Booking_DietitianApt {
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
		// selecting Role clicking on Clinic manager Role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[9]/div/div/div/div[2]")).click();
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
		driver.findElement(By.id("first_name")).sendKeys("Dietician");
		driver.findElement(By.id("lst_name")).sendKeys("Booking");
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
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys("1960");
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
		driver.findElement(By.id("nmbr")).sendKeys("7616676776");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("email")).sendKeys("bookingdietician@gmail.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//								// fathername
//								driver.findElement(By.id("name")).sendKeys("test father");
//								driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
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
		// submit
		driver.findElement(By.id("update_submit")).click();
		Thread.sleep(5000);

		// clicking on the book dietician
		driver.findElement(By.cssSelector("div.bkng_services_prfl>div>a:nth-of-type(3)>img")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the book appointment
		driver.findElement(By.cssSelector("a.modal-trigger.waves-effect.btn.green.right:nth-of-type(1)")).click();
		Thread.sleep(2000);
		// clicking on the video
		driver.findElement(By.xpath("(//div[@class='icon'])[2]")).click();
		Thread.sleep(2000);
		// clicking on the address
//								driver.findElement(By.xpath("(//div[@class='row address-box'])[2]/div[1]/div/div")).click();
//								Thread.sleep(2000);
		// clicking on the date and time
		driver.findElement(
				By.xpath("/html/body/main/div/div[3]/div/div/div[2]/form/ul/li[3]/div[2]/div[2]/div[1]/div[2]"))
				.click(); // 13-12-2022
		Thread.sleep(2000);
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_PAGE_DOWN);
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
		WebElement gmail = driver.findElement(By.xpath("(//label[text()='Email'])[1]"));
		gmail.click();
		Thread.sleep(1000);
		WebElement sms = driver.findElement(By.xpath("(//label[text()='SMS'])[1]"));
		sms.click();
		Thread.sleep(1000);
		// clicking on the submit
		driver.findElement(By.id("bookNowBtn")).click();
		Thread.sleep(2000);
		Robot robot1 = new Robot();
		robot1.keyPress(KeyEvent.VK_PAGE_DOWN);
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
//				// clicking on the pay.bal
//				driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[9]/span[2]/strong/a")).click();
//				Thread.sleep(2000);
//				WebElement cash1 = driver.findElement(By.xpath("//label[text()='Cash']"));
//				cash1.click();
//				Thread.sleep(2000);
//				// entering the amount
//				driver.findElement(By.id("advance_field")).sendKeys("50");
//				Thread.sleep(2000);
//				// clicking on the comment
//				driver.findElement(By.id("paymentComment")).click();
//				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//				// comment
//				driver.findElement(By.id("payment_cmnt")).sendKeys("test receipt comment 2");
//				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//				// submit
//				driver.findElement(By.xpath("(//a[text()='Ok'])[2]")).click();
//				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//				// clicking on the submit
//				driver.findElement(By.id("bookNowBtn")).click();
//				Thread.sleep(2000);
		// printing
		driver.findElement(By.cssSelector("a.tooltipped.service_wise_pdf>img")).click();
		Thread.sleep(2000);
		Robot robot4 = new Robot();
		robot4.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);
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
		driver.findElement(By.id("emails")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("phone")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("emails")).sendKeys("sunil.kommayella@nanohealth.in");
		Thread.sleep(1000);
		// clicking on the submit
		WebElement sub = driver.findElement(By.xpath("/html/body/main/div/div[12]/div/div[2]/form/div[2]/input"));
		sub.click();
		Thread.sleep(18000);
	}
}
