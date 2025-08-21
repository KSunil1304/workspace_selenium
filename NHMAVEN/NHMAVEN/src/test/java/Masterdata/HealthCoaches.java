package Masterdata;

//done
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class HealthCoaches {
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
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[9]/a")).click();
		Thread.sleep(1000);
		// clicking on the add staff member
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(1000);
		// entering the first name
		driver.findElement(By.id("first_name")).sendKeys("health");
		// entering the last name
		driver.findElement(By.id("lst_name")).sendKeys("coachfour");
		// selecting the gender
		WebElement gender = driver.findElement(By.xpath("//label[text()='M']"));
		gender.click();
		// selecting the dob
		driver.findElement(By.id("saathi_master_dob")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/div[120]/div/div[2]/div[1]/div[1]/div/div[2]/input")).click();
		Thread.sleep(1000);
		// 1971
		driver.findElement(By.xpath("/html/body/ul[1]/li[49]")).click();
		Thread.sleep(1000);
		//
		driver.findElement(By.xpath("/html/body/div[120]/div/div[2]/div[1]/div[1]/div/div[1]/input")).click();
		Thread.sleep(1000);
		// march
		driver.findElement(By.xpath("/html/body/ul[2]/li[3]/span")).click();
		Thread.sleep(1000);
		// date-1
		driver.findElement(By.xpath("//button[text()='1']")).click();
		Thread.sleep(2000);
		// entering the phone number
		driver.findElement(By.id("nmbr")).sendKeys("7582409541");
		// entering the mail id
		driver.findElement(By.id("email")).sendKeys("nhhcfive@gmail.com");
		// entering the address line1
		driver.findElement(By.id("address-line1")).sendKeys("telangana");
		// entering the address line2
		driver.findElement(By.name("adrs_line2")).sendKeys("gachibowli");
		// entering the lamdmark
		driver.findElement(By.id("landmark")).sendKeys("near care hospital");
		// entering the city
		driver.findElement(By.id("city")).sendKeys("hyderabad");
		// entering the district
		driver.findElement(By.id("district")).sendKeys("hyderabad");
		// entering the pincode
		driver.findElement(By.id("pn_cd")).sendKeys("500034");
		Thread.sleep(1000);
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);
		// selecting the gender
		WebElement gndr = driver.findElement(By.xpath("//label[text()='Single']"));
		gndr.click();
		Thread.sleep(2000);
		// selecting the designation
		driver.findElement(By
				.xpath("/html/body/main/div/div[3]/div/div/div[2]/div/div[2]/form/div/div[7]/div[2]/span/span[1]/span"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Doctor']")).click();
		Thread.sleep(1000);
		// entering the qualification
		driver.findElement(By.id("education")).sendKeys("Ug");
		// entering the experience
		driver.findElement(By.id("saathi_master_experience")).sendKeys("Demo Exp");
		Thread.sleep(2000);
		// sending the img
		driver.findElement(By.id("saathi_master_saathi_pht_file_name"))
				.sendKeys("C:\\Users\\admin\\Downloads\\healthcoach.png");
		Thread.sleep(1000);
		// entering the profile
		driver.findElement(By.id("saathi_master_description")).sendKeys("demo profile");
		Thread.sleep(2000);
		Robot robot1 = new Robot();
		for (int i = 0; i < 1; i++) {
			robot1.keyPress(KeyEvent.VK_CONTROL);
			robot1.keyPress(KeyEvent.VK_SUBTRACT);
			robot1.keyRelease(KeyEvent.VK_SUBTRACT);
			robot1.keyPress(KeyEvent.VK_CONTROL);
			Thread.sleep(1000);
		}
		// selecting the demand program
		driver.findElement(By.xpath(
				"/html/body/main/div/div[3]/div/div/div[2]/div/div[2]/form/div/div[13]/div[2]/span/span[1]/span/ul/li/input"))
				.click();
		driver.findElement(By.xpath(
				"/html/body/main/div/div[3]/div/div/div[2]/div/div[2]/form/div/div[13]/div[2]/span/span[1]/span/ul/li/input"))
				.sendKeys(Keys.DOWN);
		driver.findElement(By.xpath(
				"/html/body/main/div/div[3]/div/div/div[2]/div/div[2]/form/div/div[13]/div[2]/span/span[1]/span/ul/li/input"))
				.sendKeys(Keys.ENTER);
		// clicking on the submit
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div/div[2]/div/div[2]/form/div/div[14]/input[1]"))
				.click();
		Thread.sleep(2000);
		// closing the alert
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div[11]/div/div[2]/div/span[2]")).click();
		Thread.sleep(3000);
		driver.close();

	}
}