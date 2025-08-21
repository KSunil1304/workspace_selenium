package ReadyKare;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class AM_Unassigned_Camps {
	WebDriver driver = null;

	@Test(priority = 0)
	public void AMUnassignedcamps() throws Exception {
		driver.findElement(By.xpath("(//a[@id='unassigned-camps'])[2]")).click();
		Thread.sleep(2000);
		// seleecting the city from dropdown
		driver.findElement(By.xpath("(//label[text()='City'])[1]/following-sibling::span[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='Hyderabad'])[1]")).click();
		Thread.sleep(1000);
		// selecting the cluster
//				driver.findElement(By.xpath("(//span[@class='selection'])[2]")).click();
//				Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='ReadykareTest_area'])[1]")).click();
		Thread.sleep(1000);
		// selecting the status
		driver.findElement(By.xpath("(//span[@class='selection'])[3]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//li[text()='Assigned'])[1]")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// download
		// driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[1]/i")).click();
		// Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
		Thread.sleep(3000);

		// selecting the status
		driver.findElement(By.xpath("(//span[@class='selection'])[3]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//li[text()='Assigned'])[1]")).click();
		Thread.sleep(1000);
		// selecting the start and end date
		driver.findElement(By.cssSelector("input#q_screening_start_date_gteq")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='1'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#q_screening_start_date_lteq")).click();
		Thread.sleep(2000);
//		// prev month
//		driver.findElement(By.xpath("(//button[@class='month-prev'])[2]")).click();
//		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[2]")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// download
//		driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[1]/i")).click();
//		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
		Thread.sleep(5000);

		// all
		// selecting the city
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='All'])[1]")).click();
		Thread.sleep(1000);
		// selecting the status
		driver.findElement(By.xpath("(//span[@class='selection'])[3]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='Cancelled'])[1]")).click();
		Thread.sleep(1000);
		// selecting the start and end date
		driver.findElement(By.cssSelector("input#q_screening_start_date_gteq")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='1'])[1]")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// download
//				driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[1]/i")).click();
//				Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
		Thread.sleep(5000);
	}

	@Test(priority = 1)
	public void ASMUnassignedcamps() throws Exception {
		// clicking on the brand logo
		driver.findElement(By.xpath("(//a[@class='brand-logo'])[1]/img[1]")).click();
		Thread.sleep(2000);
		// selecting Role clicking on ASM Role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[2]/div/div/div/div[2]")).click();
		Thread.sleep(5000);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("(//a[@id='unassigned-camps'])[2]"))))
				.click();
		// driver.findElement(By.xpath("(//a[@id='unassigned-camps'])[2]")).click();
		// seleecting the city from dropdown
		driver.findElement(By.xpath("(//label[text()='City'])[1]/following-sibling::span[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='Hyderabad'])[1]")).click();
		Thread.sleep(1000);
		// selecting the cluster
//				driver.findElement(By.xpath("(//span[@class='selection'])[2]")).click();
//				Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='ReadykareTest_area'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='Assigned'])[1]")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		Actions down = new Actions(driver);
		down.moveToElement(driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[1]/i[1]"))).build().perform();
		Thread.sleep(2000);
		down.moveToElement(driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[1]/i[1]"))).click().build()
				.perform();
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
		Thread.sleep(2000);

		// from date
		driver.findElement(By.cssSelector("input#q_screening_start_date_gteq")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		Thread.sleep(1000);
		// to date
		driver.findElement(By.cssSelector("input#q_screening_start_date_lteq")).click();
		Thread.sleep(1000);
//		driver.findElement(By.xpath("(//button[@class='month-prev'])[2]")).click();
//		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[1]/i[1]")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
		Thread.sleep(2000);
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
		driver.close();
	}

}
