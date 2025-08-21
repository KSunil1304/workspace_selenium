package Masterdata;

//done
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class Room_Masters {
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
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[14]/a")).click();
		Thread.sleep(2000);
		// click on add room + button
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[4]/div/div[2]/form/div[1]/div[1]/div/span/span[1]/span"))
				.click();
		driver.findElement(By.xpath("/html/body/main/div/div[4]/div/div[2]/form/div[1]/div[1]/div/span/span[1]/span"))
				.sendKeys(Keys.DOWN);
		driver.findElement(By.xpath("/html/body/main/div/div[4]/div/div[2]/form/div[1]/div[1]/div/span/span[1]/span"))
				.sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		// entering the room no
		driver.findElement(By.id("clinic_room_master_room_number")).sendKeys("115");
		Thread.sleep(1000);
		driver.findElement(By.id("clinic_room_master_desc")).sendKeys("Demo");
		Thread.sleep(1000);
		driver.findElement(By.id("clinic_room_master_price")).sendKeys("2000");
		Thread.sleep(1000);
		driver.findElement(
				By.xpath("/html/body/main/div/div[4]/div/div[2]/form/div[2]/div/div/div[2]/div/div[1]/div/input"))
				.sendKeys("115A");
		Thread.sleep(1000);
		driver.findElement(
				By.xpath("/html/body/main/div/div[4]/div/div[2]/form/div[2]/div/div/div[2]/div/div[2]/div/input"))
				.sendKeys("Demo Purpose");
		Thread.sleep(1000);
		driver.findElement(
				By.xpath("/html/body/main/div/div[4]/div/div[2]/form/div[2]/div/div/div[2]/div/div[3]/div/input"))
				.clear();
		Thread.sleep(1000);
		driver.findElement(
				By.xpath("/html/body/main/div/div[4]/div/div[2]/form/div[2]/div/div/div[2]/div/div[3]/div/input"))
				.sendKeys("1000");
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[4]/div/div[2]/form/div[4]/input[1]")).click();
		Thread.sleep(5000);
		driver.close();

	}
}