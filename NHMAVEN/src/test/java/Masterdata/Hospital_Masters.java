package Masterdata;

import java.awt.Robot;
import java.awt.event.KeyEvent;
//done
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class Hospital_Masters {
	public static void main(String[] args) throws Exception {
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "\\driver\\chromedriver120.exe");
		ChromeOptions co = new ChromeOptions();
		co.addArguments("--remote-allow-origins=*");
		WebDriver driver = new ChromeDriver(co);
		driver.get("https://customer.nanohealthplan.com/users/sign_in");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("user_login")).sendKeys("sunilcm@gmail.com");
		driver.findElement(By.id("user_password")).sendKeys("Demo@1234");
		driver.findElement(By.name("commit")).click();
		Thread.sleep(1000);
		// selecting Role clicking on Clinic manager Role
		driver.findElement(By.xpath("//*[@id=\"account-selection\"]/div/div[2]/a[1]/div/div/div/div[2]")).click();
		// hover the mouse on Reports
		Actions action = new Actions(driver);
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("admin-reports"))).build().perform();
		action.moveToElement(driver.findElement(By.xpath("//a[text()='Master Data']"))).click().build().perform();
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[1]/a")).click();
		Thread.sleep(1000);
		// clicking on the add new program icon
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(1000);
//		//entering the hospital name
//		driver.findElement(By.id("hospital_master_hsptl_nm")).sendKeys("Nh23 Hospital");
//		//entering the category
//		driver.findElement(By.id("hospital_master_category")).sendKeys("All categories");
//		//entering the phone number
//		driver.findElement(By.id("hospital_master_nmbr")).sendKeys("7656218101");
//		//entering the registration number
//		driver.findElement(By.id("hospital_master_rgstrton_no")).sendKeys("1234567890");
//		//selecting the register year
//		driver.findElement(By.id("hospital_master_rgstrton_yr")).sendKeys("2012");
//		Thread.sleep(1000);
//		driver.findElement(By.id("hospital_master_effctv_start_dt")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("/html/body/div[32]/div/div[2]/div[1]/div[1]/div/div[2]/input")).click();
//		Thread.sleep(2000);
//		//2013
//		driver.findElement(By.xpath("/html/body/ul[1]/li[1]")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("/html/body/div[32]/div/div[2]/div[1]/div[1]/div/div[1]/input")).click();
//		Thread.sleep(1000);
//		//april
//		driver.findElement(By.xpath("/html/body/ul[2]/li[4]")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("//button[text()='13']")).click();
//		Thread.sleep(1000);
//		
//		//entering the patient id format
//		driver.findElement(By.id("hospital_master_patient_id_format")).sendKeys("number");
//		Thread.sleep(1000);
//		//comments
//		driver.findElement(By.id("hospital_master_cmmts")).sendKeys("demo hospital comments");
//		Thread.sleep(1000);
//		//sending header img 
//		driver.findElement(By.id("hospital_master_header_img_height")).sendKeys("C:\\Users\\admin\\Downloads\\hospitalheader.png");
//		Thread.sleep(1000);
//		//sending footer img 
//		driver.findElement(By.id("hospital_master_footer_img_height")).sendKeys("C:\\Users\\admin\\Downloads\\hospitalfooter.png");
//		Thread.sleep(1000);
//		//isdayclinic
//		WebElement isdayc= driver.findElement(By.xpath("//label[text()='is_day_clinic']"));
//		isdayc.click();
//		Thread.sleep(1000);
//		//clicking the verified
//		WebElement verify = driver.findElement(By.xpath("//label[text()='Verified']"));
//		verify.click();
//		Thread.sleep(1000);
//		//entering the address 1
//		driver.findElement(By.id("address_details_address_line1")).sendKeys("Gachibowli");
//		//entering the address 2
//		driver.findElement(By.id("address_details_address_line2")).sendKeys("Hyd");
//		//entering the area
//		driver.findElement(By.id("address_details_area")).sendKeys("Gachibowli");
//		//entering the location
//		driver.findElement(By.id("address_details_landmark")).sendKeys("Near Uchavas");
//		//selecting the city
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/fieldset[2]/ol/div/div[5]/span/span[1]/span")).click();
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//li[text()='Hyderabad South East']")).click();
//		Thread.sleep(1000);
//		//entering the pincode
//		driver.findElement(By.id("address_details_pin_code")).sendKeys("123456");
//		Thread.sleep(2000);
//		//clicking on the save button
//		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div/input[1]")).click();
//		Thread.sleep(3000);
//		driver.close();

		// hospital name
		driver.findElement(By.cssSelector("input#hospital_master_hsptl_nm")).sendKeys("Automation hospital2");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#hospital_master_rgstrton_no")).sendKeys("1234567");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#hospital_master_rgstrton_yr")).sendKeys("2011");

		for (int i = 0; i <= 2; i++) {
			WebElement isdayclinic = driver.findElement(By.xpath("//label[text()='is_day_clinic']"));
			isdayclinic.click();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		}

		for (int i = 0; i <= 1; i++) {
			WebElement isactive = driver.findElement(By.xpath("//label[text()='is_active']"));
			isactive.click();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		}

		for (int i = 0; i <= 2; i++) {
			WebElement isverified = driver.findElement(By.xpath("//label[text()='Verified']"));
			isverified.click();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		}

		// addressline1
		driver.findElement(By.cssSelector("input#address_details_address_line1")).sendKeys("test");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// addressline2
		driver.findElement(By.cssSelector("input#address_details_address_line2")).sendKeys("test2");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// area
		driver.findElement(By.cssSelector("input#address_details_area")).sendKeys("testarea");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// landmark
		driver.findElement(By.cssSelector("input#address_details_landmark")).sendKeys("testlandamrk");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// city
		driver.findElement(By.xpath("(//span[@class='selection'])[2]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("//li[text()='Hyderabad South East']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// pincode
		driver.findElement(By.cssSelector("input#address_details_pin_code")).sendKeys("665544");
		Thread.sleep(1000);
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);

		// category
		driver.findElement(By.cssSelector("input#hospital_master_category")).sendKeys("test category");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// phone.no. type
		driver.findElement(By.xpath("(//span[@class='selection'])[3]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("//li[text()='Mobile']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// phone number
		driver.findElement(By.cssSelector("input#hospital_master_nmbr")).sendKeys("8765678900");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// effective date
		driver.findElement(By.cssSelector("input#hospital_master_effctv_start_dt")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//td[@class='is-today']/button")).click();
		Thread.sleep(1000);
		// patient id format
		driver.findElement(By.cssSelector("input#hospital_master_patient_id_format")).sendKeys("number");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// comments
		driver.findElement(By.cssSelector("textarea#hospital_master_cmmts")).sendKeys("test hospital comments");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// sending header img
		driver.findElement(By.cssSelector("input#header_img_url"))
				.sendKeys("C:\\Users\\Lenovo\\Desktop\\NODEHEADER.png");
		Thread.sleep(1000);
		// header height
		driver.findElement(By.cssSelector("input#hospital_master_header_img_height")).sendKeys("80");
		Thread.sleep(1000);
		// sending footer img
		driver.findElement(By.cssSelector("input#footer_img_url"))
				.sendKeys("C:\\Users\\Lenovo\\Desktop\\NODEFOOTER.png");
		Thread.sleep(1000);
		// footer height
		driver.findElement(By.cssSelector("input#hospital_master_footer_img_height")).sendKeys("30");
		Thread.sleep(1000);
		// clicking on the save button
		driver.findElement(By.xpath("//input[@value='Save']")).click();
		Thread.sleep(3000);
		// clicking on the edit
		driver.findElement(By.xpath("(//i[@class='fa fa-pencil'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input#hospital_master_rgstrton_no")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#hospital_master_rgstrton_no")).sendKeys("1234567");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

		// clicking on the save button
		driver.findElement(By.xpath("//input[@value='Save']")).click();
		Thread.sleep(3000);
	}
}