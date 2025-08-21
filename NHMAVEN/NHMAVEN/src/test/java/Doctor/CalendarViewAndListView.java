package Doctor;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class CalendarViewAndListView {

	WebDriver driver;

	@Test(priority = 0)
	public void Calendarview() throws Exception {
		// clicking on the calenderin dashboard
		driver.findElement(By.cssSelector("span#date_filter")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='1'])[1]")).click();
		Thread.sleep(3000);
		driver.findElement(By.cssSelector("span#date_filter")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		Thread.sleep(2000);

		// Calendar view
		driver.findElement(By.xpath("//a[text()='Calendar View']")).click();
		Thread.sleep(2000);
		Robot robot1 = new Robot();
		robot1.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		Robot robot11 = new Robot();
		robot11.keyPress(KeyEvent.VK_PAGE_UP);
		Thread.sleep(1000);
		// week view
		driver.findElement(By.xpath("//button[text()='Week']")).click();
		Thread.sleep(2000);
		Robot robot2 = new Robot();
		robot2.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);
		Robot robot22 = new Robot();
		robot22.keyPress(KeyEvent.VK_PAGE_UP);
		Thread.sleep(2000);
		// month
		driver.findElement(By.xpath("//button[text()='Month']")).click();
		Thread.sleep(2000);
		Robot robot3 = new Robot();
		robot3.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);
		Robot robot33 = new Robot();
		robot33.keyPress(KeyEvent.VK_PAGE_UP);
		Thread.sleep(5000);
		// clicking on the my calendar
		driver.findElement(By.xpath("(//ul[@class='row '])[1]/li[1]/a[1]")).click();
		Thread.sleep(3000);
		// clicking on today
		driver.findElement(By.xpath("(//a[text()='Today'])[1]")).click();
		Thread.sleep(3000);
		for (int i = 0; i <= 2; i++) {
			driver.findElement(By.xpath("(//a[text()=' < '])[1]")).click();
			Thread.sleep(1000);
		}
		for (int i = 0; i <= 2; i++) {
			driver.findElement(By.xpath("(//a[text()=' > '])[1]")).click();
			Thread.sleep(1000);
		}
	}

	@Test(priority = 1)
	public void Listview() throws Exception {
		// clicking on the list view
//		driver.findElement(By.xpath("//button[text()='List View']")).click();
//		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Day']")).click(); // day
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[text()='Week']")).click(); // week
		Thread.sleep(3000);
		// driver.findElement(By.xpath("//a[text()='Month']")).click(); //month
		driver.findElement(By.xpath("//a[text()='Month']")).click(); // month
		Thread.sleep(5000);

		// clicking on the all
		Actions all = new Actions(driver);
		all.moveToElement(driver.findElement(By.xpath("(//a[@data-tooltip='All Appointments'])[1]/img[1]"))).build()
				.perform();
		Thread.sleep(2000);

		WebDriverWait all1 = new WebDriverWait(driver, Duration.ofSeconds(30));
		all1.until(ExpectedConditions
				.visibilityOf(driver.findElement(By.xpath("(//a[@data-tooltip='All Appointments'])[1]/img[1]"))))
				.click();
		Thread.sleep(2000);

		// clicking on the doctor apts
		Actions drapt = new Actions(driver);
		drapt.moveToElement(driver.findElement(By.xpath("(//a[@data-tooltip='Doctor Appointments'])[1]/img[1]")))
				.build().perform();
		Thread.sleep(2000);

		WebDriverWait drapt1 = new WebDriverWait(driver, Duration.ofSeconds(30));
		drapt1.until(ExpectedConditions
				.visibilityOf(driver.findElement(By.xpath("(//a[@data-tooltip='Doctor Appointments'])[1]/img[1]"))))
				.click();
		Thread.sleep(2000);

		// clicking on the op apts
		Actions opapt = new Actions(driver);
		opapt.moveToElement(driver.findElement(By.xpath("(//a[@data-tooltip='OP Appointments'])[1]/img[1]"))).build()
				.perform();
		Thread.sleep(2000);

		WebDriverWait opapt1 = new WebDriverWait(driver, Duration.ofSeconds(30));
		opapt1.until(ExpectedConditions
				.visibilityOf(driver.findElement(By.xpath("(//a[@data-tooltip='OP Appointments'])[1]/img[1]"))))
				.click();
		Thread.sleep(2000);

		// clicking on the ip apts
		Actions ipapt = new Actions(driver);
		ipapt.moveToElement(driver.findElement(By.xpath("(//a[@data-tooltip='IP Appointments'])[1]/img[1]"))).build()
				.perform();
		Thread.sleep(2000);

		WebDriverWait ipapt1 = new WebDriverWait(driver, Duration.ofSeconds(30));
		ipapt1.until(ExpectedConditions
				.visibilityOf(driver.findElement(By.xpath("(//a[@data-tooltip='IP Appointments'])[1]/img[1]"))))
				.click();
		Thread.sleep(2000);

		driver.findElement(By.xpath("//a[text()='Month']")).click(); // month
		Thread.sleep(5000);

	}

	@Test(priority = 2)
	public void Filters() throws Exception {
		// filters
		WebDriverWait filterclick = new WebDriverWait(driver, Duration.ofSeconds(30));
		filterclick.until(
				ExpectedConditions.visibilityOf(driver.findElement(By.xpath("/html/body/main/div/div[2]/div[2]/div"))))
				.click();
		Thread.sleep(3000);
//		// apt id
//		driver.findElement(By.id("q_appointment_id_cont")).sendKeys("266996");
//		Thread.sleep(1000);
//		// search
//		driver.findElement(By.xpath("//input[@name='commit']")).click();
//		Thread.sleep(2000);
//		// reset
//		driver.findElement(By.xpath("//a[text()='Reset']")).click();
//		Thread.sleep(2000);
		// name
		driver.findElement(By.id("q_patient_master_frst_nm_or_patient_master_lst_nm_cont")).sendKeys("cucum");
		Thread.sleep(1000);
		// search
		WebDriverWait search = new WebDriverWait(driver, Duration.ofSeconds(30));
		search.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("(//input[@value='Search'])[1]"))))
				.click();
		Thread.sleep(10000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(3000);
		// reg.id
		// driver.findElement(By.id("q_patient_master_ptnt_rgstrtn_id_cont")).sendKeys("NH1674282571888");
		// Thread.sleep(1000);
		// search
//		driver.findElement(By.xpath("//input[@name='commit']")).click();
//		Thread.sleep(3000);
//		// reset
//		driver.findElement(By.xpath("//a[text()='Reset']")).click();
//		Thread.sleep(3000);
		// filters
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div[2]/div")).click();
		Thread.sleep(1000);
	}

	@Test(priority = 3)
	public void HeadermousehoveringOPList() throws Exception {

		// Oplist
		// mouse-hovering to the oplist
		Actions op = new Actions(driver);
		op.moveToElement(driver.findElement(By.cssSelector("a#doctor-oplist"))).click().build().perform();
		Thread.sleep(1000);
		op.moveToElement(driver.findElement(By.xpath("(//a[text()='NH_OP'])[2]"))).click().build().perform();
		Thread.sleep(5000);
		// searching with name
		driver.findElement(By.cssSelector("input#q_frst_nm_or_lst_nm_cont")).sendKeys("sunil");
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
		Thread.sleep(3000);
	}

	@Test(priority = 4)
	public void HeadermousehoveringIPList() throws Exception {
		// iplist
		// mouse-hovering to the iplist
		Actions ip = new Actions(driver);
		ip.moveToElement(driver.findElement(By.cssSelector("a#doctor-iplist"))).click().build().perform();
		Thread.sleep(1000);
		ip.moveToElement(driver.findElement(By.xpath("(//a[text()='NH_IP'])[2]"))).click().build().perform();
		Thread.sleep(5000);
		// searching with name
		driver.findElement(By.cssSelector("input#q_frst_nm_or_lst_nm_cont")).sendKeys("ip");
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
		Thread.sleep(3000);
	}

	@Test(priority = 4)
	public void HeadermousehoveringMyPatients() throws Exception {
		// clicking on the mypatients
		driver.findElement(By.cssSelector("a#doctor-careteam")).click();
		Thread.sleep(3000);
		// searching with name
		driver.findElement(By.cssSelector("input#q_frst_nm_or_lst_nm_cont")).sendKeys("sunil");
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
		Thread.sleep(3000);
	}

	@Test(priority = 5)
	public void HeadermousehoveringECGReadings() throws Exception {
		// ecg overread
		driver.findElement(By.xpath("//ul[@class='row ']/li[5]/a[1]")).click();
		Thread.sleep(3000);
		//
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//li[text()='Requested'])[1]")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
		Thread.sleep(3000);
		// completed
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//li[text()='Completed'])[1]")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
		Thread.sleep(3000);
	}

	@BeforeClass
	public void login() throws Exception {
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "\\driver\\chromedriver133.exe");
		ChromeOptions co = new ChromeOptions();
		co.addArguments("--remote-allow-origins=*");
		driver = new ChromeDriver(co);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://customer.nanohealthplan.com/users/sign_in");
		driver.manage().window().maximize();
		driver.findElement(By.id("user_login")).sendKeys("doctor1@nh.com");
		driver.findElement(By.id("user_password")).sendKeys("Chakra@1");
		Thread.sleep(1000);
		driver.findElement(By.name("commit")).click();
		Thread.sleep(2000);
	}

	@AfterClass
	public void quit() {
		driver.quit();
	}
}
