package Masterdata;

//done
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class Dieticians {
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
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[5]/a")).click();
		Thread.sleep(1000);
		// click on the add new dietician
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/form/div/div[6]/a/i")).click();
		driver.findElement(By.id("dietician_master_frst_nm")).sendKeys("nh");
		driver.findElement(By.id("dietician_master_lst_nm")).sendKeys("dietician101");
		driver.findElement(By.id("dietician_master_email")).sendKeys("nhdietician101@gmail.com");
		driver.findElement(By.id("dietician_master_nmbr")).sendKeys("9004047101");
		Thread.sleep(1000);
		// sending the profile image
		driver.findElement(By.id("dietician_master_profile_img"))
				.sendKeys("C:\\Users\\admin\\Downloads\\dietician.png");
		Thread.sleep(2000);
		// sending the signature
		driver.findElement(By.id("dietician_master_signature"))
				.sendKeys("C:\\Users\\admin\\Downloads\\dieticiansignature.png");
		Thread.sleep(2000);
		Robot robot1 = new Robot();
		robot1.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		WebElement gmail = driver.findElement(By.xpath("//label[text()='SMS and Email']"));
		gmail.click();
		Thread.sleep(1000);
		// selecting the hospital/clinic
		driver.findElement(By.xpath(
				"/html/body/main/div/div[6]/div/div[2]/form/fieldset[2]/div/div[1]/div/span[1]/span[1]/span/ul/li/input"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='NanoHealth-IP+OP']")).click();
		// entering the registartion no
		driver.findElement(By.id("dietician_master_rgstrtn_no")).sendKeys("12345600");
		Thread.sleep(1000);
		// entering the time severity
		driver.findElement(By.id("dietician_master_hospital_dieticians_time_sensivity")).sendKeys("12");
		Thread.sleep(1000);
		// entering the days in advance
		driver.findElement(By.id("dietician_master_hospital_dieticians_days_in_advnce")).sendKeys("5");
		Thread.sleep(1000);
		// entering the qualification
		driver.findElement(By.id("dietician_master_qualification")).sendKeys("mbbs");
		Thread.sleep(1000);
		// clicking on the save button
		driver.findElement(By.id("saveBtn")).click();
		Thread.sleep(5000);
		driver.close();

	}
}