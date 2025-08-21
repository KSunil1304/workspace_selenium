package TeleCaller;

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
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class RegisteringNewLead {
	WebDriver driver = null;

	@Test(priority = 0)

	public void RegisteringNewLead() throws Exception {
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("(//a[@data-tooltip='New Lead'])[1]/img"))).build().perform();
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.xpath("(//a[@data-tooltip='New Lead'])[1]/img"))).click().build()
				.perform();
		Thread.sleep(3000);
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
		driver.findElement(By.cssSelector("input#first_name:nth-of-type(1)")).sendKeys("Cucumber");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#lst_name:nth-of-type(1)")).sendKeys("Lead");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#age:nth-of-type(1)")).sendKeys("25");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//span[@class='selection'])[5]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//li[text()='IN'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#nmbr:nth-of-type(1)")).sendKeys("8765550782");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		WebElement neww = driver.findElement(By.xpath("(//label[text()='New'])[1]"));
		neww.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//span[@class='selection'])[8]")).click();
		Thread.sleep(1000);
		Robot robot2 = new Robot();
		for (int i = 0; i <= 1; i++) {
			robot2.keyPress(KeyEvent.VK_DOWN);
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		}
		Thread.sleep(1000);
		robot2.keyPress(KeyEvent.VK_ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		WebElement three = driver.findElement(By.xpath("(//label[text()='3'])[1]"));
		three.click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#update_submit")).click();
		Thread.sleep(3000);

//		// stage selection from dropdown
//		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("(//li[text()='Stage1'])[1]")).click();
//		Thread.sleep(2000);

		// mouse hover on the patient s name
		Actions action1 = new Actions(driver);
		action1.moveToElement(driver.findElement(By.xpath("(//td[@class='lead_card'])/div[1]"))).build().perform();
		Thread.sleep(1000);
	}

	@Test(priority = 1)
	public void EditLead() throws Exception {
		Thread.sleep(1000);

		Actions edit = new Actions(driver);
		edit.moveToElement(driver.findElement(By.xpath("(//a[@data-tooltip='Edit Lead'])[1]/i"))).build().perform();
		Thread.sleep(1000);
		edit.moveToElement(driver.findElement(By.xpath("(//a[@data-tooltip='Edit Lead'])[1]/i"))).click().build()
				.perform();
		Thread.sleep(2000);
		// mobile number
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#nmbr:nth-of-type(1)")).clear();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#nmbr:nth-of-type(1)")).sendKeys("8765556782");
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#update_submit")).click();
		Thread.sleep(3000);
	}

	@Test(priority = 2)
	public void LeadEngagementStage1() throws Exception {
		// mouse-hovering on the lead engagement
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("(//a[@data-tooltip='Lead Engagement'])[1]"))).build()
				.perform();
		Thread.sleep(1000);
		// clicking on the lead engagement
		driver.findElement(By.xpath("(//a[@data-tooltip='Lead Engagement'])[1]/img")).click();
		Thread.sleep(2000);
		// other
		driver.findElement(By.xpath("(//li[text()='Other'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#patient_engagement_detail_engagement_date")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#patient_engagement_detail_engagement_time")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//button[text()='Ok'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//span[@class='selection'])[6]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		Robot robot2 = new Robot();
		robot2.keyPress(KeyEvent.VK_DOWN);
		Thread.sleep(1000);
		robot2.keyPress(KeyEvent.VK_ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("textarea#patient_engagement_detail_notes"))
				.sendKeys("Test description in Stage1");
		Thread.sleep(1000);
		WebElement nxteng = driver.findElement(By.xpath("(//label[@for='next_engage_chk'])[1]"));
		nxteng.click();
		Thread.sleep(1000);
		// submit
		driver.findElement(By.cssSelector("input#engmtSubmitBtn")).click();
		Thread.sleep(3000);

		// clicking on the lead engagement
		driver.findElement(By.xpath("(//a[@data-tooltip='Lead Engagement'])[1]/img")).click();
		Thread.sleep(2000);
	}

	@Test(priority = 3)
	public void LeadEngagementStage2() throws Exception {
		// other
		driver.findElement(By.xpath("(//li[text()='Other'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#patient_engagement_detail_engagement_date")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#patient_engagement_detail_engagement_time")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//button[text()='Ok'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//span[@class='selection'])[6]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		Robot robot2 = new Robot();
		robot2.keyPress(KeyEvent.VK_DOWN);
		Thread.sleep(1000);
		robot2.keyPress(KeyEvent.VK_ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("textarea#patient_engagement_detail_notes"))
				.sendKeys("Test description in Stage2");
		Thread.sleep(1000);
		WebElement nxteng = driver.findElement(By.xpath("(//label[@for='next_engage_chk'])[1]"));
		nxteng.click();
		Thread.sleep(1000);
		// submit
		driver.findElement(By.cssSelector("input#engmtSubmitBtn")).click();
		Thread.sleep(3000);

		// clicking on the lead engagement
		driver.findElement(By.xpath("(//a[@data-tooltip='Lead Engagement'])[1]/img")).click();
		Thread.sleep(2000);
	}

	@Test(priority = 4)
	public void LeadEngagementStage3() throws Exception {
		// other
		driver.findElement(By.xpath("(//li[text()='Other'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#patient_engagement_detail_engagement_date")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#patient_engagement_detail_engagement_time")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//button[text()='Ok'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//span[@class='selection'])[6]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//li[text()='Follow Up'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("textarea#patient_engagement_detail_notes"))
				.sendKeys("Test description in Stage3");
		Thread.sleep(1000);
		for (int i = 0; i <= 1; i++) {
			WebElement nxteng = driver.findElement(By.xpath("(//label[@for='next_engage_chk'])[1]"));
			nxteng.click();
			Thread.sleep(1000);
		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// followup date
		driver.findElement(By.cssSelector("input#patient_engagement_detail_prfrd_followup_date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='29'])[4]")).click();
		Thread.sleep(1000);
		// followup time
		driver.findElement(By.cssSelector("input#patient_engagement_detail_prfrd_followup_time")).click();
		Thread.sleep(1000);
		// ok
		driver.findElement(By.xpath("(//button[text()='Ok'])[2]")).click();
		Thread.sleep(1000);
		// follow method
		driver.findElement(By.xpath("(//span[@class='selection'])[7]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// sms
		driver.findElement(By.xpath("(//li[text()='SMS'])[1]")).click();
		Thread.sleep(1000);

		// submit
		driver.findElement(By.cssSelector("input#engmtSubmitBtn")).click();
		Thread.sleep(3000);
		driver.navigate().refresh();
		Thread.sleep(1000);

		// clicking on the date from the dashboard
		driver.findElement(By.cssSelector("span#selected-date")).click();
		Thread.sleep(2000);
		// selecting the followup date from calendar
		driver.findElement(By.xpath("(//button[text()='29'])[1]")).click();
		Thread.sleep(2000);

		// clicking on the lead engagement
		driver.findElement(By.xpath("(//a[@data-tooltip='Lead Engagement'])[1]/img")).click();
		Thread.sleep(3000);
		// other
		driver.findElement(By.xpath("(//li[text()='Other'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("textarea#patient_engagement_detail_notes")).click();
		Thread.sleep(1000);
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);
		// closing the popup
		driver.findElement(By.cssSelector("span#patient-engagement-modal-closeBtn>i")).click();
		Thread.sleep(3000);

		// today
		driver.findElement(By.cssSelector("a#lead-today-btn")).click();
		Thread.sleep(2000);

		for (int i = 0; i <= 2; i++) {
			driver.findElement(By.xpath("(//a[@id='lead-next-btn'])[1]")).click();
			Thread.sleep(1000);
		}
		Thread.sleep(1000);
		for (int i = 0; i <= 2; i++) {
			driver.findElement(By.xpath("(//a[@id='lead-prev-btn'])[1]")).click();
			Thread.sleep(1000);
		}
		Thread.sleep(1000);

	}

	@BeforeTest
	public void Login() throws Exception {
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "\\driver\\chromedriver130.exe");
		ChromeOptions co = new ChromeOptions();
		co.addArguments("--remote-allow-origins=*");
		driver = new ChromeDriver(co);
		co.setPageLoadStrategy(PageLoadStrategy.NONE);
		driver.get("https://customer.nanohealthplan.com/users/sign_in");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		driver.findElement(By.id("user_login")).sendKeys("sunilcm@gmail.com"); //9499490439
		Thread.sleep(1000);
		driver.findElement(By.id("user_password")).sendKeys("Demo@1234");
		Thread.sleep(2000);
		driver.findElement(By.name("commit")).click();
		Thread.sleep(3000);
		// selecting Role clicking on Tele-caller Role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[10]/div/div/div/div[2]")).click();
		Thread.sleep(4000);
	}

	@AfterTest
	public void close() {
		driver.quit();
	}

}
