package Doctor;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class PatientProfile {
	WebDriver driver;

	@Test(priority = 0)
	public void Existingpatdelete() throws Exception {
//		driver.findElement(By.id("frst_nm")).sendKeys("Testpatientprofile" + Keys.ENTER);
//		Thread.sleep(3000);
//		// clicking on the name
//		driver.findElement(By.xpath("(//a[text()='Test Patientprofile'])[1]")).click();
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
//		Thread.sleep(5000);
	}

	@Test(priority = 1)
	public void Registration() throws Exception {
		// clicking on the add patient icon
		driver.findElement(By.xpath("/html/body/header/nav/ul/span[1]/li[1]/div/a/img")).click();
		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[1]/div[2]/span/span[1]/span"))
				.sendKeys(Keys.DOWN);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[1]/div[2]/span/span[1]/span"))
				.sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("first_name")).sendKeys("Test");
		driver.findElement(By.id("lst_name")).sendKeys("Patientprofile");
		driver.findElement(By.id("age")).sendKeys("50");
		// country code
		driver.findElement(
				By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[3]/div[2]/span/span[1]/span/span[1]"))
				.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='+91']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("nmbr")).sendKeys("8778778777");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("email")).sendKeys("testpatprofile@gmail.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("address-line1")).sendKeys("test1");
		driver.findElement(By.name("adrs_line2")).sendKeys("test2");
		driver.findElement(By.id("landmark")).sendKeys("testlandmark");
		// aadharcardnumber
		driver.findElement(By
				.xpath("(//input[@name='patient_master[patient_questnr_value_details_attributes][1][result_value]'])"))
				.sendKeys("637637736736");
		// abhacard
		WebElement ac = driver.findElement(By.xpath("(//label[text()='Yes'])[1]"));
		ac.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// profession
		driver.findElement(By.xpath("(//input[@name='patient_master[profession]'])[1]")).sendKeys("test profession");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// referred by
		driver.findElement(By.xpath("(//a[@data-tooltip='Add Referral'])[1]")).click();
		Thread.sleep(1000);
		// self
		driver.findElement(By.xpath("(//div[@class='icon'])[3]")).click();
		Thread.sleep(1000);
		// submit
		driver.findElement(By.cssSelector("span.cls.btn.green.right.referral_submit")).click();
		Thread.sleep(2000);
		// demand program
		driver.findElement(By.xpath("(//span[@class='selection'])[6]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='NanoHealth-HYD'])")).click();
		Thread.sleep(2000);
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		// submit
		driver.findElement(By.id("update_submit")).click();
		Thread.sleep(5000);

	}

	@Test(priority = 2)
	public void BookingDoctorAppointment() throws Exception {
		// clicking on the doctor appointment
		driver.findElement(By.xpath("(//div[@class='bkng_services_prfl'])/div/a[1]")).click();
		Thread.sleep(3000);
		// clicking on the book appointment
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[1]/div/div/div[2]/div/div[2]/div[4]/div/a"))
				.click();
		Thread.sleep(1000);
		// selecting the type - video
		driver.findElement(By.xpath("(//div[@class='icon'])[2]")).click();
		Thread.sleep(1000);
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
		Thread.sleep(3000);
		// printing
		driver.findElement(By.cssSelector("a.tooltipped.service_wise_pdf>img")).click();
		Thread.sleep(2000);
//		Robot robot4 = new Robot();
//		robot4.keyPress(KeyEvent.VK_PAGE_DOWN);
//		Thread.sleep(2000);
//		// clicking on the receipt id
//		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[5]/div[2]/div[2]/a")).click();
//		Thread.sleep(3000);
//		// clicking on the receipt id 2
//		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[5]/div[3]/div[2]/a")).click();
//		// Thread.sleep(3000);
//		// clicking on the total receipt
//		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[5]/div[3]/div[1]/strong/span/a/img"))
//				.click();
//		Thread.sleep(3000);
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
	}

	@Test(priority = 3)
	public void Doctorlogin() throws Exception {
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
	}

	@Test(priority = 4)
	public void Patientprofile() throws Exception {
		// clicking on the week
		driver.findElement(By.xpath("//a[text()='Week']")).click();
		Thread.sleep(2000);
		// clicking on the patient name
//		driver.findElement(By.xpath("(//a[text()='Test Patientprofile'])[1]")).click();
//		Thread.sleep(2000);
		// clicking on the consult
		driver.findElement(By.xpath("(//a[text()='Consult'])[1]")).click();
		Thread.sleep(3000);
		// clicking on upload prescription
		driver.findElement(By.xpath("(//a[@data-tooltip='Upload Prescription'])[1]")).click();
		Thread.sleep(3000);
		// uploading prescription pdf
		driver.findElement(By.cssSelector("input#files_constr"))
				.sendKeys("C:\\Users\\Lenovo\\Desktop\\PrescriptionReport (6) (1).pdf");
		Thread.sleep(3000);
		// clicking on the submit button
		driver.findElement(By.xpath("(//input[@value='Save'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the consult
		driver.findElement(By.xpath("(//a[text()='Consult'])[1]")).click();
		Thread.sleep(2000);
		// sending link to mail
		driver.findElement(By.xpath("(//a[@data-tooltip='SendLink'])[2]")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@id='email']")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("//input[@id='mobile']")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("sunil.kommayella@nanohealth.in");
		Thread.sleep(1000);
		// clicking on the submit button
		driver.findElement(By.xpath("(//input[@value='Submit'])[1]")).click();
		Thread.sleep(5000);
		driver.navigate().back();
		Thread.sleep(2000);
		// clicking on the week
		driver.findElement(By.xpath("//a[text()='Week']")).click();
		Thread.sleep(2000);
		// clicking on the consult
		driver.findElement(By.xpath("(//a[text()='Consult'])[1]")).click();
		Thread.sleep(2000);
		// clicking on the add prescription
		driver.findElement(By.xpath("(//a[@data-tooltip='Add Prescription'])[1]")).click();
		Thread.sleep(3000);
		driver.navigate().back();
		Thread.sleep(2000);
		// clicking on the week
		driver.findElement(By.xpath("//a[text()='Week']")).click();
		Thread.sleep(2000);
		// clicking on the consult
		driver.findElement(By.xpath("(//a[text()='Consult'])[1]")).click();
		Thread.sleep(2000);
		// clicking on the view profile
		driver.findElement(By.xpath("(//a[@data-tooltip='View Profile'])[1]")).click();
		Thread.sleep(3000);
		Robot pgdn = new Robot();
		pgdn.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		// clicking on the history
		driver.findElement(By.cssSelector("a#patientHistoryBtn")).click();
		Thread.sleep(3000);
	}

	@BeforeClass
	public void beforeClass() throws InterruptedException {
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
		Thread.sleep(4000);
		// selecting Role clicking on Clinic manager Role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[9]/div/div/div/div[2]")).click();
		Thread.sleep(3000);
	}

	@AfterClass
	public void afterClass() {
		driver.quit();
	}
}
