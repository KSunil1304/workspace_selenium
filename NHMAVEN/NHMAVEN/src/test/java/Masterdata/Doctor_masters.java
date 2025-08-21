package Masterdata;

//done-e
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class Doctor_masters {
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
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[4]/a")).click();
		Thread.sleep(1000);
		// clicking on the add new +
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("doctor_master_frst_nm")).sendKeys("nh");
		driver.findElement(By.id("doctor_master_lst_nm")).sendKeys("doc101");
		driver.findElement(By.id("doctor_master_email")).sendKeys("nhdoc101@gmail.com");
		driver.findElement(
				By.xpath("/html/body/main/div/div[6]/div/div[2]/form/fieldset[1]/div[2]/div[2]/span[1]/span[1]/span"))
				.click();
		driver.findElement(By.xpath("//li[text()='+91']")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("doctor_master_nmbr")).sendKeys("7180353101");
		driver.findElement(By.xpath(
				"/html/body/main/div/div[6]/div/div[2]/form/fieldset[1]/div[3]/div[1]/span[1]/span[1]/span/span[1]"))
				.click();
		driver.findElement(By.xpath("//li[text()='Male']")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("doctor_master_profile_img")).sendKeys("C:\\Users\\admin\\Downloads\\doctor.png");
		Thread.sleep(1000);
		driver.findElement(By.id("doctor_master_signature"))
				.sendKeys("C:\\Users\\admin\\Downloads\\doctorsignature.png");
		Thread.sleep(1000);
		Robot robot3 = new Robot();
		for (int i = 0; i < 3; i++) {
			robot3.keyPress(KeyEvent.VK_CONTROL);
			robot3.keyPress(KeyEvent.VK_SUBTRACT);
			robot3.keyRelease(KeyEvent.VK_SUBTRACT);
			robot3.keyRelease(KeyEvent.VK_CONTROL);
		}
		Thread.sleep(2000);
		WebElement radio1 = driver.findElement(By.xpath("//label[text()='SMS and Email']"));
		Thread.sleep(1000);
		radio1.click();
		Thread.sleep(1000);
		Robot robot1 = new Robot();
		robot1.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		driver.findElement(By.xpath(
				"/html/body/main/div/div[6]/div/div[2]/form/fieldset[2]/div[1]/div[1]/div/span[1]/span[1]/span/ul/li/input"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='NanoHealth-IP+OP']")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("doctor_master_qualification")).sendKeys("Mbbs");
		Thread.sleep(1000);
		driver.findElement(By.id("doctor_master_rgstrton_no")).sendKeys("12345");
		Thread.sleep(1000);
		driver.findElement(By.id("doctor_master_rgstrton_yr")).sendKeys("1999");
		Thread.sleep(1000);
		driver.findElement(By.id("doctor_master_hospital_doctors_time_sensivity")).sendKeys("20");
		Thread.sleep(1000);
		driver.findElement(By.id("doctor_master_hospital_doctors_days_in_advnce")).sendKeys("05");
		Thread.sleep(1000);
		driver.findElement(By.xpath(
				"/html/body/main/div/div[6]/div/div[2]/form/fieldset[2]/div[3]/div[1]/span[1]/span[1]/span/ul/li/input"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Diabetology']")).click();
		Thread.sleep(1000);
		// full access
		// WebElement acc = driver.findElement(By.xpath("//label[text()='Full
		// Access']"));
		// acc.click();
		Thread.sleep(2000);
		// save
		driver.findElement(By.id("saveBtn")).click();
		Thread.sleep(3000);
		driver.close();

	}
}