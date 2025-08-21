package Bookings;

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
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
//change date of starting date of the promo code.
import org.testng.annotations.Test;

public class Promocode_Appointment {
	WebDriver driver;

	@Test
	public void Promocode() throws Exception {
		Actions action = new Actions(driver);
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("admin-reports"))).build().perform();
		action.moveToElement(driver.findElement(By.id("admin-reports"))).build().perform();
		action.moveToElement(driver.findElement(By.xpath("//a[text()='Master Data']"))).click().build().perform();
		Thread.sleep(3000);
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[17]/a")).click();
		Thread.sleep(1000);
		// clicking on the add new icon +
		driver.findElement(By.xpath("//i[text()='add']")).click();
		// entering the promo code
		driver.findElement(By.id("promo_code_master_promo_code")).sendKeys("Automationcode"); // change name & change
																								// dates path end date
		Thread.sleep(1000);
		// selecting the start date -
		driver.findElement(By.id("promo_code_master_start_date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='9']")).click();
		Thread.sleep(1000);
		// selecting the end date
		driver.findElement(By.id("promo_code_master_end_date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='30'])[2]")).click();
		Thread.sleep(1000);
		// selecting the program
		driver.findElement(By.xpath(
				"/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[5]/div/div/div/div[1]/div/div/span/span[1]/span/ul/li/input"))
				.click();
		Thread.sleep(1000);
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_ENTER);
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
		// entering the logic
		driver.findElement(By.className("custom_logic")).sendKeys("Demo Logic");
		Thread.sleep(1000);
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
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[2]/input[1]")).click();
		Thread.sleep(3000);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the dashboard
		driver.findElement(By.id("admin-dashboard")).click();
		Thread.sleep(1000);
	}

	@Test(priority = 1)
	public void Addingpatient() throws Exception {
		Thread.sleep(1000);
		// add patient
		driver.findElement(By.xpath("/html/body/header/nav/ul/span[1]/li[1]/div/a/img")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[3]/div[2]/span/span[1]/span"))
				.sendKeys(Keys.DOWN);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[3]/div[2]/span/span[1]/span"))
				.sendKeys(Keys.ENTER);
		// details
		driver.findElement(By.id("first_name")).sendKeys("Demo");
		driver.findElement(By.id("lst_name")).sendKeys("doctor");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the age
		driver.findElement(
				By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[4]/div[5]/div[1]/span/span[1]/span"))
				.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys("5");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys("Feb"); // april
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys("1990");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// country code
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[5]/div[2]/span/span[1]/span"))
				.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='+91']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("nmbr")).sendKeys("9453276390");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("email")).sendKeys("demodoc12@gmail.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("address-line1")).sendKeys("Hyderabad");
		driver.findElement(By.name("adrs_line2")).sendKeys("Hyderabad");
		driver.findElement(By.id("landmark")).sendKeys("Ameerpet");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// profession
		driver.findElement(By.name("patient_master[profession]")).sendKeys("Teacher");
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
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/form/div[4]/div/div[2]/div[4]/span")).click();
		Thread.sleep(2000);
		// submit
		driver.findElement(By.id("update_submit")).click();
		Thread.sleep(3000);

		// clicking on the doctor appointment
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div[1]/div[3]/div/div/div/div/div/a[2]/img")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the book appointment
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[1]/div/div/div[2]/div/div[2]/div[4]/div/a"))
				.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// selecting the type
		driver.findElement(By.xpath(
				"/html/body/main/div/div[4]/div/div/div[2]/form/ul/li[1]/div[2]/div[1]/div[2]/div[2]/div/div[1]"))
				.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// selecting the date and time
		driver.findElement(
				By.xpath("/html/body/main/div/div[4]/div/div/div[2]/form/ul/li[3]/div[2]/div[2]/div[1]/div[2]"))
				.click(); // 14-12-2022
		Thread.sleep(2000);
		Robot robot11 = new Robot();
		for (int i = 0; i < 4; i++) {
			robot11.keyPress(KeyEvent.VK_CONTROL);
			robot11.keyPress(KeyEvent.VK_SUBTRACT);
			robot11.keyRelease(KeyEvent.VK_SUBTRACT);
			robot11.keyRelease(KeyEvent.VK_CONTROL);
		}
		Thread.sleep(2000);
		Robot robot1 = new Robot();
		robot1.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);
		// afternoon slot
		// driver.findElement(By.xpath("/html/body/main/div/div[4]/div/div/div[2]/form/ul/li[3]/div[2]/div[2]/div[2]/div[2]/div[2]/div/div[1]")).click();
		// //12 pm
		// Thread.sleep(2000);
		// night slot
		driver.findElement(By.xpath(
				"/html/body/main/div/div[4]/div/div/div[2]/form/ul/li[3]/div[2]/div[2]/div[2]/div[4]/div[2]/div/div[1]"))
				.click();
		Thread.sleep(2000);
		WebElement fee = driver.findElement(By.xpath("//label[text()='50']"));
		fee.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the notify
		WebElement gmail = driver.findElement(By.xpath(
				"/html/body/main/div/div[4]/div/div/div[2]/form/ul/li[4]/div[2]/div[2]/div[1]/div[2]/div[4]/label[1]"));
		gmail.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		WebElement sms = driver.findElement(By.xpath(
				"/html/body/main/div/div[4]/div/div/div[2]/form/ul/li[4]/div[2]/div[2]/div[1]/div[2]/div[4]/label[2]"));
		sms.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the submit
		driver.findElement(By.id("bookNowBtn")).click();
		Thread.sleep(2000);
		// entering the promo code
		driver.findElement(By.id("promo_code")).sendKeys("Automationcode");
		Thread.sleep(3000);
		// clicking on the apply
		WebElement coupon = driver.findElement(By.id("applyCouponModal"));
		coupon.click();
		Thread.sleep(1000);
		Robot robot3 = new Robot();
		robot3.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);
		WebElement cash = driver.findElement(By.xpath("//label[text()='Cash']"));
		cash.click();
		// entering the amount
		driver.findElement(By.id("advance_field")).sendKeys("230");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the comment
		driver.findElement(By.id("paymentComment")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// comment
		driver.findElement(By.id("payment_cmnt")).sendKeys("promo code applied with 5%");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// submit
		driver.findElement(By.xpath("(//a[text()='Ok'])[2]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the submit
		driver.findElement(By.id("bookNowBtn")).click();
		Thread.sleep(2000);
		Robot robot4 = new Robot();
		robot4.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		// clicking on the pay.bal
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[9]/span[2]/strong/a")).click();
		Thread.sleep(2000);
		WebElement cash2 = driver.findElement(By.xpath("//label[text()='Cash']"));
		cash2.click();
		// entering the amount
		driver.findElement(By.id("advance_field")).sendKeys("7.5");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the comment
		driver.findElement(By.id("paymentComment")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// comment
		driver.findElement(By.id("payment_cmnt")).sendKeys("test receipt comment 2");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// submit
		driver.findElement(By.xpath("(//a[text()='Ok'])[2]")).click();
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("bookNowBtn")).click();
		Thread.sleep(2000);
		// op invoice
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[1]/div[1]/div/div[1]/a/img")).click();
		Thread.sleep(1000);
		Robot robot5 = new Robot();
		robot5.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);
		// clicking on the receipt id
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[5]/div[2]/div[2]/a")).click();
		Thread.sleep(2000);
		// clicking on the receipt id 2
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[5]/div[3]/div[2]/a")).click();
		Thread.sleep(2000);
		// clicking on the total receipt
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[5]/div[4]/div[1]/strong/span/a")).click();
		Thread.sleep(2000);
		// clicking on the prescription
		driver.findElement(By.xpath("//a[text()='Prescription']")).click();
		Thread.sleep(2000);
		// clicking on the print
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[9]/a[1]")).click();
		Thread.sleep(2000);
		// share invoice
		driver.findElement(By.xpath("(//a[text()='Share Invoice'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("phone")).clear();
		Thread.sleep(1000);
		driver.findElement(By.id("phone")).sendKeys("8790098500");
		Thread.sleep(2000);
		// submit
		driver.findElement(By.xpath("/html/body/main/div/div[12]/div/div[2]/form/div[2]/input")).click();
		Thread.sleep(15000);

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
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[9]/div/div/div/div[2]")).click();
		Thread.sleep(1000);
	}

	@AfterClass
	public void close() {
	}

}
