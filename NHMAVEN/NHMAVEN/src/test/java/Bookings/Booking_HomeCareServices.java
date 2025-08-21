package Bookings;

//done change date at line no 118
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Booking_HomeCareServices {
	public static void main(String[] args) throws Exception {
		// ADDING A PATIENT & ASSIGNING A ROOM//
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
		Thread.sleep(3000);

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
		driver.findElement(By.id("first_name")).sendKeys("Homecareservice");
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
		driver.findElement(By.id("nmbr")).sendKeys("7636676776");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("email")).sendKeys("bookinghcs@gmail.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//												// fathername
//												driver.findElement(By.id("name")).sendKeys("test father");
//												driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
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
//		driver.findElement(By.id("nmbr")).clear();
//		Thread.sleep(1000);
//		driver.findElement(By.id("nmbr")).sendKeys("8989898989");
//		Thread.sleep(1000);
//		// submit
//		driver.findElement(By.id("update_submit")).click();
//		Thread.sleep(2000);

		// clicking on the homecareservices img icon
		driver.findElement(By.cssSelector("div.bkng_services_prfl>div>a:nth-of-type(11)>img")).click();
		Thread.sleep(3000);
		// adding the services
		driver.findElement(By.xpath("(//i[text()='add'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//i[text()='add'])[2]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//i[text()='add'])[3]")).click();
		Thread.sleep(2000);
		// removing last added
		driver.findElement(By.xpath("(//i[text()='remove'])[3]")).click();
		Thread.sleep(2000);
		// clicking on the checkout
		driver.findElement(By.xpath("//a[text()='Checkout']")).click();
		Thread.sleep(2000);
		// clicking on the addresss
		driver.findElement(By.xpath(
				"/html/body/main/div/div[3]/div/div/div[2]/form/ul/li[1]/div[2]/div[2]/div/div[2]/div/div/div/div[1]/div/div/div[2]"))
				.click();
		Thread.sleep(1000);
		// start date
		driver.findElement(By.cssSelector("input#appointment_tracking_apmnt_date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click();
		// driver.findElement(By.xpath("//button[text()='21']")).click();
		Thread.sleep(1000);
		// start time
		driver.findElement(By.id("start_time")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//div[text()='11']")).click();
		Thread.sleep(1000);
		// am
		driver.findElement(By.xpath("/html/body/div[31]/div/div[1]/div/div[2]/div/div[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//div[text()='00']")).click(); // 00
		Thread.sleep(1000);
		// clicking on the ok
		driver.findElement(By.xpath("(//button[text()='Ok'])[1]")).click();
		Thread.sleep(1000);
		// end date
		driver.findElement(By.cssSelector("input#appointment_tracking_apmnt_end_date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[1]")).click(); // 10
		Thread.sleep(1000);
		// end time
		driver.findElement(By.name("hc_end_time")).click();
		Thread.sleep(1000);
		// selecting time
		driver.findElement(By.xpath("(//div[text()='3'])[2]")).click(); // 4
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/div[32]/div/div[1]/div/div[2]/div/div[2]")).click(); // pm
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//div[text()='00'])[2]")).click(); // 00
		Thread.sleep(1000);
		// clicking on the ok
		driver.findElement(By.xpath("(//button[text()='Ok'])[2]")).click();
		Thread.sleep(1000);
		// clicking on the continue
//						driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div/div[2]/form/ul/li[2]/div[2]/div[3]/button"))
//								.click();
		driver.findElement(By.cssSelector("div.step-actions>button:nth-of-type(1)")).click();
		Thread.sleep(1000);
		// entering the age
		driver.findElement(By
				.xpath("/html/body/main/div/div[3]/div/div/div[2]/form/ul/li[3]/div[2]/div[2]/div[2]/div/div[2]/input"))
				.sendKeys("35");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the continue
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div/div[2]/form/ul/li[3]/div[2]/div[3]/button"))
				.click();
		Thread.sleep(2000);
		// selecting the time-slot
		driver.findElement(By.cssSelector("input#appointment_tracking_slot_time")).click();
		Thread.sleep(1000);
		// 6pm
		driver.findElement(By.xpath("(//div[@class='timepicker-canvas'])[3]/following-sibling::div[1]/div[6]")).click();
		Thread.sleep(1000);
		// 30mins
		driver.findElement(By.xpath("(//div[@class='timepicker-canvas'])[3]/following-sibling::div[2]/div[7]")).click();
		Thread.sleep(1000);
		// PM
		driver.findElement(By.xpath("(//div[@class='timepicker-span-am-pm'])[3]/div[2]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// ok
		driver.findElement(By.xpath("(//div[@class='confirmation-btns'])[3]/button[2]")).click();
		Thread.sleep(1000);
		// clicking on the submit
		driver.findElement(By.cssSelector("button#bookNowBtn")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//i[@class='fa fa-comment pointer'])[1]")).click();
		Thread.sleep(1000);
		// reset
		driver.findElement(By.xpath("(//input[@id='btnCmntClear'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// entering comment
		driver.findElement(By.xpath("(//textarea[@class='materialize-textarea'])[1]"))
				.sendKeys("Home care services comment 1");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// submit
		driver.findElement(By.xpath("(//div[@class='modal-footer'])[1]/div/input[1]")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("(//i[@class='fa fa-comment pointer'])[2]")).click();
		Thread.sleep(1000);
		// reset
		driver.findElement(By.xpath("(//input[@id='btnCmntClear'])[2]")).click();
		Thread.sleep(1000);
		// entering comment
		driver.findElement(By.xpath("(//textarea[@class='materialize-textarea'])[2]"))
				.sendKeys("Home care services comment 2");
		Thread.sleep(1000);
		// submit
		driver.findElement(By.xpath("(//input[@value='Submit'])[2]")).click();
		Thread.sleep(1000);
//				Robot robot = new Robot();
//				robot.keyPress(KeyEvent.VK_PAGE_DOWN);
//				Thread.sleep(1000);
		// editing the amount for service
		driver.findElement(By.xpath("(//i[@class='fa fa-pencil'])[3]")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#net_pay")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.cssSelector("input#net_pay")).sendKeys("300");
		Thread.sleep(1000);
		// submit
		driver.findElement(By.xpath("/html/body/main/div[1]/div[2]/div/div/div/div[9]/div/div[2]/form/div/span/input"))
				.click();
		Thread.sleep(2000);
		// deleting the second service
		driver.findElement(By.xpath("(//i[@class='fa fa-trash-o'])[2]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='Confirm!']")).click();
		Thread.sleep(1000);
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);

		// clicking on the cash r.btn
		WebElement cash = driver.findElement(By.xpath("//label[text()='Cash']"));
		cash.click();
		Thread.sleep(1000);
		// entering the amount
		driver.findElement(By.cssSelector("input#advance_field")).sendKeys("300");
		Thread.sleep(2000);
		// clicking on the comment
		driver.findElement(By.cssSelector("i#paymentComment")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// comment
		driver.findElement(By.cssSelector("textarea#payment_cmnt")).sendKeys("test receipt comment 1");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// submit
		driver.findElement(By.cssSelector("a.modal-close.btn.green.right.payCmntOk")).click();
		Thread.sleep(1000);
		// clicking on the submit
		driver.findElement(By.cssSelector("button#bookNowBtn")).click();
		Thread.sleep(2000);
		// clicking on the datewise
		driver.findElement(By.cssSelector("input#date_wise_btn")).click();
		Thread.sleep(1000);
		// clicking on the service wise
		driver.findElement(By.cssSelector("input#service_wise_btn")).click();
		Thread.sleep(1000);
		// OP invoice pdf
		driver.findElement(By.cssSelector("a.tooltipped.service_wise_pdf>img")).click();
		Thread.sleep(2000);
		Robot robot2 = new Robot();
		robot2.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		// clicking on the receipt id
		driver.findElement(By.xpath("//div[@class='card'][1]/div/div[5]/div[2]/div[2]/a")).click();
		Thread.sleep(2000);
		// clicking on the total receipt
		driver.findElement(By.xpath("(//div[@class='price-details'])[2]/div[3]/div[1]/strong/span/a/img")).click();
		Thread.sleep(2000);
		// clicking on the print
		driver.findElement(By.cssSelector("a.btn.green.right.tooltipped.service_wise_pdf")).click();
		Thread.sleep(2000);
		// clicking on the share invoice
		driver.findElement(By.cssSelector("a.btn.green.right.btn-loader2.service_wise_pdf")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("emails")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("phone")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("emails")).sendKeys("sunil.kommayella@nanohealth.in");
		Thread.sleep(1000);
		// submit
		WebElement submit1 = driver.findElement(By.xpath("/html/body/main/div/div[12]/div/div[2]/form/div[2]/input"));
		submit1.click();
		Thread.sleep(18000);
		// driver.navigate().to("https://customer.nanohealthplan.com/admin/reports?role=ClinicManager");

	}
}