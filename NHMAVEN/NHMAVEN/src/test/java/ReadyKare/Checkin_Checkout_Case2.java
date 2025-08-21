package ReadyKare;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Checkin_Checkout_Case2 {
	WebDriver driver = null;

	@Test(priority = 0)
	public void Case2() throws Exception {
		// // from date
		// Thread.sleep(1000);
		// driver.findElement(By.cssSelector("input#q_screening_start_date_gteq")).click();
		// Thread.sleep(1000);
		// // clicking on the month
		// driver.findElement(By.xpath("(//div[@class='select-wrapper
		// select-month'])[1]/input[1]")).click();
		// Thread.sleep(1000);
		// driver.findElement(By.xpath("(//li/span[text()='March'])[1]")).click();
		// Thread.sleep(1000);
		// driver.findElement(By.xpath("(//button[text()='6'])[1]")).click();
		// Thread.sleep(1000);
		// // to date
		// driver.findElement(By.cssSelector("input#q_screening_start_date_lteq")).click();
		// Thread.sleep(1000);
		// // clicking on the month
		// driver.findElement(By.xpath("(//div[@class='select-wrapper
		// select-month'])[2]/input[1]")).click();
		// Thread.sleep(1000);
		// driver.findElement(By.xpath("(//li/span[text()='March'])[2]")).click();
		// Thread.sleep(1000);
		// driver.findElement(By.xpath("(//button[text()='6'])[2]")).click();
		// Thread.sleep(1000);
		// // clicking on the search
		// driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		// Thread.sleep(3000);
		// if (driver.findElement(By.xpath("(//a[@data-tooltip='Add New
		// Camp'])[1]/i[1]")).isDisplayed()) {
		// driver.findElement(By.xpath("(//a[@data-tooltip='Add New
		// Camp'])[1]/i[1]")).click();
		// Thread.sleep(1000);
		// // selecting camp type - case1
		// driver.findElement(By.xpath("(//span[@class='selection'])[3]")).click();
		// Thread.sleep(1000);
		// driver.findElement(By.xpath("(//li[text()='Case2'])[1]")).click();
		// Thread.sleep(1000);
		// driver.findElement(By.xpath("(//li[text()='Dr. Test Doctor'])[1]")).click();
		// Thread.sleep(1000);
		// // slot time
		// driver.findElement(By.cssSelector("input#slot_time2")).click();
		// Thread.sleep(1000);
		// // ok button
		// driver.findElement(By.cssSelector("button.btn-flat.timepicker-close.waves-effect:nth-of-type(2)")).click();
		// Thread.sleep(1000);
		// // submit button
		// driver.findElement(By.cssSelector("input#submit")).click();
		// Thread.sleep(3000);
		// }
		// // clicking on the camp
		// driver.findElement(By.xpath("(//div[@class='upld_dropdown
		// camp_upld_dropdown'])/div[1]")).click();
		// Thread.sleep(2000);

		// // clicking on the logo and selecting the Activation_manager/Program_manager
		// // clicking on the brand logo
		// driver.findElement(By.xpath("//a[@class='brand-logo']/img")).click();
		// Thread.sleep(2000);
		// // clickin on the Activation_manager role
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[3]/div/div/div/div[2]")).click();
		// Thread.sleep(2000);
		// from date
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#q_screening_start_date_gteq")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// // clicking on the month
		// driver.findElement(By.xpath("(//div[@class='select-wrapper
		// select-month'])[1]/input[1]")).click();
		// Thread.sleep(1000);
		// driver.findElement(By.xpath("(//li/span[text()='March'])[1]")).click();
		// Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// to date
		driver.findElement(By.cssSelector("input#q_screening_start_date_lteq")).click();
		Thread.sleep(1000);
		// // clicking on the month
		// driver.findElement(By.xpath("(//div[@class='select-wrapper
		// select-month'])[2]/input[1]")).click();
		// Thread.sleep(1000);
		// driver.findElement(By.xpath("(//li/span[text()='March'])[2]")).click();
		// Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		Thread.sleep(1000);
		// clicking on the search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		if (driver.findElement(By.xpath("(//a[@data-tooltip='Add New Camp'])[1]/i[1]")).isDisplayed()) {
			driver.findElement(By.xpath("(//a[@data-tooltip='Add New Camp'])[1]/i[1]")).click();
			Thread.sleep(1000);
			// selecting camp type - case1
			driver.findElement(By.xpath("(//span[@class='selection'])[3]")).click();
			Thread.sleep(1000);
			driver.findElement(By.xpath("(//li[text()='Case2'])[1]")).click();
			Thread.sleep(1000);
			driver.findElement(By.xpath("(//li[text()='Dr. Test Doctor'])[1]")).click();
			Thread.sleep(1000);
			// slot time
			driver.findElement(By.cssSelector("input#slot_time2")).click();
			Thread.sleep(1000);
			// ok button
			driver.findElement(By.cssSelector("button.btn-flat.timepicker-close.waves-effect:nth-of-type(2)")).click();
			Thread.sleep(1000);
			// submit button
			driver.findElement(By.cssSelector("input#submit")).click();
			Thread.sleep(3000);
		}

		// clicking on the camp
		driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])[2]")).click();
		Thread.sleep(2000);
		// mouse-hover on the assign technician
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("(//a[@data-tooltip='Assign Health Coach'])[2]/img"))).build()
				.perform();
		Thread.sleep(1000);

		// clicking on the assign healthcoach
		driver.findElement(By.xpath("(//a[@data-tooltip='Assign Health Coach'])[2]/img")).click();
		Thread.sleep(1000);
		// clicking on the dropdown and assigning healthcoach
		driver.findElement(By.xpath("(//span[@class='selection'])[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='sunil camptech'])[1]")).click();
		Thread.sleep(1000);
		// clicking on the submit button
		driver.findElement(By.cssSelector("input#submit")).click();
		Thread.sleep(3000);
		// clicking on the camp
		driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])[2]")).click();
		Thread.sleep(2000);

		// clicking on the logo and selecting the Camp_technician
		// clicking on the brand logo
		driver.findElement(By.xpath("//a[@class='brand-logo']/img")).click();
		Thread.sleep(2000);
		// clickin on the Camp_technician role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[3]/div/div/div/div[2]")).click();
		Thread.sleep(2000);
		// from date
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#q_screening_start_date_gteq")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

		// // clicking on the month
		// driver.findElement(By.xpath("(//div[@class='select-wrapper
		// select-month'])[1]/input[1]")).click();
		// Thread.sleep(1000);
		// driver.findElement(By.xpath("(//li/span[text()='March'])[1]")).click();
		// Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		Thread.sleep(1000);
		// to date
		driver.findElement(By.cssSelector("input#q_screening_start_date_lteq")).click();
		Thread.sleep(1000);
		// // clicking on the month
		// driver.findElement(By.xpath("(//div[@class='select-wrapper
		// select-month'])[2]/input[1]")).click();
		// Thread.sleep(1000);
		// driver.findElement(By.xpath("(//li/span[text()='March'])[2]")).click();
		// Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		Thread.sleep(1000);
		// clicking on the search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the camp
		driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])[2]")).click();
		Thread.sleep(2000);
		// clicking on the checkin button
		driver.findElement(By.xpath("(//a[text()='CheckIn'])[2]")).click();
		Thread.sleep(2000);
		// clicking on the yes button
		driver.findElement(By.xpath("(//a[text()='Yes'])[1]")).click();
		Thread.sleep(2000);

//		driver.findElement(By.id("frst_nm")).sendKeys("Testcamptwopatient");
//		Thread.sleep(3000);
//		driver.findElement(By.xpath("(//a[@class='btn-loader srch_btn'])[2]/div[1]")).click();
//		Thread.sleep(2000);
//		// clicking on the delete
//		driver.findElement(By.xpath("/html/body/header/div[1]/nav[2]/div/ul/li[7]/a")).click();
//		Thread.sleep(1000);
//		// deleteing
//		driver.findElement(By.xpath("//button[text()='Confirm!']")).click();
//		Thread.sleep(5000);
		// clicking on the camp technician name
		driver.findElement(By.cssSelector("a#admin-camp-list")).click();
		Thread.sleep(2000);
		// from date
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#q_screening_start_date_gteq")).click();
		Thread.sleep(1000);
		// // clicking on the month
		// driver.findElement(By.xpath("(//div[@class='select-wrapper
		// select-month'])[1]/input[1]")).click();
		// Thread.sleep(1000);
		// driver.findElement(By.xpath("(//li/span[text()='March'])[1]")).click();
		// Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		Thread.sleep(1000);
		// to date
		driver.findElement(By.cssSelector("input#q_screening_start_date_lteq")).click();
		Thread.sleep(1000);
		// // clicking on the month
		// driver.findElement(By.xpath("(//div[@class='select-wrapper
		// select-month'])[2]/input[1]")).click();
		// Thread.sleep(1000);
		// driver.findElement(By.xpath("(//li/span[text()='March'])[2]")).click();
		// Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		Thread.sleep(1000);
		// clicking on the search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the camp
		driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])[2]")).click();
		Thread.sleep(2000);
		// camp is checked-in status
		driver.findElement(By.xpath("(//a[text()='Enter'])[2]")).click();
		Thread.sleep(3000);

		// clicking on the add patient
		driver.findElement(By.xpath("(//a[@data-tooltip='Add Patient'])[1]/img")).click();
		Thread.sleep(1000);

		// registering a patient
		// selecting the title
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		Thread.sleep(1000);
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_DOWN);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		Robot robot1 = new Robot();
		robot1.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(1000);
		// firstname
		driver.findElement(By.id("first_name")).sendKeys("Test");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// lastname
		driver.findElement(By.id("lst_name")).sendKeys("Camptwopatient");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// age
		driver.findElement(By.id("age")).sendKeys("46");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// phone
		driver.findElement(By.id("nmbr")).sendKeys("6306316101");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// email
		driver.findElement(By.id("email")).sendKeys("camptwopatient@gmail.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// // addressline
		// driver.findElement(By.id("address-line1")).sendKeys("test");
		// driver.findElement(By.id("autocomplete-input")).sendKeys("test");
		// driver.findElement(By.id("landmark")).sendKeys("test");
		// driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// // profession
		// driver.findElement(By.xpath("(//input[@name='patient_master[profession]'])[1]")).sendKeys("test
		// profession");
		// driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// // referred by
		// driver.findElement(By.xpath("(//a[@data-tooltip='Add
		// Referral'])[1]")).click();
		// Thread.sleep(1000);
		// // clinic
		// driver.findElement(By.xpath("(//div[@class='icon'])[1]")).click();
		// Thread.sleep(1000);
		// driver.findElement(By.cssSelector("input#referral_name:nth-of-type(1)")).sendKeys("test
		// name");
		// driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// driver.findElement(By.cssSelector("input#referral_clinic:nth-of-type(1)")).sendKeys("NH_IP+OP
		// hospital");
		// Thread.sleep(1000);
		// // submit
		// driver.findElement(By.cssSelector("span.cls.btn.green.right.referral_submit")).click();
		// Thread.sleep(2000);
		// // demand program
		// driver.findElement(By.xpath("(//span[@class='selection'])[6]")).click();
		// driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// driver.findElement(By.xpath("(//li[text()='nh123w'])[1]")).click();
		// Thread.sleep(1000);
		// Robot robot2 = new Robot();
		// robot2.keyPress(KeyEvent.VK_TAB);
		// Thread.sleep(1000);
		// Robot robot3 = new Robot();
		// robot3.keyPress(KeyEvent.VK_PAGE_DOWN);
		// Thread.sleep(1000);
		// submit
		driver.findElement(By.id("update_submit")).click();
		Thread.sleep(3000);

		// clicking on the patient s
		driver.findElement(By.xpath("(//a[text()='Patients'])[2]")).click();
		Thread.sleep(3000);

		// mouse hovering on the patients name
		Actions ptnm = new Actions(driver);
		ptnm.moveToElement(driver.findElement(By.xpath("(//td[@class='patient_card'])/div/a[1]"))).build().perform();
		Thread.sleep(1000);

		// clicking on the checkout button
		driver.findElement(By.cssSelector("a.btn.green.btn-loader.right")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//a[text()='Yes'])[1]")).click();
		Thread.sleep(3000);

		// from date
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#q_screening_start_date_gteq")).click();
		Thread.sleep(1000);
		// // clicking on the month
		// driver.findElement(By.xpath("(//div[@class='select-wrapper
		// select-month'])[1]/input[1]")).click();
		// Thread.sleep(1000);
		// driver.findElement(By.xpath("(//li/span[text()='March'])[1]")).click();
		// Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		Thread.sleep(1000);
		// to date
		driver.findElement(By.cssSelector("input#q_screening_start_date_lteq")).click();
		Thread.sleep(1000);
		// // clicking on the month
		// driver.findElement(By.xpath("(//div[@class='select-wrapper
		// select-month'])[2]/input[1]")).click();
		// Thread.sleep(1000);
		// driver.findElement(By.xpath("(//li/span[text()='March'])[2]")).click();
		// Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		Thread.sleep(1000);
		// clicking on the search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);

		// clicking on the download icon
		driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[1]/i")).click();
		Thread.sleep(2000);
		// clicking on the camp
		driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])[2]")).click();
		Thread.sleep(2000);
		// clicking on the enter button
		driver.findElement(By.xpath("(//a[text()='Enter'])[2]")).click();
		Thread.sleep(2000);
		// mouse hovering on the add patient icon after checkout
		Actions action1 = new Actions(driver);
		action1.moveToElement(driver.findElement(By.xpath("(//a[@class='tooltipped btn-loader'])/img[1]"))).build()
				.perform();
		Thread.sleep(2000);

		// searching patient with filters
		driver.findElement(By.xpath("(//input[@id='q_frst_nm_or_lst_nm_cont'])[1]")).sendKeys("Test");
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(2000);
		// closing the alert
		driver.findElement(By.xpath("(//span[@class='modal-close nh_close btn-floating'])[1]/i")).click();
		Thread.sleep(2000);

		// clicking on the logo and selecting the Activation_manager/Program_manager
		// clicking on the brand logo
		driver.findElement(By.xpath("//a[@class='brand-logo']/img")).click();
		Thread.sleep(2000);
		// clickin on the Activation_manager role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[2]/div/div/div/div[2]")).click();
		Thread.sleep(2000);
		// from date
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#q_screening_start_date_gteq")).click();
		Thread.sleep(1000);
		// // clicking on the month
		// driver.findElement(By.xpath("(//div[@class='select-wrapper
		// select-month'])[1]/input[1]")).click();
		// Thread.sleep(1000);
		// driver.findElement(By.xpath("(//li/span[text()='March'])[1]")).click();
		// Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		Thread.sleep(1000);
		// to date
		driver.findElement(By.cssSelector("input#q_screening_start_date_lteq")).click();
		Thread.sleep(1000);
		// // clicking on the month
		// driver.findElement(By.xpath("(//div[@class='select-wrapper
		// select-month'])[2]/input[1]")).click();
		// Thread.sleep(1000);
		// driver.findElement(By.xpath("(//li/span[text()='March'])[2]")).click();
		// Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		Thread.sleep(1000);
		// clicking on the search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the camp
		driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])[2]")).click();
		Thread.sleep(2000);
		// clicking on the enter button
		driver.findElement(By.xpath("(//a[text()='Enter'])[2]")).click();
		Thread.sleep(2000);
		// mouse hovering on the add patient icon after checkout
		Actions ptnm2 = new Actions(driver);
		ptnm2.moveToElement(driver.findElement(By.xpath("(//a[@class='tooltipped btn-loader'])/img[1]"))).build()
				.perform();
		Thread.sleep(2000);

		// clicking on the logo and selecting the ASM
		// clicking on the brand logo
		driver.findElement(By.xpath("//a[@class='brand-logo']/img")).click();
		Thread.sleep(2000);
		// clickin on the Activation_manager role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[1]/div/div/div/div[2]")).click();
		Thread.sleep(2000);
		// from date
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#q_screening_start_date_gteq")).click();
		Thread.sleep(1000);
		// // clicking on the month
		// driver.findElement(By.xpath("(//div[@class='select-wrapper
		// select-month'])[1]/input[1]")).click();
		// Thread.sleep(1000);
		// driver.findElement(By.xpath("(//li/span[text()='March'])[1]")).click();
		// Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		Thread.sleep(1000);
		// to date
		driver.findElement(By.cssSelector("input#q_screening_start_date_lteq")).click();
		Thread.sleep(1000);
		// // clicking on the month
		// driver.findElement(By.xpath("(//div[@class='select-wrapper
		// select-month'])[2]/input[1]")).click();
		// Thread.sleep(1000);
		// driver.findElement(By.xpath("(//li/span[text()='March'])[2]")).click();
		// Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		Thread.sleep(1000);
		// clicking on the search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the camp
		driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])[2]")).click();
		Thread.sleep(5000);
		driver.quit();

	}

	@BeforeClass
	public void login() throws Exception {
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "\\driver\\chromedriver121.exe");
		ChromeOptions co = new ChromeOptions();
		co.addArguments("--remote-allow-origins=*");
		driver = new ChromeDriver(co);
		co.setPageLoadStrategy(PageLoadStrategy.NONE);
		driver.get("https://customer.nanohealthplan.com/users/sign_in");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		driver.findElement(By.id("user_login")).sendKeys("jaysudheer71@gmail.com");
		Thread.sleep(1000);
		driver.findElement(By.id("user_password")).sendKeys("Demo@12345");
		Thread.sleep(2000);
		driver.findElement(By.name("commit")).click();
		Thread.sleep(3000);
		// selecting Role clicking on AM Role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[2]/div/div/div/div[2]")).click();
		Thread.sleep(5000);
	}

	@AfterClass
	public void close() {
	}
}
