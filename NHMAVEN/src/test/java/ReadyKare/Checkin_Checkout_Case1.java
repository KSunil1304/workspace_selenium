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
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Checkin_Checkout_Case1 {
	WebDriver driver = null;

	@Test(priority = 0)
	public void Campcreate() throws Exception {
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
		driver.findElement(By.xpath("(//span[@class='selection'])[3]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='Case1'])[1]")).click();
		Thread.sleep(1000);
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
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		Thread.sleep(1000);
		// to date
		driver.findElement(By.cssSelector("input#q_screening_start_date_lteq")).click();
		Thread.sleep(1000);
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

		// clicking on the add patient
		Actions pat = new Actions(driver);
		pat.moveToElement(driver.findElement(By.xpath("(//a[@data-tooltip='Add Patient'])[1]/img"))).build().perform();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//a[@data-tooltip='Add Patient'])[1]/img")).click();
		Thread.sleep(1000);
		// selecting the title
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		Thread.sleep(1000);
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_DOWN);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		Robot robot1 = new Robot();
		robot1.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(1000);
		// firstname
		driver.findElement(By.xpath("(//input[@id='first_name'])[1]")).sendKeys("Test");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// lastname
		driver.findElement(By.xpath("(//input[@id='lst_name'])[1]")).sendKeys("Camppatient");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// age
		driver.findElement(By.xpath("(//input[@id='age'])[1]")).sendKeys("45");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// phone
		driver.findElement(By.xpath("(//input[@id='nmbr'])[1]")).sendKeys("8790098500");
		Thread.sleep(2000);
		Robot tab = new Robot();
		tab.keyPress(KeyEvent.VK_TAB);
		Thread.sleep(1000);
		// submit
		driver.findElement(By.cssSelector("input#update_submit")).click();
		Thread.sleep(30000);
		// enter the otp and verify the patient
		driver.findElement(By.xpath("(//input[@value='Submit'])[2]")).click();
		Thread.sleep(5000);
		// edit the patient and change the number
		driver.findElement(By.xpath("(//a[@data-tooltip='Edit Profile'])/i[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//input[@id='nmbr'])[1]")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//input[@id='nmbr'])[1]")).sendKeys("8790098543");
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#update_submit")).click();
		Thread.sleep(1000);
		// adding mail
		driver.findElement(By.xpath("(//input[@id='email'])[1]")).sendKeys("camppat543@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input#update_submit")).click();
		Thread.sleep(5000);

		Actions form = new Actions(driver);
		form.moveToElement(driver.findElement(By.xpath("(//a[@data-tooltip='Scoring Algorithm Check'])[2]"))).build()
				.perform();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//a[@data-tooltip='Scoring Algorithm Check'])[2]")).click();
		Thread.sleep(2000);
		WebElement no1 = driver.findElement(By.xpath("(//label[text()='No'])[1]"));
		no1.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		WebElement yes1 = driver.findElement(By.xpath("(//label[text()='Yes'])[2]"));
		yes1.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(
				By.xpath("/html/body/main/div/div[2]/form/div[1]/div/ul/li/div[2]/div[2]/div[2]/div[1]/input"))
				.sendKeys("120");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(
				By.xpath("/html/body/main/div/div[2]/form/div[1]/div/ul/li/div[2]/div[2]/div[2]/div[2]/input"))
				.sendKeys("90");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		WebElement post = driver.findElement(By.xpath("(//label[text()='Post Meal'])[1]"));
		post.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("/html/body/main/div/div[2]/form/div[1]/div/ul/li/div[2]/div[4]/div[2]/input"))
				.sendKeys("100");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("/html/body/main/div/div[2]/form/div[1]/div/ul/li/div[2]/div[5]/div[2]/input"))
				.sendKeys("100");
		Thread.sleep(2000);
		// submit
		driver.findElement(By.cssSelector("input#update_submit")).click();
		Thread.sleep(3000);
		driver.findElement(By.cssSelector("div#call_score_engine")).click();
		Thread.sleep(2000);
		// submit
		driver.findElement(By.cssSelector("input#update_submit")).click();
		Thread.sleep(3000);
		Robot pgdwn = new Robot();
		pgdwn.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("a#patientHistoryBtn")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//span[text()='Scoring Algorithm Check'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//a[@data-tooltip='Print'])[2]/img[1]")).click();
		Thread.sleep(3000);
		// clicking on the camps list
		driver.findElement(By.xpath("(//a[@id='admin-camp-list'])[2]")).click();
		Thread.sleep(3000);
		// from date
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#q_screening_start_date_gteq")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		Thread.sleep(1000);
		// to date
		driver.findElement(By.cssSelector("input#q_screening_start_date_lteq")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		Thread.sleep(1000);
		// clicking on the search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the camp
		driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])/div[1]")).click();
		Thread.sleep(2000);
		// enter
		driver.findElement(By.xpath("(//a[text()='Enter'])[1]")).click();
		Thread.sleep(2000);
		// status
		driver.findElement(By.xpath("(//a[@data-tooltip='Status'])[1]/img[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//i[@data-tooltip='Refresh'])[1]")).click();
		Thread.sleep(2000);
		// ok
		driver.findElement(By.xpath("(//input[@value='OK'])[1]")).click();
		Thread.sleep(2000);
		// clicking on the checkout button
		driver.findElement(By.cssSelector("a.btn.green.btn-loader.right")).click();
		Thread.sleep(2000);
		// no.of.patients
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div[1]/div/div[1]/div[2]/input")).sendKeys("1");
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
		// yes
		driver.findElement(By.xpath("(//a[text()='Yes'])[1]")).click();
		Thread.sleep(3000);
//				// clicking on the camp
//				driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])/div[1]")).click();
//				Thread.sleep(2000);

		// clicking on the brand logo
		driver.findElement(By.xpath("(//a[@class='brand-logo'])[1]/img[1]")).click();
		Thread.sleep(2000);
		// clicking on the AM/PM role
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
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		Thread.sleep(1000);
		// clicking on the search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the camp
		driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])/div[1]")).click();
		Thread.sleep(2000);
		// enter
		driver.findElement(By.xpath("(//a[text()='Enter'])[1]")).click();
		Thread.sleep(2000);
		// clicking on the checkin button
		driver.findElement(By.xpath("(//a[text()='Checkin'])[1]")).click();
		Thread.sleep(2000);
		// yes
		driver.findElement(By.xpath("(//input[@value='Yes'])[1]")).click();
		Thread.sleep(4000);
		driver.findElement(By.xpath("(//a[@class='brand-logo'])[1]/img[1]")).click();
		Thread.sleep(2000);
		// clicking on the CampTechnician role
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
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		Thread.sleep(1000);
		// clicking on the search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the camp
		driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])/div[1]")).click();
		Thread.sleep(2000);
		// enter
		driver.findElement(By.xpath("(//a[text()='Enter'])[1]")).click();
		Thread.sleep(3000);
		// adding another patient
		driver.findElement(By.xpath("(//a[@data-tooltip='Add Patient'])[1]/img")).click();
		Thread.sleep(1000);
		// selecting the title
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		Thread.sleep(1000);
		Robot mr = new Robot();
		mr.keyPress(KeyEvent.VK_DOWN);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		Robot mr1 = new Robot();
		mr1.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(1000);
		// firstname
		driver.findElement(By.xpath("(//input[@id='first_name'])[1]")).sendKeys("Test");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// lastname
		driver.findElement(By.xpath("(//input[@id='lst_name'])[1]")).sendKeys("Camppatienttwo");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// age
		driver.findElement(By.xpath("(//input[@id='age'])[1]")).sendKeys("55");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// submit
		driver.findElement(By.cssSelector("input#update_submit")).click();
		Thread.sleep(4000);
		// closing otp popup
		driver.findElement(By.xpath("(//div[@id='invoice_modal'])[1]/div/div[1]/span[1]/i[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//a[@id='admin-camp-list'])[2]")).click();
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
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		Thread.sleep(1000);
		// clicking on the search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the camp
		driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])/div[1]")).click();
		Thread.sleep(2000);
		// enter
		driver.findElement(By.xpath("(//a[text()='Enter'])[1]")).click();
		Thread.sleep(3000);
		// searching patient with name
		driver.findElement(By.xpath("(//input[@id='q_frst_nm_or_lst_nm_cont'])[1]")).sendKeys("camp");
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//a[text()='Test Camppatient'])[2]")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//a[@id='admin-camp-list'])[2]")).click();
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
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		Thread.sleep(1000);
		// clicking on the search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the camp
		driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])/div[1]")).click();
		Thread.sleep(2000);
		// enter
		driver.findElement(By.xpath("(//a[text()='Enter'])[1]")).click();
		Thread.sleep(3000);
		// checkout
		driver.findElement(By.xpath("(//a[text()='Checkout'])[1]")).click();
		Thread.sleep(2000);
		// no.of.patients
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div[1]/div/div[1]/div[2]/input")).sendKeys("2");
		Thread.sleep(1000);
		for (int i = 0; i <= 2; i++) {
			WebElement asm = driver.findElement(By.xpath("(//label[text()='ASM'])[1]"));
			asm.click();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		}
		Thread.sleep(5000);
		try {
			// submit
			driver.findElement(By.cssSelector("input#update_submit")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			// TODO: handle exception
		}
		// yes
		driver.findElement(By.xpath("(//a[text()='Yes'])[1]")).click();
		Thread.sleep(3000);
		// from date
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#q_screening_start_date_gteq")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		Thread.sleep(1000);
		// to date
		driver.findElement(By.cssSelector("input#q_screening_start_date_lteq")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		Thread.sleep(1000);
		// clicking on the search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the camp
		driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])/div[1]")).click();
		Thread.sleep(2000);
		// enter
		driver.findElement(By.xpath("(//a[text()='Enter'])[1]")).click();
		Thread.sleep(3000);
		Actions cmp = new Actions(driver);
		cmp.moveToElement(driver.findElement(
				By.xpath("/html/body/main/div/div[2]/div/div[2]/div/form/div/div[4]/div/div/div/a[2]/img"))).build()
				.perform();
		Thread.sleep(2000);

		driver.findElement(By.xpath("(//a[@class='brand-logo'])[1]/img[1]")).click();
		Thread.sleep(2000);
		// clicking on the AM/PM role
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
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		Thread.sleep(1000);
		// clicking on the search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the camp
		driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])/div[1]")).click();
		Thread.sleep(2000);
		// enter
		driver.findElement(By.xpath("(//a[text()='Enter'])[1]")).click();
		Thread.sleep(3000);
		Actions cmp1 = new Actions(driver);
		cmp1.moveToElement(driver.findElement(
				By.xpath("/html/body/main/div/div[2]/div/div[2]/div/form/div/div[4]/div/div/div/a[2]/img"))).build()
				.perform();
		Thread.sleep(2000);

		driver.findElement(By.xpath("(//a[@class='brand-logo'])[1]/img[1]")).click();
		Thread.sleep(2000);
		// clicking on the ASM role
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
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		Thread.sleep(1000);
		// clicking on the search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the camp
		driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])/div[1]")).click();
		Thread.sleep(3000);
	}

//		// from date
//		Thread.sleep(1000);
//		driver.findElement(By.cssSelector("input#q_screening_start_date_gteq")).click();
//		Thread.sleep(1000);
////		// clicking on the month
////		driver.findElement(By.xpath("(//div[@class='select-wrapper select-month'])[1]/input[1]")).click();
////		Thread.sleep(1000);
////		driver.findElement(By.xpath("(//li/span[text()='March'])[1]")).click();
////		Thread.sleep(1000);
//		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
//		Thread.sleep(1000);
//		// to date
//		driver.findElement(By.cssSelector("input#q_screening_start_date_lteq")).click();
//		Thread.sleep(1000);
////		// clicking on the month
////		driver.findElement(By.xpath("(//div[@class='select-wrapper select-month'])[2]/input[1]")).click();
////		Thread.sleep(1000);
////		driver.findElement(By.xpath("(//li/span[text()='March'])[2]")).click();
////		Thread.sleep(1000);
//		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
//		Thread.sleep(1000);
//		// clicking on the search
//		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
//		Thread.sleep(3000);
//
//		// clicking on the download icon
//		driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[1]/i")).click();
//		Thread.sleep(2000);
//		// clicking on the camp
//		driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])/div[1]")).click();
//		Thread.sleep(2000);
//		// clicking on the enter button
//		driver.findElement(By.xpath("(//a[text()='Enter'])[1]")).click();
//		Thread.sleep(2000);
//		// mouse hovering on the add patient icon after checkout
//		Actions action1 = new Actions(driver);
//		action1.moveToElement(driver.findElement(By.xpath("(//a[@class='tooltipped btn-loader'])/img[1]"))).build()
//				.perform();
//		Thread.sleep(2000);
//
//		// searching patient with filters
//		driver.findElement(By.xpath("(//input[@id='q_frst_nm_or_lst_nm_cont'])[1]")).sendKeys("Test");
//		Thread.sleep(1000);
//		// search
//		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
//		Thread.sleep(3000);
//		// closing the alert
//		driver.findElement(By.xpath("(//span[@class='modal-close nh_close btn-floating'])[1]/i")).click();
//		Thread.sleep(2000);
//
//		// clicking on the logo and selecting the Activation_manager/Program_manager
//		// clicking on the brand logo
//		driver.findElement(By.xpath("//a[@class='brand-logo']/img")).click();
//		Thread.sleep(2000);
//		// clickin on the Activation_manager role
//		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[2]/div/div/div/div[2]")).click();
//		Thread.sleep(2000);
//		// from date
//		Thread.sleep(1000);
//		driver.findElement(By.cssSelector("input#q_screening_start_date_gteq")).click();
//		Thread.sleep(1000);
////		// clicking on the month
////		driver.findElement(By.xpath("(//div[@class='select-wrapper select-month'])[1]/input[1]")).click();
////		Thread.sleep(1000);
////		driver.findElement(By.xpath("(//li/span[text()='March'])[1]")).click();
////		Thread.sleep(1000);
//		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
//		Thread.sleep(1000);
//		// to date
//		driver.findElement(By.cssSelector("input#q_screening_start_date_lteq")).click();
//		Thread.sleep(1000);
////		// clicking on the month
////		driver.findElement(By.xpath("(//div[@class='select-wrapper select-month'])[2]/input[1]")).click();
////		Thread.sleep(1000);
////		driver.findElement(By.xpath("(//li/span[text()='March'])[2]")).click();
////		Thread.sleep(1000);
//		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
//		Thread.sleep(1000);
//		// clicking on the search
//		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
//		Thread.sleep(3000);
//		// clicking on the camp
//		driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])/div[1]")).click();
//		Thread.sleep(2000);
//		// clicking on the enter button
//		driver.findElement(By.xpath("(//a[text()='Enter'])[1]")).click();
//		Thread.sleep(2000);
//		// mouse hovering on the add patient icon after checkout
//		Actions ptnm = new Actions(driver);
//		ptnm.moveToElement(driver.findElement(By.xpath("(//a[@class='tooltipped btn-loader'])/img[1]"))).build()
//				.perform();
//		Thread.sleep(2000);
//
//		// clicking on the logo and selecting the ASM
//		// clicking on the brand logo
//		driver.findElement(By.xpath("//a[@class='brand-logo']/img")).click();
//		Thread.sleep(2000);
//		// clickin on the Activation_manager role
//		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[1]/div/div/div/div[2]")).click();
//		Thread.sleep(2000);
//		// from date
//		Thread.sleep(1000);
//		driver.findElement(By.cssSelector("input#q_screening_start_date_gteq")).click();
//		Thread.sleep(1000);
////		// clicking on the month
////		driver.findElement(By.xpath("(//div[@class='select-wrapper select-month'])[1]/input[1]")).click();
////		Thread.sleep(1000);
////		driver.findElement(By.xpath("(//li/span[text()='March'])[1]")).click();
////		Thread.sleep(1000);
//		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
//		Thread.sleep(1000);
//		// to date
//		driver.findElement(By.cssSelector("input#q_screening_start_date_lteq")).click();
//		Thread.sleep(1000);
////		// clicking on the month
////		driver.findElement(By.xpath("(//div[@class='select-wrapper select-month'])[2]/input[1]")).click();
////		Thread.sleep(1000);
////		driver.findElement(By.xpath("(//li/span[text()='March'])[2]")).click();
////		Thread.sleep(1000);
//		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
//		Thread.sleep(1000);
//		// clicking on the search
//		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
//		Thread.sleep(3000);
//		// clicking on the camp
//		driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])/div[1]")).click();
//		Thread.sleep(5000);
//		driver.quit();
//
//	}

	@BeforeTest
	public void beforeTest() throws Exception {
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "\\driver\\chromedriver127.exe");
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
		Thread.sleep(3000);
	}

	@AfterTest
	public void afterTest() {
	}

}
