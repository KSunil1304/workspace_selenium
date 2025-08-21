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
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Staffmember {
	WebDriver driver = null;

	@Test(priority = 0)
	public void Staffmember() throws Exception {
		Actions md = new Actions(driver);
		md.moveToElement(driver.findElement(By.xpath("(//a[@id='admin-masterdata-camp'])[1]"))).click().build()
				.perform();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//a[text()='Staff Members'])[1]")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//i[text()='add'])[1]")).click();
		Thread.sleep(3000);
		driver.findElement(By.cssSelector("input#first_name")).sendKeys("Readykare");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#lst_name")).sendKeys("Staffmember");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		WebElement m = driver.findElement(By.xpath("(//label[text()='M'])[1]"));
		m.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#age")).sendKeys("43");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#email")).sendKeys("readykaresm@gmail.com");
		Thread.sleep(1000);
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_TAB);
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//button[text()='Continue'])[1]")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//span[@class='selection'])[8]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='ASM'])[1]")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//li[text()='Zenura'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='ReadykareTest_area'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//img[@data-tooltip='More'])[1]")).click();
		Thread.sleep(1000);
		for (int i = 0; i <= 2; i++) {
			WebElement fa = driver.findElement(By.xpath("(//label[text()='Full Access'])[1]"));
			fa.click();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		}
		for (int i = 0; i <= 1; i++) {
			WebElement ma = driver.findElement(By.xpath("(//label[text()='Master Data Access'])[1]"));
			ma.click();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		}
		for (int i = 0; i <= 1; i++) {
			WebElement a = driver.findElement(By.xpath("(//label[text()='Active'])[3]"));
			a.click();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		}
		for (int i = 0; i <= 2; i++) {
			WebElement ver = driver.findElement(By.xpath("(//label[text()='Verified'])[1]"));
			ver.click();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		}
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//i[text()='add'])[3]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//span[@class='selection'])[19]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='Activation Manager'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//span[@class='selection'])[21]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='Hyderabad'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//img[@data-tooltip='More'])[2]")).click();
		Thread.sleep(1000);
		// changing label name.
		driver.findElement(By.xpath(
				"/html/body/main/div[5]/div/div[2]/form/ul/li[2]/div[2]/div[1]/div[2]/div/div[2]/div[1]/div[2]/div/input"))
				.clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath(
				"/html/body/main/div[5]/div/div[2]/form/ul/li[2]/div[2]/div[1]/div[2]/div/div[2]/div[1]/div[2]/div/input"))
				.sendKeys("AM");
		Thread.sleep(1000);
		for (int i = 0; i <= 2; i++) {
			WebElement fa = driver.findElement(By.xpath("(//label[text()='Full Access'])[2]"));
			fa.click();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		}
		for (int i = 0; i <= 2; i++) {
			WebElement ma = driver.findElement(By.xpath("(//label[text()='Master Data Access'])[2]"));
			ma.click();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		}
		for (int i = 0; i <= 1; i++) {
			WebElement a = driver.findElement(By.xpath("(//label[text()='Active'])[4]"));
			a.click();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		}
		for (int i = 0; i <= 2; i++) {
			WebElement ver = driver.findElement(By.xpath("(//label[text()='Verified'])[2]"));
			ver.click();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		}
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//img[@data-tooltip='Less'])[2]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//input[@value='Save'])[1]")).click();
		Thread.sleep(5000);

		driver.findElement(By.xpath("(//i[text()='add'])[1]")).click();
		Thread.sleep(3000);
		driver.findElement(By.cssSelector("input#email")).sendKeys("readykaresm@gmail.com");
		Thread.sleep(1000);
		Robot robot1 = new Robot();
		robot1.keyPress(KeyEvent.VK_TAB);
		Thread.sleep(2000);
		// clicking yes from the User already exist popup
		driver.findElement(By.xpath("(//a[text()='Yes'])[1]")).click();
		Thread.sleep(3000);

//		driver.findElement(By.xpath("(//i[@class='fa fa-pencil'])[1]")).click();
//		Thread.sleep(2000);
		driver.findElement(By.xpath("(//button[text()='Continue'])[1]")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//i[text()='add'])[4]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//span[@class='selection'])[21]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='Camp Technician'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//span[@class='selection'])[24]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='Hyderabad'])[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//span[@class='selection'])[25]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='ReadykareTest_area'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//input[@value='Save'])[1]")).click();
		Thread.sleep(3000);

		// share credentials
		driver.findElement(By.cssSelector("input#q_mobile_or_email_cont")).sendKeys("readykaresm@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//a[@data-tooltip='Share Credetiatls'])[1]/img[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//input[@value='Share'])[1]")).click();
		Thread.sleep(5000);

		// adding technician unavailability.
		driver.findElement(By.xpath("(//a[text()='Camp_Technician'])[1]")).click();
		Thread.sleep(2000);
		Actions act = new Actions(driver);
		act.moveToElement(
				driver.findElement(By.xpath("(//a[@data-tooltip='Add Technician unavailability'])[1]/img[1]"))).build()
				.perform();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//a[@data-tooltip='Add Technician unavailability'])[1]/img[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input#from_date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#to_date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='28'])[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@value='Save'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//i[text()='add'])[1]")).click();
		Thread.sleep(5000);
		driver.findElement(By.cssSelector("input#email")).sendKeys("readykaresm@gmail.com");
		Thread.sleep(1000);
		Robot robot11 = new Robot();
		robot11.keyPress(KeyEvent.VK_TAB);
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//a[text()='Yes'])[1]")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//button[text()='Continue'])[1]")).click();
		Thread.sleep(2000);
		WebDriverWait save = new WebDriverWait(driver, Duration.ofSeconds(30));
		save.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("(//input[@value='Save'])[1]"))))
				.click();
		Thread.sleep(5000);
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
		// selecting Role clicking on AM Role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[1]/div/div/div/div[2]")).click();
		Thread.sleep(3000);
	}

	@AfterClass
	public void Close() {
	}
}
