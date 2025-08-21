package ReadyKare;

import org.openqa.selenium.By;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Checkin_Checkout_Case4 {
	WebDriver driver = null;

	@Test(priority = 0)
	public void Case4() throws Exception {
		// from date
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#q_screening_start_date_gteq")).click();
		Thread.sleep(1000);
		// clicking on the month
		driver.findElement(By.xpath("(//div[@class='select-wrapper select-month'])[1]/input[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li/span[text()='March'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='8'])[1]")).click();
		Thread.sleep(1000);
		// to date
		driver.findElement(By.cssSelector("input#q_screening_start_date_lteq")).click();
		Thread.sleep(1000);
		// clicking on the month
		driver.findElement(By.xpath("(//div[@class='select-wrapper select-month'])[2]/input[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li/span[text()='March'])[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='8'])[2]")).click();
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
			driver.findElement(By.xpath("(//li[text()='Case4'])[1]")).click();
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
		driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])/div[1]")).click();
		Thread.sleep(2000);

		// clicking on the logo and selecting the Activation_manager/Program_manager
		// clicking on the brand logo
		driver.findElement(By.xpath("//a[@class='brand-logo']/img")).click();
		Thread.sleep(2000);
		// clickin on the Activation_manager role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[3]/div/div/div/div[2]")).click();
		Thread.sleep(2000);
		// from date
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#q_screening_start_date_gteq")).click();
		Thread.sleep(1000);
		// clicking on the month
		driver.findElement(By.xpath("(//div[@class='select-wrapper select-month'])[1]/input[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li/span[text()='March'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='8'])[1]")).click();
		Thread.sleep(1000);
		// to date
		driver.findElement(By.cssSelector("input#q_screening_start_date_lteq")).click();
		Thread.sleep(1000);
		// clicking on the month
		driver.findElement(By.xpath("(//div[@class='select-wrapper select-month'])[2]/input[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li/span[text()='March'])[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='8'])[2]")).click();
		Thread.sleep(1000);
		// clicking on the search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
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
		driver.findElement(By.xpath("(//li[text()='Sunil camptech'])[1]")).click();
		Thread.sleep(1000);
		// clicking on the submit button
		driver.findElement(By.cssSelector("input#submit")).click();
		Thread.sleep(3000);
		// clicking on the camp
		driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])/div[1]")).click();
		Thread.sleep(2000);

		// clicking on the logo and selecting the Camp_technician
		// clicking on the brand logo
		driver.findElement(By.xpath("//a[@class='brand-logo']/img")).click();
		Thread.sleep(2000);
		// clickin on the Camp_technician role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[1]/div/div/div/div[2]")).click();
		Thread.sleep(2000);
		// from date
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#q_screening_start_date_gteq")).click();
		Thread.sleep(1000);
		// clicking on the month
		driver.findElement(By.xpath("(//div[@class='select-wrapper select-month'])[1]/input[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li/span[text()='March'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='8'])[1]")).click();
		Thread.sleep(1000);
		// to date
		driver.findElement(By.cssSelector("input#q_screening_start_date_lteq")).click();
		Thread.sleep(1000);
		// clicking on the month
		driver.findElement(By.xpath("(//div[@class='select-wrapper select-month'])[2]/input[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li/span[text()='March'])[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='8'])[2]")).click();
		Thread.sleep(1000);
		// clicking on the search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the camp
		driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])/div[1]")).click();
		Thread.sleep(2000);
		// clicking on the checkin button
		driver.findElement(By.xpath("(//a[text()='CheckIn'])[1]")).click();
		Thread.sleep(2000);
		// clicking on the yes button
		driver.findElement(By.xpath("(//a[text()='Yes'])[1]")).click();
		Thread.sleep(3000);
		// from date
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#q_screening_start_date_gteq")).click();
		Thread.sleep(1000);
		// clicking on the month
		driver.findElement(By.xpath("(//div[@class='select-wrapper select-month'])[1]/input[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li/span[text()='March'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='8'])[1]")).click();
		Thread.sleep(1000);
		// to date
		driver.findElement(By.cssSelector("input#q_screening_start_date_lteq")).click();
		Thread.sleep(1000);
		// clicking on the month
		driver.findElement(By.xpath("(//div[@class='select-wrapper select-month'])[2]/input[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li/span[text()='March'])[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='8'])[2]")).click();
		Thread.sleep(1000);
		// clicking on the search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the camp
		driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])/div[1]")).click();
		Thread.sleep(2000);
		// clicking on the checkout button
		driver.findElement(By.xpath("(//a[text()='CheckOut'])[1]")).click();
		Thread.sleep(2000);
		// clicking on the yes button
		driver.findElement(By.xpath("(//a[text()='Yes'])[1]")).click();
		Thread.sleep(3000);

		// clicking on the logo and selecting the Activation_manager/Program_manager
		// clicking on the brand logo
		driver.findElement(By.xpath("//a[@class='brand-logo']/img")).click();
		Thread.sleep(2000);
		// clickin on the Activation_manager role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[3]/div/div/div/div[2]")).click();
		Thread.sleep(2000);
		// from date
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#q_screening_start_date_gteq")).click();
		Thread.sleep(1000);
		// clicking on the month
		driver.findElement(By.xpath("(//div[@class='select-wrapper select-month'])[1]/input[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li/span[text()='March'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='8'])[1]")).click();
		Thread.sleep(1000);
		// to date
		driver.findElement(By.cssSelector("input#q_screening_start_date_lteq")).click();
		Thread.sleep(1000);
		// clicking on the month
		driver.findElement(By.xpath("(//div[@class='select-wrapper select-month'])[2]/input[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li/span[text()='March'])[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='8'])[2]")).click();
		Thread.sleep(1000);
		// clicking on the search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the camp
		driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])/div[1]")).click();
		Thread.sleep(2000);
		// clicking on the enter button
		driver.findElement(By.xpath("(//a[text()='Enter'])[1]")).click();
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
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[2]/div/div/div/div[2]")).click();
		Thread.sleep(2000);
		// from date
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#q_screening_start_date_gteq")).click();
		Thread.sleep(1000);
		// clicking on the month
		driver.findElement(By.xpath("(//div[@class='select-wrapper select-month'])[1]/input[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li/span[text()='March'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='8'])[1]")).click();
		Thread.sleep(1000);
		// to date
		driver.findElement(By.cssSelector("input#q_screening_start_date_lteq")).click();
		Thread.sleep(1000);
		// clicking on the month
		driver.findElement(By.xpath("(//div[@class='select-wrapper select-month'])[2]/input[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li/span[text()='March'])[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='8'])[2]")).click();
		Thread.sleep(1000);
		// clicking on the search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the camp
		driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])/div[1]")).click();
		Thread.sleep(5000);
		driver.quit();

	}

	@BeforeClass
	public void beforeClass() throws Exception {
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
		// selecting Role clicking on ASM Role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[2]/div/div/div/div[2]")).click();
		Thread.sleep(3000);
	}

	@AfterClass
	public void afterClass() {
	}

}
