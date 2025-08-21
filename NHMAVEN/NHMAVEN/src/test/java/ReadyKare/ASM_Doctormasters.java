package ReadyKare;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class ASM_Doctormasters {
	WebDriver driver = null;

	@Test(priority = 0)
	public void Doctormasters() throws Exception {
		// clicking on the doctor masters
		driver.findElement(By.xpath("(//a[@id='doctors_masters'])[2]")).click();
		Thread.sleep(5000);
		// clicking on the plus
		driver.findElement(By.xpath("(//a[@data-tooltip='Add New Doctor'])[1]/i")).click();
		Thread.sleep(3000);
		// first name
		driver.findElement(By.cssSelector("input#first_name")).sendKeys("Cucum");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// last name
		driver.findElement(By.cssSelector("input#lst_name")).sendKeys("Doctor");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// sex
		WebElement male = driver.findElement(By.xpath("(//label[text()='M'])[1]"));
		male.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// age
		driver.findElement(By.cssSelector("input#age")).sendKeys("45");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// country code
		driver.findElement(By.xpath("(//span[@class='selection'])[9]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//li[text()='+91'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// nmbr
		driver.findElement(By.cssSelector("input#nmbr")).sendKeys("8790098500");
		Thread.sleep(5000);
		driver.findElement(By.xpath("(//input[@id='email'])[1]")).click();
		Thread.sleep(2000);
		// continue
		driver.findElement(By.xpath("(//button[text()='Continue'])[1]")).click();
		Thread.sleep(3000);
		// selecting doctor role
		driver.findElement(By.xpath("(//label[text()='Role '])[1]/preceding-sibling::span[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='Doctor'])[1]")).click();
		Thread.sleep(1000);
//		// oceid
//		driver.findElement(
//				By.xpath("/html/body/main/div/div[11]/div/div[2]/form/ul/li[2]/div[2]/div[1]/div/div[1]/div[2]/input"))
//				.sendKeys("87900985");
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("(//span[@class='selection'])[11]")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("(//li[text()='Optimus'])[1]")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("(//li[text()='Internal Medicine'])[1]")).click();
//		Thread.sleep(1000);

		// adding new hospital using plus button
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("(//a[@data-tooltip='Add New Hospital'])[1]/i[1]"))).build()
				.perform();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//a[@data-tooltip='Add New Hospital'])[1]/i[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input#hospital_master_hsptl_nm")).sendKeys("Cucumhospitalone");
		Thread.sleep(1000);

		driver.findElement(By.xpath("(//label[text()='City'])[2]/preceding-sibling::span[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//li[text()='Hyderabad'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#address_details_pin_code")).sendKeys("767664");
		Thread.sleep(1000);
		Robot robot2 = new Robot();
		robot2.keyPress(KeyEvent.VK_TAB);
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='ReadykareTest_area'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#address_details_address_line1")).sendKeys("test1");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#address_details_address_line2")).sendKeys("test2");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#address_details_landmark")).sendKeys("test3");
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[12]/div/div[2]/form/fieldset[2]/ol/div[2]/div[3]/a/img"))
				.click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//button[text()='Current Location'])[1]")).click();
		Thread.sleep(2000);
		// update
		driver.findElement(By.cssSelector("input#saveLoc")).click();
		Thread.sleep(2000);
		// clicking on the save button from the New Hospital/Clinic popup
		driver.findElement(By.xpath("/html/body/main/div/div[12]/div/div[2]/form/div/input[1]")).click();
		Thread.sleep(2000);

		driver.findElement(By.xpath("(//img[@data-tooltip='More'])[1]")).click();
		Thread.sleep(1000);
		for (int i = 0; i <= 2; i++) {
			WebElement fa = driver.findElement(By.xpath("(//label[text()='Full Access'])[1]"));
			fa.click();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		}
		for (int i = 0; i <= 2; i++) {
			WebElement ve = driver.findElement(By.xpath("(//label[text()='Verified'])[1]"));
			ve.click();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		}
		// OCE ID
		driver.findElement(By.xpath(
				"/html/body/main/div/div[11]/div/div[2]/form/ul/li[2]/div[2]/div[1]/div/div/div[2]/div[2]/div/div[1]/input"))
				.sendKeys("8791");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		Thread.sleep(2000);
		// selecting specilization for the doctor
		driver.findElement(By.xpath("(//label[text()='Specify Specialisation'])[1]/preceding-sibling::span")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='Internal Medicine'])[1]")).click();
		Thread.sleep(1000);
		// clicking on the save button from creating new user popup
		driver.findElement(By.xpath("(//input[@value='Save'])[1]")).click();
		Thread.sleep(5000);

//		// Cluster-edit
//		driver.findElement(By.xpath("(//a[@data-tooltip='Edit Cluster'])[1]/i")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("(//span[@class='selection'])[5]")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
//		driver.findElement(By.xpath("(//li[text()='ReadykareTest_area'])[1]")).click();
//		Thread.sleep(1000);
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
//		// save
//		driver.findElement(By.xpath("(//input[@value='Save'])[1]")).click();
//		Thread.sleep(2000);

//		// Division
//		driver.findElement(By.xpath("(//a[@data-tooltip='Edit Division'])[1]/i")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
//		driver.findElement(By.xpath("(//span[@class='selection'])[5]")).click();
//		Thread.sleep(1000);
//		// save
//		driver.findElement(By.xpath("(//input[@value='Save'])[1]")).click();
//		Thread.sleep(2000);

//		// OCE ID
//		driver.findElement(By.xpath("(//a[@data-tooltip='Edit OCE ID'])[1]/i")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
//		driver.findElement(By.cssSelector("input#oce_id")).clear();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
//		driver.findElement(By.cssSelector("input#oce_id")).sendKeys("8790");
//		Thread.sleep(2000);
//		driver.findElement(By.cssSelector("input#oce_id")).clear();
//		Thread.sleep(1000);
//		driver.findElement(By.cssSelector("input#oce_id")).sendKeys("87900143");
//		Thread.sleep(2000);
//		// save
//		driver.findElement(By.xpath("(//input[@value='Save'])[1]")).click();
//		Thread.sleep(3000);

//		// profile download
//		Actions act = new Actions(driver);
//		act.moveToElement(driver.findElement(By.xpath("(//a[@data-tooltip='Profile Download'])[1]/img[1]"))).build()
//				.perform();
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("(//a[@data-tooltip='Profile Download'])[1]/img[1]")).click();
//		Thread.sleep(2000);

//		// clicking on the verify button
//		driver.findElement(By.xpath("(//a[text()='Verify'])[1]")).click();
//		Thread.sleep(30000);
//		// enter the valid OTP then only submit button will enable
//		// submit
//		try {
//			driver.findElement(By.xpath("/html/body/main/div/div[5]/div/form/div[2]/input")).click();
//			Thread.sleep(5000);
//		} catch (Exception e) {
//			// TODO: handle exception
//		}

		// edit
		driver.findElement(By.xpath("(//i[@class='fa fa-pencil'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input#lst_name")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#lst_name")).sendKeys("Doctorone");
		Thread.sleep(1000);
		// save
		driver.findElement(By.xpath("(//input[@value='Save'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//a[@data-tooltip='Edit Hospital Address'])[1]/i[1]")).click();
		Thread.sleep(10000);
		driver.findElement(By.cssSelector("input#address_details_landmark")).clear();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#address_details_landmark")).sendKeys("testt");
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@value='Save'])[1]")).click();
		Thread.sleep(2000);
	}

	@Test(priority = 1)
	public void Doctorfilters() throws Exception {
		// clicking on the doctor masters
		driver.findElement(By.xpath("(//a[@id='doctors_masters'])[2]")).click();
		Thread.sleep(2000);
		// filters-name
		driver.findElement(By.cssSelector("input#q_frst_nm_or_lst_nm_cont")).sendKeys("Cucum");
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
		Thread.sleep(3000);
		// filters-mobile
		driver.findElement(By.cssSelector("input#q_nmbr_cont")).sendKeys("8790098500");
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
		Thread.sleep(3000);
		// assigned

	}

	@Test(priority = 2)
	public void Doctorassign() throws Exception {
		driver.findElement(By.xpath("(//a[@class='brand-logo'])/img[1]")).click();
		Thread.sleep(1000);
		// selecting the NanoHealth CDP
		driver.findElement(By.xpath("(//a[text()='ReadyKare'])[1]")).click();
		Thread.sleep(3000);
		// selecting Role clicking on AM/PM Role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[1]/div/div/div/div[2]")).click();
		Thread.sleep(3000);
		Actions mo = new Actions(driver);
		mo.moveToElement(driver.findElement(By.cssSelector("a#admin-masterdata-camp"))).click().build().perform();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//a[@id='staff_members'])[1]")).click();
		Thread.sleep(3000);
		driver.findElement(By.cssSelector("input#q_mobile_or_email_cont")).sendKeys("8790098500");
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
//		// verifying the doctor
//		driver.findElement(By.xpath("(//a[text()='Verify'])[1]")).click();
//		Thread.sleep(2000);
//		// yes
//		driver.findElement(By.xpath("(//a[text()='Yes'])[1]")).click();
//		Thread.sleep(2000);

		// edit
		driver.findElement(By.xpath("(//i[@class='fa fa-pencil'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input#nmbr")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#nmbr")).sendKeys("8790098143");
		Thread.sleep(2000);
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_TAB);
		Thread.sleep(1000);
		// continue
		driver.findElement(By.xpath("(//button[text()='Continue'])[1]")).click();
		Thread.sleep(2000);
		// SAVE
		driver.findElement(By.xpath("(//input[@value='Save'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the doctor masters
		driver.findElement(By.xpath("(//a[@id='doctors_masters'])[2]")).click();
		Thread.sleep(3000);
		// searching doctor number
		driver.findElement(By.cssSelector("input#q_nmbr_cont")).sendKeys("8790098143");
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);

		// clicking on the assign
		driver.findElement(By.xpath("(//a[text()='Assign'])[1]")).click();
		Thread.sleep(2000);
		// city
		driver.findElement(By.xpath("(//label[text()='City'])[1]/following-sibling::span[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//li[text()='Hyderabad'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// cluster
		driver.findElement(By.xpath("(//label[text()='Cluster'])[1]/following-sibling::span[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//li[text()='ReadykareTest_area'])[1]")).click();
		Thread.sleep(1000);
		// submit
		driver.findElement(By.xpath("(//input[@value='Submit'])[1]")).click();
		Thread.sleep(3000);

		// Cluster-edit
		driver.findElement(By.xpath("(//a[@data-tooltip='Edit Cluster'])[1]/i")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//li[text()='ReadykareTest_area'])[1]")).click();
		Thread.sleep(1000);
		// save
		driver.findElement(By.xpath("(//input[@value='Save'])[1]")).click();
		Thread.sleep(2000);

		// Division
		driver.findElement(By.xpath("(//a[@data-tooltip='Edit Division'])[1]/i")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//span[@class='selection'])[5]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='Zenura'])[1]")).click();
		Thread.sleep(1000);
		// save
		driver.findElement(By.xpath("(//input[@value='Save'])[1]")).click();
		Thread.sleep(2000);

		// OCE ID
		driver.findElement(By.xpath("(//a[@data-tooltip='Edit OCE ID'])[1]/i")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#oce_id")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#oce_id")).sendKeys("");
		// save
		driver.findElement(By.xpath("(//input[@value='Save'])[1]")).click();
		Thread.sleep(3000);
//		// profile download
//		Actions act = new Actions(driver);
//		act.moveToElement(driver.findElement(By.xpath("(//a[@data-tooltip='Profile Download'])[1]/img[1]"))).build()
//				.perform();
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("(//a[@data-tooltip='Profile Download'])[1]/img[1]")).click();
//		Thread.sleep(2000);
	}

	@BeforeClass
	public void Login() throws Exception {
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "\\driver\\chromedriver133.exe");
		ChromeOptions co = new ChromeOptions();
		co.addArguments("--remote-allow-origins=*");
		driver = new ChromeDriver(co);
		co.setPageLoadStrategy(PageLoadStrategy.NONE);
		driver.get("https://customer.nanohealthplan.com/users/sign_in");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		driver.findElement(By.id("user_login")).sendKeys("Sunilk@nh.com");
		Thread.sleep(1000);
		driver.findElement(By.id("user_password")).sendKeys("Chakra@1");
		Thread.sleep(2000);
		driver.findElement(By.name("commit")).click();
		Thread.sleep(3000);
		// selecting the NanoHealth CDP
		driver.findElement(By.xpath("(//a[text()='ReadyKare'])[1]")).click();
		Thread.sleep(3000);
		// selecting Role clicking on ASM Role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[2]/div/div/div/div[2]")).click();
		Thread.sleep(3000);

	}

	@AfterClass
	public void Close() {
//		driver.close();
	}

}
