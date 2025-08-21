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

public class Consummables {
	WebDriver driver = null;

	@Test
	public void Createstaffmember() throws Exception {
		Actions mo = new Actions(driver);
		mo.moveToElement(driver.findElement(By.xpath("(//a[@id='admin-masterdata-camp'])[1]"))).click().build()
				.perform();
		Thread.sleep(1000);
		mo.moveToElement(driver.findElement(By.xpath("(//a[text()='Staff Members'])[1]"))).click().build().perform();
		Thread.sleep(3000);
		driver.findElement(By.cssSelector("input#q_mobile_or_email_cont")).sendKeys("jaysudheer71@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//a[text()='Camp_Technician'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//a[@data-tooltip='Transfer Consummables'])[1]/img[1]")).click();
		Thread.sleep(2000);
		// entering transfer consummables
		driver.findElement(By.xpath("(//table[@id='example'])[1]/tbody/tr[1]/td[4]/input[1]")).sendKeys("100");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//table[@id='example'])[1]/tbody/tr[2]/td[4]/input[1]")).sendKeys("100");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//table[@id='example'])[1]/tbody/tr[3]/td[4]/input[1]")).sendKeys("100");
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//input[@value='Initiate Transfer'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the brand logo
		driver.findElement(By.xpath("(//a[@class='brand-logo'])/img[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[3]/div/div/div/div[2]")).click();
		Thread.sleep(2000);
		// accepting the consummables that are transferred from activation manager
		driver.findElement(By.xpath("(//input[@value='Accept'])[1]")).click();
		Thread.sleep(2000);
		// clicking on the consummables
		driver.findElement(By.xpath("(//a[@id='manage_consumables'])[2]")).click();
		Thread.sleep(3000);
		// updating the consummables for today
		for (int i = 0; i <= 2; i++) {
			WebElement first = driver
					.findElement(By.xpath("(//table[@id='example'])[1]/tbody[1]/tr[1]/td[1]/label[1]"));
			first.click();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			;
		}
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//input[@value='Update Inventory'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//table[@id='example'])[2]/tbody/tr[1]/td[4]/input[1]")).sendKeys("50");
		Thread.sleep(2000);
		// submit
		driver.findElement(By.xpath("(//input[@value='Submit'])[1]")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//li[@class='select2-search select2-search--inline'])[1]")).click();
		Thread.sleep(2000);
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_DOWN);
		Thread.sleep(1000);
		robot.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
		Thread.sleep(2000);
		// clicking on the brand logo
		driver.findElement(By.xpath("(//a[@class='brand-logo'])/img[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[2]/div/div/div/div[2]")).click();
		Thread.sleep(2000);
		Actions mo1 = new Actions(driver);
		mo1.moveToElement(driver.findElement(By.xpath("(//a[@id='admin-masterdata-camp'])[1]"))).click().build()
				.perform();
		Thread.sleep(1000);
		mo1.moveToElement(driver.findElement(By.xpath("(//a[text()='Staff Members'])[1]"))).click().build().perform();
		Thread.sleep(3000);
		driver.findElement(By.cssSelector("input#q_mobile_or_email_cont")).sendKeys("jaysudheer71@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//a[text()='Camp_Technician'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//a[@data-tooltip='Transfer Consummables'])[1]/img[1]")).click();
		Thread.sleep(2000);
		// entering transfer consummables
		driver.findElement(By.xpath("(//table[@id='example'])[1]/tbody/tr[3]/td[4]/input[1]")).sendKeys("100");
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//input[@value='Initiate Transfer'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the brand logo
		driver.findElement(By.xpath("(//a[@class='brand-logo'])/img[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[3]/div/div/div/div[2]")).click();
		Thread.sleep(2000);
		// accepting the consummables that are transferred from activation manager
		driver.findElement(By.xpath("(//input[@value='Accept'])[1]")).click();
		Thread.sleep(2000);
		// clicking on the consummables
		driver.findElement(By.xpath("(//a[@id='manage_consumables'])[2]")).click();
		Thread.sleep(3000);
	}

	@BeforeClass
	public void beforeClass() throws Exception {
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "\\driver\\chromedriver132.exe");
		ChromeOptions co = new ChromeOptions();
		co.addArguments("--remote-allow-origins=*");
		driver = new ChromeDriver(co);
		co.setPageLoadStrategy(PageLoadStrategy.NONE);
		driver.get("https://customer.nanohealthplan.com/users/sign_in");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		driver.findElement(By.id("user_login")).sendKeys("sunilrk@nh.com");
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
	public void afterClass() {
	}

}
