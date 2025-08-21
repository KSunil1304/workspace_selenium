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

public class Staff_members {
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
		// clicking on the add new user icon +
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div[1]/div[1]/div/form/div[6]/a/i")).click();
		Thread.sleep(1000);
		// entering the first name
		driver.findElement(By.id("user_frst_nm")).sendKeys("Demo");
		Thread.sleep(1000);
		// entering the second name
		driver.findElement(By.id("user_lst_nm")).sendKeys("Staffmemberone");
		Thread.sleep(1000);
		// entering the mail id
		driver.findElement(By.id("user_email")).sendKeys("Demostaffmem1@gmail.com");
		Thread.sleep(1000);
		// entering the mobile number
		driver.findElement(By.id("usr_mobile")).sendKeys("8900708123");
		Thread.sleep(1000);
		// selecting the gender
		WebElement gender = driver.findElement(By.xpath("//label[text()='Male']"));
		gender.click();
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);
		// selecting the role
		driver.findElement(By.xpath(
				"/html/body/main/div/div[2]/div[3]/div/div[2]/div/div[2]/form/div[4]/div/div/div[1]/span/span[1]/span"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Doctor']")).click();
		Thread.sleep(2000);
		// selecting the provider
		driver.findElement(By.xpath("//li[text()='S.S. Clinic']")).click();
		// selecting the dashboard
		driver.findElement(By.xpath(
				"/html/body/main/div/div[2]/div[3]/div/div[2]/div/div[2]/form/div[4]/div/div/div[3]/span/span[1]/span"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='CorporateManager']")).click();
		Thread.sleep(1000);
		// selecting the checkboxes
		WebElement cbox1 = driver.findElement(By.xpath("//label[text()='Full Access']"));
		cbox1.click();
		Thread.sleep(1000);
		// WebElement cbox2 = driver.findElement(By.xpath("//label[text()='Master Data
		// Access']"));
		// cbox2.click();
		Thread.sleep(1000);
		// clicking on the submit button
		driver.findElement(By.id("submit_btn3")).click();
		Thread.sleep(3000);
		driver.close();
	}
}