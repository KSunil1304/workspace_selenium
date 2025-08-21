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

public class Specialization_masters {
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
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("room_masters"))).build().perform();
		Thread.sleep(1000);
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		Thread.sleep(1000);
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		Thread.sleep(1000);
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		Thread.sleep(1000);
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		Thread.sleep(1000);
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		Thread.sleep(1000);
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		Thread.sleep(1000);
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		Thread.sleep(1000);
		driver.findElement(By.id("room_masters")).sendKeys(Keys.DOWN);
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("specialisation_master"))).click().build().perform();
		Thread.sleep(1000);
		// clicking on the add new specialization master icon = +
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(1000);
		// entering the specialization code
		driver.findElement(By.id("specialisation_master_specialisation_code")).sendKeys("860137");
		Thread.sleep(1000);
		// entering the specialization description
		driver.findElement(By.id("specialisation_master_specialisation_desc")).sendKeys("Demo Description05");
		Thread.sleep(1000);
		// entering the specialist
		driver.findElement(By.id("specialisation_master_specialist")).sendKeys("Demo specialist");
		Thread.sleep(1000);
		// entering the symptoms
		driver.findElement(By.id("specialisation_master_symptoms")).sendKeys("abcd");
		Thread.sleep(1000);
		// entering the meta title
		driver.findElement(By.id("specialisation_master_meta_title")).sendKeys("dese");
		Thread.sleep(1000);
		// entering the meta description
		driver.findElement(By.id("specialisation_master_meta_description")).sendKeys("Meta desc");
		Thread.sleep(1000);
		Robot robot3 = new Robot();
		for (int i = 0; i < 3; i++) {
			robot3.keyPress(KeyEvent.VK_CONTROL);
			robot3.keyPress(KeyEvent.VK_SUBTRACT);
			robot3.keyRelease(KeyEvent.VK_SUBTRACT);
			robot3.keyRelease(KeyEvent.VK_CONTROL);
		}
		// icon img
		driver.findElement(By.id("icon_img")).sendKeys("C:\\Users\\admin\\Downloads\\icon.png");
		Thread.sleep(2000);
		// icon img
		driver.findElement(By.id("og_image")).sendKeys("C:\\Users\\admin\\Downloads\\icon.png");
		Thread.sleep(2000);
		// clicking on the save button
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[4]/input[1]")).click();
		Thread.sleep(3000);
		driver.close();

	}
}