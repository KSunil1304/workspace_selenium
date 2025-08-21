package Masterdata;

import java.awt.Robot;
import java.awt.event.KeyEvent;
//done
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class Pharmacies {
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
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[6]/a")).click();
		Thread.sleep(1000);
		// clicking on the add pharmacy
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(2000);
		// entering the pharmacy name
		driver.findElement(By.id("check_name")).sendKeys("NHh pharmacy30");
		Thread.sleep(2000);
		// selecting the hospital/clinic
		driver.findElement(By.xpath(
				"/html/body/main/div/div[2]/div[2]/div/div[2]/form/fieldset[1]/div[1]/div[2]/div/span/span[1]/span/ul/li/input"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='NanoHealth-IP+OP']")).click();
		// entering the pharmacy license code
		driver.findElement(By.id("check_code")).sendKeys("1234568947");
		Thread.sleep(1000);
		// sending pharmacy img
		driver.findElement(By.id("pharmacy_master_invoice_img_url"))
				.sendKeys("C:\\Users\\admin\\Downloads\\pharmacylogo.jpg");
		Thread.sleep(1000);
		// sending the header img
		driver.findElement(By.id("pharmacy_master_header_img_url"))
				.sendKeys("C:\\Users\\admin\\Downloads\\pharmacyheader.png");
		Thread.sleep(1000);
		// sending the footer img
		driver.findElement(By.id("pharmacy_master_footer_img_url"))
				.sendKeys("C:\\Users\\admin\\Downloads\\pharmacyfooter.png");
		Thread.sleep(1000);
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);

		// entering the address line1
		driver.findElement(By.id("address_details_address_line1")).sendKeys("Gachibowli");
		// entering the address line2
		driver.findElement(By.id("address_details_address_line2")).sendKeys("IIIT Park");
		// entering the area
		driver.findElement(By.id("address_details_area")).sendKeys("Near Gachibowli Stadium");
		// entering the landmark
		driver.findElement(By.id("address_details_landmark")).sendKeys("Gachibowli");
		// entering the city
		driver.findElement(By.xpath(
				"/html/body/main/div/div[2]/div[2]/div/div[2]/form/fieldset[2]/ol[1]/div/div[5]/span/span[1]/span"))
				.click();
		driver.findElement(By.xpath(
				"/html/body/main/div/div[2]/div[2]/div/div[2]/form/fieldset[2]/ol[1]/div/div[5]/span/span[1]/span"))
				.sendKeys(Keys.DOWN);
		driver.findElement(By.xpath(
				"/html/body/main/div/div[2]/div[2]/div/div[2]/form/fieldset[2]/ol[1]/div/div[5]/span/span[1]/span"))
				.sendKeys(Keys.DOWN);
		driver.findElement(By.xpath(
				"/html/body/main/div/div[2]/div[2]/div/div[2]/form/fieldset[2]/ol[1]/div/div[5]/span/span[1]/span"))
				.sendKeys(Keys.ENTER);
		// entering the pincode
		driver.findElement(By.id("address_details_pin_code")).sendKeys("500037");
		Thread.sleep(1000);
		Robot robot1 = new Robot();
		for (int i = 0; i < 2; i++) {
			robot1.keyPress(KeyEvent.VK_CONTROL);
			robot1.keyPress(KeyEvent.VK_SUBTRACT);
			robot1.keyRelease(KeyEvent.VK_SUBTRACT);
			robot1.keyRelease(KeyEvent.VK_CONTROL);
		}
		// entering the phone number
		driver.findElement(By.id("contact_details_phn_nmbr_typ")).sendKeys("Phone");
		Thread.sleep(1000);
		// selecting the country
		driver.findElement(By.xpath(
				"/html/body/main/div/div[2]/div[2]/div/div[2]/form/fieldset[2]/ol[2]/div/div[2]/span/span[1]/span/span[1]"))
				.click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//li[text()='+91']")).click();
		// entering the phone number
		driver.findElement(By.id("contact_details_nmbr")).sendKeys("9259236171");
		// entering the mail id
		driver.findElement(By.id("contact_details_email")).sendKeys("nhpharmacy717@gmail.com");
		// clicking on the submit button
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div[2]/div/div[2]/form/fieldset[2]/div/input[1]"))
				.click();
		Thread.sleep(3000);
		driver.close();

	}
}