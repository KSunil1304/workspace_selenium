package ReadyKare;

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

public class Checkin_Checkout_Case3 {
	WebDriver driver = null;

	@Test(priority = 0)
	public void Case3() throws Exception {

		// from date
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#q_screening_start_date_gteq")).click();
		Thread.sleep(1000);
		// today-date
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		Thread.sleep(1000);
		// to date
		driver.findElement(By.cssSelector("input#q_screening_start_date_lteq")).click();
		Thread.sleep(1000);
//		//
//		driver.findElement(By.xpath("(//button[@class='month-prev'])[2]")).click();
//		Thread.sleep(1000);
		// today-date
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(2000);
		Actions camp = new Actions(driver);
		camp.moveToElement(driver.findElement(By.xpath("(//a[@data-tooltip='Add New Camp'])[1]/i[1]"))).build()
				.perform();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//a[@data-tooltip='Add New Camp'])[1]/i[1]")).click();
		Thread.sleep(3000);
		// selecting camp type - case1
		driver.findElement(By.xpath("(//span[@class='selection'])[2]")).click();
		Thread.sleep(1000);
		try {
			driver.findElement(By.xpath("(//li[text()='Case3'])[1]")).click();
			Thread.sleep(1000);
		} catch (Exception e) {
			// TODO: handle exception
		}

		driver.findElement(By.xpath("(//li[text()='Dr. Cucum Doctorone'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//div[text()='11'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//div[@class='confirmation-btns'])[3]/button[2]")).click();
		Thread.sleep(2000);
		// submit button
		driver.findElement(By.cssSelector("input#submit")).click();
		Thread.sleep(3000);
		// clicking on the camp
		driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])/div[1]")).click();
		Thread.sleep(2000);
		// mouse-hover on the assign technician
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("(//a[@data-tooltip='Assign Health Coach'])[1]/img"))).build()
				.perform();
		Thread.sleep(1000);

		// clicking on the assign healthcoach
		driver.findElement(By.xpath("(//a[@data-tooltip='Assign Health Coach'])[1]/img")).click();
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
		driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])/div[1]")).click();
		Thread.sleep(2000);
		// clicking on the logo and selecting the Activation_manager/Program_manager
		// clicking on the brand logo
		driver.findElement(By.xpath("//a[@class='brand-logo']/img")).click();
		Thread.sleep(2000);
		// clickin on the Camptechnician role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[3]/div/div/div/div[2]")).click();
		Thread.sleep(2000);
		// from date
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#q_screening_start_date_gteq")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		Thread.sleep(1000);
		// to date
		driver.findElement(By.cssSelector("input#q_screening_start_date_lteq")).click();
		Thread.sleep(1000);
//		//
//		driver.findElement(By.xpath("(//button[@class='month-prev'])[2]")).click();
//		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		Thread.sleep(1000);
		// clicking on the search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the camp
		driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])/div[1]")).click();
		Thread.sleep(2000);
		// clicking on the checkin button
		driver.findElement(By.xpath("(//a[text()='Checkin'])[1]")).click();
		Thread.sleep(2000);
		// clicking on the yes button
		driver.findElement(By.xpath("(//input[@value='Yes'])[1]")).click();
		Thread.sleep(2000);
		// entering no.of patients
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div[1]/div/div[1]/div[2]/input")).sendKeys("2");
		Thread.sleep(1000);
		// submit
		driver.findElement(By.cssSelector("input#update_submit")).click();
		Thread.sleep(2000);
		for (int i = 0; i <= 2; i++) {
			WebElement asm = driver.findElement(By.xpath("(//label[text()='ASM'])[1]"));
			asm.click();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		}
		Thread.sleep(5000);
		// submit
		driver.findElement(By.cssSelector("input#update_submit")).click();
		Thread.sleep(2000);
		// yes to checkout
		driver.findElement(By.xpath("(//a[text()='Yes'])[1]")).click();
		Thread.sleep(2000);
		// from date
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#q_screening_start_date_gteq")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		Thread.sleep(1000);
		// to date
		driver.findElement(By.cssSelector("input#q_screening_start_date_lteq")).click();
		Thread.sleep(1000);
//		//
//		driver.findElement(By.xpath("(//button[@class='month-prev'])[2]")).click();
//		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		Thread.sleep(1000);
		// clicking on the search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the camp
		driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])/div[1]")).click();
		Thread.sleep(2000);
		// clicking on the view button
		driver.findElement(By.xpath("(//a[text()='View'])[1]")).click();
		Thread.sleep(2000);
		// close-popup
		driver.findElement(By.xpath("(//div[@id='complaintsModal'])[1]/div[1]/div[1]/span/i[1]")).click();
		Thread.sleep(2000);

		// clicking on the brand logo
		driver.findElement(By.xpath("//a[@class='brand-logo']/img")).click();
		Thread.sleep(2000);
		// clickin on the ASM role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[1]/div/div/div/div[2]")).click();
		Thread.sleep(2000);
		// from date
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#q_screening_start_date_gteq")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		Thread.sleep(1000);
		// to date
		driver.findElement(By.cssSelector("input#q_screening_start_date_lteq")).click();
		Thread.sleep(1000);
//		//
//		driver.findElement(By.xpath("(//button[@class='month-prev'])[2]")).click();
//		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		Thread.sleep(1000);
		// clicking on the search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the camp
		driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])/div[1]")).click();
		Thread.sleep(2000);
		// clicking on the view button
		driver.findElement(By.xpath("(//a[text()='View'])[1]")).click();
		Thread.sleep(2000);
		// close-popup
		driver.findElement(By.xpath("(//div[@id='complaintsModal'])[1]/div[1]/div[1]/span/i[1]")).click();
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
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		Thread.sleep(1000);
		// to date
		driver.findElement(By.cssSelector("input#q_screening_start_date_lteq")).click();
		Thread.sleep(1000);
//		//
//		driver.findElement(By.xpath("(//button[@class='month-prev'])[2]")).click();
//		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		Thread.sleep(1000);
		// clicking on the search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the camp
		driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])/div[1]")).click();
		Thread.sleep(2000);
		// clicking on the view button
		driver.findElement(By.xpath("(//a[text()='View'])[1]")).click();
		Thread.sleep(2000);
		// close-popup
		driver.findElement(By.xpath("(//div[@id='complaintsModal'])[1]/div[1]/div[1]/span/i[1]")).click();
		Thread.sleep(2000);

		// clicking on the camp
		driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])/div[1]")).click();
		Thread.sleep(2000);
		// clicking on the delete camp button
		Actions del = new Actions(driver);
		del.moveToElement(driver.findElement(By.xpath("(//a[@data-tooltip='Cancel Camp'])[1]/I[1]"))).build().perform();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//a[@data-tooltip='Cancel Camp'])[1]/I[1]")).click();
		Thread.sleep(2000);
		WebElement other = driver.findElement(By.xpath("(//label[text()=' Other'])[1]"));
		other.click();
		Thread.sleep(2000);
		// entering reason for cancell camp
		driver.findElement(By.cssSelector("textarea#cmmts")).sendKeys("Automation test cancellation of camp");
		Thread.sleep(2000);
		// yes
		driver.findElement(By.xpath("(//input[@value='Yes'])[1]")).click();
		Thread.sleep(3000);
	}

	@BeforeClass
	public void beforeClass() throws Exception {
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "\\driver\\chromedriver131.exe");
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
		// selecting Role clicking on ASM Role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[2]/div/div/div/div[2]")).click();
		Thread.sleep(3000);
	}

	@AfterClass
	public void afterClass() {
	}

}
