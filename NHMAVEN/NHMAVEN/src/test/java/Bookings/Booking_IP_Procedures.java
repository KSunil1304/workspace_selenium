package Bookings;

//change todays date at line no.162,290 & 295
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class Booking_IP_Procedures {
	public static void main(String[] args) throws Exception {
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "\\driver\\chromedriver120.exe");
		ChromeOptions co = new ChromeOptions();
		co.addArguments("--remote-allow-origins=*");
		WebDriver driver = new ChromeDriver(co);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://customer.nanohealthplan.com/users/sign_in");
		driver.manage().window().maximize();
		driver.findElement(By.id("user_login")).sendKeys("sunilcm@gmail.com");
		driver.findElement(By.id("user_password")).sendKeys("Demo@1234");
		// driver.findElement(By.xpath("/html/body/main/div[2]/div/div/div[2]/form/div[2]/i[2]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.name("commit")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		// selecting Role clicking on Clinic manager Role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[2]/div/div/div/div[2]")).click();
		Thread.sleep(2000);
		// add patient
		driver.findElement(By.xpath("/html/body/header/nav/ul/span[1]/li[1]/div/a/img")).click();
		Thread.sleep(1000);
		// driver.findElement(By.xpath("//*[@id=\"search_bar_panel\"]/span[1]/li[1]/div/a")).click();
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[3]/div[2]/span/span[1]/span"))
				.sendKeys(Keys.DOWN);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[3]/div[2]/span/span[1]/span"))
				.sendKeys(Keys.ENTER);
		// details
		driver.findElement(By.id("first_name")).sendKeys("Demo");
		driver.findElement(By.id("lst_name")).sendKeys("IPProcedures");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the age
		driver.findElement(
				By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[4]/div[5]/div[1]/span/span[1]/span"))
				.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys("5");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys("May"); // april
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys("1990");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// country code
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[5]/div[2]/span/span[1]/span"))
				.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='+91']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("nmbr")).sendKeys("8734987111");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("email")).sendKeys("Demoipprocedures1223@gmail.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("address-line1")).sendKeys("Hyderabad");
		driver.findElement(By.name("adrs_line2")).sendKeys("Hyderabad");
		driver.findElement(By.id("landmark")).sendKeys("Ameerpet");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// profession
		driver.findElement(By.name("patient_master[profession]")).sendKeys("Student");
		// Referred by - web
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[10]/div[2]/a")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/main/div/form/div[3]/div/div[2]/div/div[1]/div/div[5]/div/div"))
				.click(); // others
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the name
		driver.findElement(By.id("other_name")).sendKeys("jay");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the note
		driver.findElement(By.id("other_note")).sendKeys("demo notes");
		// clicking on the submit
		driver.findElement(By.xpath("/html/body/main/div/form/div[3]/div/div[2]/div/div[7]/span")).click();
		// Insurance
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[11]/div[2]/a")).click();
		driver.findElement(By.id("policy_no")).sendKeys("12345");
		driver.findElement(By.name("id_card")).sendKeys("13");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/main/div/form/div[4]/div/div[2]/div[4]/span")).click();
		Thread.sleep(2000);
		// submit
		driver.findElement(By.id("update_submit")).click();
		Thread.sleep(3000);

		// mouse hovering to the Ip-procedures
		Actions action = new Actions(driver);
		action.moveToElement(
				driver.findElement(By.xpath("/html/body/main/div/div[2]/div[1]/div[3]/div/div/div/div/div/div/a/img")))
				.build().perform();
		Thread.sleep(1000);
		action.moveToElement(driver
				.findElement(By.xpath("/html/body/main/div/div[2]/div[1]/div[3]/div/div/div/div/div/div/div/a[1]")))
				.click().build().perform();
		Thread.sleep(2000);
		// selectin the pay.mode
		WebElement self = driver.findElement(By.xpath("//label[text()='Self']"));
		self.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// selecting the room type
		driver.findElement(
				By.xpath("/html/body/main/div/form/div[1]/div/ul/li/div[2]/div[3]/div[2]/span/span[1]/span/span[1]"))
				.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='Single Room']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// doctor
		// driver.findElement(By.xpath("/html/body/main/div/form/div[1]/div/ul/li/div[2]/div[4]/div[2]/span/span[1]/span/span[1]")).click();
		// Thread.sleep(1000);
		// driver.findElement(By.xpath("//li[text()='Dr. Dr Rakesh Goud']")).click();
		// Thread.sleep(1000);
		// selecting the adm.type
		WebElement adm = driver.findElement(By.xpath("//label[text()='Medical Management']"));
		adm.click();
		// clicking on the dropdown
		driver.findElement(By.xpath("(//span[@class='selection'])[7]")).click();
		Thread.sleep(1000);
		// selecting the ip hospital
		driver.findElement(By.xpath("//li[text()='IP Hospital']")).click();
		Thread.sleep(2000);
		// clikcing on the submit
		driver.findElement(By.id("update_submit")).click();
		Thread.sleep(3000);
		// MRD CHARGES
		// WebElement mrd = driver.findElement(By.xpath("//label[text()='MRD']"));
		// mrd.click();
		// Thread.sleep(1000);
		// submit
		// driver.findElement(By.xpath("(//input[@name='commit'])[2]")).click();
		// Thread.sleep(5000);
		// driver.quit();
		// clicking on the close
		// driver.findElement(By.xpath("/html/body/main/div/div[2]/div[20]/div/div[1]/span/i")).click();
		// Thread.sleep(2000);
		// clicking on the billing
		// driver.findElement(By.id("admin-billing-tab")).click();
		// Thread.sleep(2000);
		// add
		driver.findElement(By.xpath("(//i[text()='add'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//i[text()='add'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//i[text()='add'])[1]")).click();
		Thread.sleep(1000);
		// remove
		driver.findElement(By.xpath("(//i[text()='remove'])[5]")).click();
		Thread.sleep(1000);
		// checkout
		driver.findElement(By.xpath("//a[text()='Checkout']")).click();
		Thread.sleep(2000);
		// actual
		driver.findElement(By.id("in_patient_detail_admission_dt")).click();
		Thread.sleep(1000);
		// 10
		driver.findElement(By.xpath("//button[text()='1']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// 26
		driver.findElement(By.id("in_patient_detail_planned_discharge_dt")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//button[text()='5'])[1]")).click();
		Thread.sleep(1000);
		// continue
		driver.findElement(By.id("continue-btn")).click();
		Thread.sleep(1000);
		// drop down =2
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='NH Doctor']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// continue
		driver.findElement(By.id("continue-team")).click();
		Thread.sleep(2000);
		// submit
		driver.findElement(By.id("btn-loader")).click();
		Thread.sleep(1000);
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		// cash
		WebElement cash = driver.findElement(By.xpath("//label[text()='Cash']"));
		cash.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering amount
		driver.findElement(By.id("advance_field")).sendKeys("7000");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the comment
		driver.findElement(By.id("paymentComment")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// comment
		driver.findElement(By.id("payment_cmnt")).sendKeys("test receipt comment");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// submit
		driver.findElement(By.xpath("(//a[text()='Ok'])[2]")).click();
		Thread.sleep(2000);
		// submit
		driver.findElement(By.id("bookNowBtn")).click();
		Thread.sleep(2000);
		// proforma invoice downloading
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[1]/div[1]/div/div[1]/a/img")).click();
		Thread.sleep(1000);
		Robot robot1 = new Robot();
		robot1.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		// receipt id
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[6]/div[2]/div[2]/a")).click();
		Thread.sleep(1000);
		// total receipt
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[6]/div[3]/div[1]/strong/span/a/img"))
				.click();
		Thread.sleep(1000);
		// print
		driver.findElement(By.xpath("(//i[text()='print'])[1]")).click();
		Thread.sleep(1000);
		// share invoice
		driver.findElement(By.xpath("(//a[text()='Share Invoice'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("phone")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("phone")).sendKeys("8790098500");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// submit
		driver.findElement(By.xpath("/html/body/main/div/div[12]/div/div[2]/form/div[2]/input")).click();
		Thread.sleep(15000);
		WebElement we = driver.findElement(By.xpath("(//a[text()='Demo Ipprocedures'])[1]"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", we);
		Thread.sleep(2000);

		// mouse hovering again to the ip procedures
		Actions action1 = new Actions(driver);
		action1.moveToElement(
				driver.findElement(By.xpath("/html/body/main/div/div[2]/div[1]/div[3]/div/div/div/div/div/div/a/img")))
				.build().perform();
		Thread.sleep(1000);
		action1.moveToElement(driver
				.findElement(By.xpath("/html/body/main/div/div[2]/div[1]/div[3]/div/div/div/div/div/div/div/a[2]")))
				.click().build().perform();
		Thread.sleep(2000);
		// selectin the pay.mode
		WebElement self1 = driver.findElement(By.xpath("//label[text()='Self']"));
		self1.click();
		Thread.sleep(1000);
		// selecting the room type
		driver.findElement(
				By.xpath("/html/body/main/div/form/div[1]/div/ul/li/div[2]/div[3]/div[2]/span/span[1]/span/span[1]"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Single Room']")).click();
		Thread.sleep(1000);
		// doctor
		// driver.findElement(By.xpath("/html/body/main/div/form/div[1]/div/ul/li/div[2]/div[4]/div[2]/span/span[1]/span/span[1]")).click();
		// Thread.sleep(1000);
		// driver.findElement(By.xpath("//li[text()='Dr. Dr Rakesh Goud']")).click();
		// Thread.sleep(1000);
		// selecting the adm.type
		WebElement adm1 = driver.findElement(By.xpath("//label[text()='Medical Management']"));
		adm1.click();
		// clicking on the dropdown
		driver.findElement(By.xpath("(//span[@class='selection'])[7]")).click();
		Thread.sleep(1000);
		// selecting the ip hospital
		driver.findElement(By.xpath("//li[text()='IP Hospital']")).click();
		Thread.sleep(2000);
		Thread.sleep(2000);
		// clikcing on the submit
		driver.findElement(By.id("update_submit")).click();
		Thread.sleep(3000);
		// add
		driver.findElement(By.xpath("(//i[text()='add'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//i[text()='add'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//i[text()='add'])[1]")).click();
		Thread.sleep(1000);
		// remove
		driver.findElement(By.xpath("(//i[text()='remove'])[5]")).click();
		Thread.sleep(1000);
		// checkout
		driver.findElement(By.xpath("//a[text()='Checkout']")).click();
		Thread.sleep(1000);
		// verifying whether actual radio btn is working or not
		WebElement act = driver.findElement(By.xpath("//label[text()='Actual']"));
		act.click();
		Thread.sleep(2000);
		// clicking on the advance radio btn
		WebElement adv = driver.findElement(By.xpath("//label[text()='Advance']"));
		adv.click();
		Thread.sleep(2000);
		// selecting date
		driver.findElement(By.id("in_patient_detail_planned_operation_dt")).click();
		Thread.sleep(2000);
		// todays date = 9
		driver.findElement(By.xpath("//button[text()='5']")).click();
		Thread.sleep(1000);
		// discharged date
		driver.findElement(By.id("in_patient_detail_planned_discharge_dt")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='6'])[2]")).click();
		Thread.sleep(2000);
		// continue
		driver.findElement(By.id("continue-btn")).click();
		Thread.sleep(2000);
		Robot robot3 = new Robot();
		robot3.keyPress(KeyEvent.VK_CONTROL);
		robot3.keyPress(KeyEvent.VK_SUBTRACT);
		robot3.keyRelease(KeyEvent.VK_SUBTRACT);
		robot3.keyRelease(KeyEvent.VK_CONTROL);
		Thread.sleep(1000);
		// supporting doctor
		// driver.findElement(By.xpath("/html/body/main/div/div[4]/div[1]/div[2]/form/ul/li[2]/div[2]/div[3]/div/div[3]/span/span[1]/span")).click();
		// Thread.sleep(1000);
		// driver.findElement(By.xpath("//li[text()='Dr. dd ']")).click();
		// Thread.sleep(1000);
		// nurse
		// driver.findElement(By.xpath("/html/body/main/div/div[4]/div[1]/div[2]/form/ul/li[2]/div[2]/div[4]/div/div[3]/span/span[1]/span")).click();
		// Thread.sleep(1000);
		// consellor
		// driver.findElement(By.xpath("/html/body/main/div/div[4]/div[1]/div[2]/form/ul/li[2]/div[2]/div[5]/div/div[3]/span/span[1]/span")).click();
		// Thread.sleep(1000);
		// continue
		driver.findElement(By.id("continue-team")).click();
		Thread.sleep(1000);
		// submit
		driver.findElement(By.id("btn-loader")).click();
		Thread.sleep(1000);
		Robot robot2 = new Robot();
		robot2.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		// cash
		WebElement cash2 = driver.findElement(By.xpath("//label[text()='Cash']"));
		cash2.click();
		Thread.sleep(1000);
		// entering amount
		driver.findElement(By.id("advance_field")).sendKeys("7000");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the comment
		driver.findElement(By.id("paymentComment")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// comment
		driver.findElement(By.id("payment_cmnt")).sendKeys("test receipt comment");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// submit
		driver.findElement(By.xpath("(//a[text()='Ok'])[2]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// submit
		driver.findElement(By.id("bookNowBtn")).click();
		Thread.sleep(2000);
		// proforma invoice downloading
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[1]/div[1]/div/div[1]/a/img")).click();
		Thread.sleep(1000);
		Robot robot4 = new Robot();
		robot4.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		// receipt id
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[6]/div[2]/div[2]/a")).click();
		Thread.sleep(1000);
		// total receipt
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[6]/div[3]/div[1]/strong/span/a/img"))
				.click();
		Thread.sleep(1000);
		// print
		driver.findElement(By.xpath("(//i[text()='print'])[1]")).click();
		Thread.sleep(1000);
		// share invoice
		driver.findElement(By.xpath("(//a[text()='Share Invoice'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("phone")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("phone")).sendKeys("8790098500");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// submit
		driver.findElement(By.xpath("/html/body/main/div/div[12]/div/div[2]/form/div[2]/input")).click();
		Thread.sleep(15000);
		WebElement we1 = driver.findElement(By.xpath("(//a[text()='Demo Ipprocedures'])[1]"));
		JavascriptExecutor js1 = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", we1);
		Thread.sleep(2000);
		// clicking on the assign room
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div[1]/div[3]/div/div/div/div/div/a[7]/img")).click();
		Thread.sleep(2000);
		// selecting the room number
		driver.findElement(By.xpath("//li[text()='108']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='108B']")).click();
		Thread.sleep(1000);
		// clicking on the assign button
		driver.findElement(By.id("btn-loader")).click();
		Thread.sleep(3000);
		// mouse hovering on the assign room to see the assigned bed with room
		Actions action2 = new Actions(driver);
		action2.moveToElement(
				driver.findElement(By.xpath("/html/body/main/div/div[2]/div[1]/div[3]/div/div/div/div/div/a[7]/img")))
				.build().perform();
		Thread.sleep(3000);
		// mouse hovering to the appointments
		Actions action3 = new Actions(driver);
		action3.moveToElement(driver.findElement(By.id("admin-apmnts"))).build().perform();
		Thread.sleep(1000);
		action3.moveToElement(driver.findElement(By.id("admin-rooms"))).click().build().perform();
		Thread.sleep(1000);
		// clicking on the dropdown
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='All']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//span[@class='selection'])[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='108']")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(2000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);
	}

}
