package Masterdata;

//done
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class Manufacturers {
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
		action.moveToElement(driver.findElement(By.xpath("//a[text()='Master Data']"))).build().perform();
		// Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("room_masters"))).build().perform();
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		Thread.sleep(1000);
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		// Thread.sleep(1000);
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		// Thread.sleep(1000);
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		// Thread.sleep(1000);
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		// Thread.sleep(1000);
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		// Thread.sleep(1000);
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		// Thread.sleep(1000);
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		// Thread.sleep(1000);
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		// Thread.sleep(1000);
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		// Thread.sleep(1000);
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		// Thread.sleep(1000);
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		// Thread.sleep(1000);
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		// Thread.sleep(1000);
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		// Thread.sleep(1000);
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		// Thread.sleep(1000);
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		// Thread.sleep(1000);
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		// Thread.sleep(1000);
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		// Thread.sleep(1000);
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		// Thread.sleep(1000);
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		// Thread.sleep(1000);
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		// Thread.sleep(1000);
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		// Thread.sleep(1000);
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		// Thread.sleep(1000);
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		// Thread.sleep(1000);
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		// Thread.sleep(1000);
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		// Thread.sleep(1000);
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		// Thread.sleep(1000);
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		Thread.sleep(1000);
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		Thread.sleep(1000);
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("manufacturer_master"))).click().build().perform();
		Thread.sleep(1000);
		// clicking on the add new manufacturer
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(1000);
		// entering the maunfacturer name
		driver.findElement(By.id("manufacturer_master_manufacturer_name")).sendKeys("Demoo manufact20");
		// entering the description
		driver.findElement(By.id("manufacturer_master_desc")).sendKeys("demo description20");
		// clicking on the save button
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[2]/input[1]")).click();
		Thread.sleep(5000);
		driver.close();

	}
}