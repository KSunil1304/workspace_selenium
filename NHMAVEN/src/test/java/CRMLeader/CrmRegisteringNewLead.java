package CRMLeader;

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

public class CrmRegisteringNewLead {
	WebDriver driver = null;

	@Test(priority = 0)
	public void LeadRegistration() throws Exception {
		// clicking on the leads
		driver.findElement(By.cssSelector("a#admin-leads")).click();
		Thread.sleep(3000);
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("(//a[@data-tooltip='New Lead'])[1]/img"))).build().perform();
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.xpath("(//a[@data-tooltip='New Lead'])[1]/img"))).click().build()
				.perform();
		Thread.sleep(5000);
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
		driver.findElement(By.cssSelector("input#first_name:nth-of-type(1)")).sendKeys("Cucumlead");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#lst_name:nth-of-type(1)")).sendKeys("Crm");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#age:nth-of-type(1)")).sendKeys("27");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//span[@class='selection'])[5]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//li[text()='IN'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#nmbr:nth-of-type(1)")).sendKeys("8755551782");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//input[@placeholder='Email Id'])[1]")).sendKeys("Cucumleadcrm@gmail.com");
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
		Thread.sleep(5000);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// mouse hover on the patient s name
		Actions action1 = new Actions(driver);
		action1.moveToElement(driver.findElement(By.xpath("(//table[@id='example'])[1]/tbody/tr[1]/td[3]/div"))).build()
				.perform();
		Thread.sleep(3000);
	}

	@Test(priority = 1)
	public void EditLead() throws Exception {
		Thread.sleep(1000);

		Actions edit = new Actions(driver);
		edit.moveToElement(driver.findElement(By.xpath("(//table[@id='example'])[1]/tbody/tr[1]/td[5]/a[3]/i"))).build()
				.perform();
		Thread.sleep(1000);
		edit.moveToElement(driver.findElement(By.xpath("(//table[@id='example'])[1]/tbody/tr[1]/td[5]/a[3]/i"))).click()
				.build().perform();
		Thread.sleep(2000);
		// mobile number
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#nmbr:nth-of-type(1)")).clear();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#nmbr:nth-of-type(1)")).sendKeys("9765551782");
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#update_submit")).click();
		Thread.sleep(3000);

		// mouse hovering on the owner
		Actions owner = new Actions(driver);
		owner.moveToElement(driver.findElement(By.xpath("(//table[@id='example'])[1]/tbody/tr[1]/td[5]/a[2]/img")))
				.build().perform();
		Thread.sleep(1000);
		owner.moveToElement(driver.findElement(By.xpath("(//table[@id='example'])[1]/tbody/tr[1]/td[5]/a[2]/img")))
				.click().build().perform();
		Thread.sleep(3000);
		//
		driver.findElement(By.xpath("(//span[@class='selection'])[3]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//li[text()='Sunil Cm'])[1]")).click();
		Thread.sleep(1000);
		// submit
		driver.findElement(By.xpath("(//input[@value='Submit'])[1]")).click();
		Thread.sleep(3000);

		// stage dropdown
		driver.findElement(By.xpath("(//span[@class='selection'])[2]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//li[text()='Stage2'])[1]")).click();
		Thread.sleep(3000);

	}

	@Test(priority = 2)
	public void OwnerAssing() throws Exception {
		// from-date
		driver.findElement(By.cssSelector("input#q_prfrd_followup_date_time_gteq")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		Thread.sleep(1000);
		// to-date
		driver.findElement(By.cssSelector("input#q_prfrd_followup_date_time_lteq")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);

		// clicking on the patient checkbox
		WebElement patcb = driver.findElement(By.xpath("(//table[@id='example'])[1]/tbody/tr[1]/td[1]/label"));
		patcb.click();
		Thread.sleep(1000);
		// clicking on the checkbox on the table header
		WebElement headcb = driver.findElement(By.xpath("(//table[@id='example'])[1]/thead/tr/th[1]/label"));
		headcb.click();
		Thread.sleep(1000);
		// clicking on the assign owner
		driver.findElement(By.xpath("(//button[text()='Assign Owner'])[1]")).click();
		Thread.sleep(2000);
		// clicking on the owner dropdown
		driver.findElement(By.xpath("(//span[@class='selection'])[3]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='Sunil Cm'])[1]")).click();
		Thread.sleep(1000);
		// clicking on the assign button
		driver.findElement(By.xpath("(//input[@value='Assign'])[1]")).click();
		Thread.sleep(3000);

	}

	@Test(priority = 3)
	public void OwnerFilters() throws Exception {
		// clicking on the leads
		driver.findElement(By.cssSelector("a#admin-leads")).click();
		Thread.sleep(2000);
		// clicking on the owner dropdown
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//li[text()='Sunil Cm'])[1]")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
		Thread.sleep(3000);

		// from-date
		driver.findElement(By.cssSelector("input#q_prfrd_followup_date_time_gteq")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='1'])[1]")).click();
		Thread.sleep(1000);
		// to-date
		driver.findElement(By.cssSelector("input#q_prfrd_followup_date_time_lteq")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[2]")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
		Thread.sleep(3000);
	}

	@BeforeClass
	public void Login() throws Exception {
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "\\driver\\chromedriver127.exe");
		ChromeOptions co = new ChromeOptions();
		co.addArguments("--remote-allow-origins=*");
		driver = new ChromeDriver(co);
		co.setPageLoadStrategy(PageLoadStrategy.NONE);
		driver.get("https://customer.nanohealthplan.com/users/sign_in");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		driver.findElement(By.id("user_login")).sendKeys("sunilcm@gmail.com"); //9499490439
		Thread.sleep(1000);
		driver.findElement(By.id("user_password")).sendKeys("Demo@1234"); //Demo@123
		Thread.sleep(2000);
		driver.findElement(By.name("commit")).click();
		Thread.sleep(3000);
		// selecting Role clicking on CRM Leader role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[1]/div/div/div/div[2]")).click();
		Thread.sleep(3000);
	}

	@AfterClass
	public void afterClass() {
	}
}
