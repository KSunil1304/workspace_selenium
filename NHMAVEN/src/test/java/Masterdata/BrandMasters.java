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

public class BrandMasters {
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
		action.moveToElement(driver.findElement(By.id("admin-reports"))).build().perform();
		action.moveToElement(driver.findElement(By.xpath("//a[text()='Master Data']"))).click().build().perform();
		Thread.sleep(3000);
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[16]/a")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[1]/div/span/span[1]/span"))
				.click();
		driver.findElement(By.xpath("//li[text()='Vaccine']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='ALCON']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Tablet']")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("brand_master_brand_name")).sendKeys("TestBrand124");
		Thread.sleep(1000);
		driver.findElement(By.id("brand_master_brand_desc")).sendKeys("ABC007123487");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@id='brand_master_tax_service_mapping_master_attributes_hsncode']"))
				.sendKeys("811127");
		Thread.sleep(1000);
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		driver.findElement(
				By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[3]/div[1]/div/span/span[1]/span/ul/li/input"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Covid19']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@id='brand_master_mrp']")).sendKeys("200");
		Thread.sleep(1000);
		WebElement checkbox1 = driver.findElement(By.xpath("//label[text()='Active']"));
		checkbox1.click();
		Thread.sleep(1000);
		WebElement checkbox2 = driver.findElement(By.xpath("//label[text()='Verified']"));
		checkbox2.click();
		Thread.sleep(1000);
		// save
		driver.findElement(By.xpath("//input[@value='Save']")).click();
		Thread.sleep(5000);
		driver.close();

	}
}