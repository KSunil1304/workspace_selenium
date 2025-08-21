package Bookings;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Booking_OPProcedures {
	public static void main(String[] args) throws InterruptedException, Exception {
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
		Thread.sleep(1000);
		driver.findElement(By.name("commit")).click();

		// selecting Role clicking on Clinic manager Role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[9]/div/div/div/div[2]")).click();
		Thread.sleep(1000);

		// add patient
		driver.findElement(By.xpath("/html/body/header/nav/ul/span[1]/li[1]/div/a/img")).click();
		Thread.sleep(2000);
		// driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[1]/div[2]/span/span[1]/span"))
				.sendKeys(Keys.DOWN);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[1]/div[2]/span/span[1]/span"))
				.sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("first_name")).sendKeys("OPprocedures");
		driver.findElement(By.id("lst_name")).sendKeys("Booking");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// entering the age
		driver.findElement(
				By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[2]/div[5]/div[1]/span/span[1]/span"))
				.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys("35");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys("Apr"); // april
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys("1960");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// country code
		driver.findElement(
				By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[3]/div[2]/span/span[1]/span/span[1]"))
				.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='+91']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("nmbr")).sendKeys("7646676776");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("email")).sendKeys("bookingoppro@gmail.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//														// fathername
//														driver.findElement(By.id("name")).sendKeys("test father");
//														driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("address-line1")).sendKeys("Hyderabad");
		driver.findElement(By.name("adrs_line2")).sendKeys("Hyderabad");
		driver.findElement(By.id("landmark")).sendKeys("Ameerpet");

		// landmark
		driver.findElement(
				By.cssSelector("input#patient_master_patient_questnr_value_details_attributes_0_result_value"))
				.sendKeys("test landmark");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// district
		driver.findElement(
				By.cssSelector("input#patient_master_patient_questnr_value_details_attributes_1_result_value"))
				.sendKeys("test disctrict");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// pincode
		driver.findElement(
				By.cssSelector("input#patient_master_patient_questnr_value_details_attributes_2_result_value"))
				.sendKeys("500012");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// aadhar card
		driver.findElement(
				By.cssSelector("input#patient_master_patient_questnr_value_details_attributes_4_result_value"))
				.sendKeys("123456789012");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// abha card- yes
		WebElement abac = driver.findElement(By.xpath("(//label[text()='Yes'])[1]"));
		abac.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// ayushmanbharatcard
		WebElement abc = driver.findElement(By.xpath("(//label[text()='No'])[2]"));
		abc.click();
		Thread.sleep(1000);
		// height
		driver.findElement(By.cssSelector("input#Cms_")).sendKeys("180");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// weight
		driver.findElement(By.xpath("//input[@placeholder='kgs']")).sendKeys("70");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Thread.sleep(2000);
		// submit
		driver.findElement(By.id("update_submit")).click();
		Thread.sleep(5000);

//		// clicking on the edit profile
//		driver.findElement(By.xpath("(//div[@class='nav-wrapper'])[2]/ul/li[6]/a/i")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.cssSelector("input#nmbr")).clear();
//		Thread.sleep(1000);
//		driver.findElement(By.cssSelector("input#nmbr")).sendKeys("8333665544");
//		Thread.sleep(1000);
//		// submit
//		driver.findElement(By.cssSelector("input#update_submit")).click();
//		Thread.sleep(2000);

		// clicking on the book op procedures
		driver.findElement(By.cssSelector("div.bkng_services_prfl>div>a:nth-of-type(9)>img")).click();
		Thread.sleep(2000);
		// clicking on the add
		driver.findElement(By.xpath("(//i[text()='add'])[1]")).click();
		Thread.sleep(2000);
		// clicking on the add again
		driver.findElement(By.xpath("(//i[text()='add'])[2]")).click();
		Thread.sleep(2000);
		// removing
		driver.findElement(By.xpath("(//i[text()='remove'])[2]")).click();
		Thread.sleep(2000);
		// checkout
		driver.findElement(By.cssSelector("a.waves-effect.btn.checkout.btn-block")).click();
		Thread.sleep(2000);
		// start time
		driver.findElement(By.cssSelector("input#start_time")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("(//div[@class='timepicker-canvas'])[1]//following-sibling::div[1]/div[6]"))
				.click(); // 6
		Thread.sleep(1000);
		// end time
		driver.findElement(By.xpath("(//div[@class='timepicker-canvas'])[1]//following-sibling::div[2]/div[7]"))
				.click(); // 30mins
		Thread.sleep(1000);
		// ok
		driver.findElement(By.xpath("(//div[@class='confirmation-btns'])[1]/button[2]")).click();
		Thread.sleep(1000);
		// end time
		driver.findElement(By.cssSelector("input#end_time")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// start time
		driver.findElement(By.xpath("(//div[@class='timepicker-canvas'])[2]//following-sibling::div[1]/div[7]"))
				.click();
		Thread.sleep(1000);
		// end time
		driver.findElement(By.xpath("(//div[@class='timepicker-canvas'])[2]//following-sibling::div[2]/div[1]"))
				.click();
		Thread.sleep(1000);
		// ok
		driver.findElement(By.xpath("(//div[@class='confirmation-btns'])[2]/button[2]")).click();
		Thread.sleep(1000);

		// clicking on the procedure rooms
		driver.findElement(By.xpath("//span[@class='selection'][1]")).click();
		Thread.sleep(1000);
		// selecting the room
		driver.findElement(By.xpath("//li[text()='454']")).click();
		Thread.sleep(2000);
		// continue
		driver.findElement(By.cssSelector("button#continue-ot")).click();
		Thread.sleep(2000);
		// clicking on the nurse
		driver.findElement(By.xpath(
				"/html/body/main/div/div[4]/div[1]/div[2]/form/ul/li[2]/div[2]/div[1]/div/div[3]/span/span[1]/span/ul/li/input"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Sweta Pandey']")).click();
		Thread.sleep(1000);
		// clicking on the doctor
		driver.findElement(By.cssSelector("input#in_patient_detail_referred_by")).click();
		Thread.sleep(1000);
		// nh doctor
		driver.findElement(
				By.xpath("/html/body/main/div/div[4]/div[1]/div[2]/form/ul/li[2]/div[2]/div[3]/ul/li[2]/div/div[2]/a"))
				.click();
		Thread.sleep(1000);
		// supporting doctor
		driver.findElement(By.xpath(
				"/html/body/main/div/div[4]/div[1]/div[2]/form/ul/li[2]/div[2]/div[4]/div/div[3]/span/span[1]/span"))
				.click();
		Thread.sleep(1000);
		// dr harshita
		driver.findElement(By.xpath("//li[text()='Dr. Harshitha Jain K']")).click();
		Thread.sleep(1000);
		Robot robot = new Robot();
		for (int i = 0; i < 2; i++) {
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_SUBTRACT);
			robot.keyRelease(KeyEvent.VK_SUBTRACT);
			robot.keyPress(KeyEvent.VK_CONTROL);
		}
		// clicking on the counsellor
		driver.findElement(By.xpath(
				"/html/body/main/div/div[4]/div[1]/div[2]/form/ul/li[2]/div[2]/div[5]/div/div[3]/span/span[1]/span"))
				.click();
		Thread.sleep(1000);
		// selecting the counsellor
		driver.findElement(By.xpath("//li[text()='Anita Sharma']")).click();
		Thread.sleep(1000);
		// continue
		driver.findElement(By.cssSelector("button#continue-team")).click();
		Thread.sleep(2000);
		// nursing charge
		driver.findElement(By.cssSelector("input#in_patient_detail_nursing_chrge")).sendKeys("1");
		Thread.sleep(1000);
		// additional charge s
		driver.findElement(By.cssSelector("input#additional_charges")).sendKeys("1");
		Thread.sleep(1000);
		// submit
		driver.findElement(By.cssSelector("input#btn-loader")).click();
		Thread.sleep(2000);
		Robot robot2 = new Robot();
		robot2.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		// cash
		WebElement cash = driver.findElement(By.xpath("//label[text()='Cash']"));
		cash.click();
		Thread.sleep(1000);
		// entering amount
		driver.findElement(By.cssSelector("input#advance_field")).sendKeys("102");
		Thread.sleep(2000);
		// clicking on the comment
		driver.findElement(By.cssSelector("i#paymentComment")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// comment
		driver.findElement(By.cssSelector("textarea#payment_cmnt")).sendKeys("test receipt comment");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// submit
		driver.findElement(By.xpath("(//a[text()='Ok'])[2]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// submit
		driver.findElement(By.cssSelector("button#bookNowBtn")).click();
		Thread.sleep(2000);
		// printing
		driver.findElement(By.cssSelector("a.tooltipped.service_wise_pdf>img")).click();
		Thread.sleep(2000);
		Robot robot3 = new Robot();
		robot3.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);
		// receipt id
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[5]/div[2]/div[2]/a")).click();
		Thread.sleep(2000);
		// total receipt-advance
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[5]/div[3]/div[1]/strong/span/a/img"))
				.click();
		Thread.sleep(2000);
		// print
		driver.findElement(By.cssSelector("a.btn.green.right.tooltipped.service_wise_pdf")).click();
		Thread.sleep(2000);
		// share invoice
		driver.findElement(By.cssSelector("a.btn.green.right.btn-loader2.service_wise_pdf")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("emails")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("phone")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("emails")).sendKeys("sunil.kommayella@nanohealth.in");
		Thread.sleep(1000);
		// submit
		WebElement submit = driver.findElement(By.xpath("/html/body/main/div/div[12]/div/div[2]/form/div[2]/input"));
		submit.click();
		Thread.sleep(18000);
		// driver.navigate().to("https://customer.nanohealthplan.com/admin/reports?role=ClinicManager");
		// Thread.sleep(1000);
		// clicking on the assurance logo
		// driver.findElement(By.xpath("//a[@class='brand-logo']")).click();
		// Thread.sleep(2000);
		// clicking on the ip hospital
		// driver.findElement(By.xpath("(//div[@class='col s3 m2'])[2]")).click();
		// //this is ip+op.
		// Thread.sleep(2000);
		Robot robot1 = new Robot();
		for (int i = 0; i < 2; i++) {
			robot1.keyPress(KeyEvent.VK_CONTROL);
			robot1.keyPress(KeyEvent.VK_ADD);
			robot1.keyRelease(KeyEvent.VK_ADD);
			robot1.keyPress(KeyEvent.VK_CONTROL);
		}
		// driver.quit();

	}
}