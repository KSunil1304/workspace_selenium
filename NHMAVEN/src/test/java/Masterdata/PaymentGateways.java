package Masterdata;

//done
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class PaymentGateways {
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
		// Thread.sleep(1000);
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
		action.moveToElement(driver.findElement(By.id("payment_gate"))).click().build().perform();
		Thread.sleep(1000);
		// clicking on the add new payment gateway icon +
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(1000);
		// entering the provider name
		driver.findElement(By.id("payment_gateway_master_provider_name")).sendKeys("demo505");
		// entering the test description
		driver.findElement(By.id("payment_gateway_master_description")).sendKeys("test description");
		Thread.sleep(2000);
		// sending the payment icon
		driver.findElement(By.id("payment_icon")).sendKeys("C:\\Users\\admin\\Downloads\\paymenticon.jpg");
		Thread.sleep(1000);
		// entering the transaction id type
		driver.findElement(By.id("payment_gateway_master_txn_id_type")).sendKeys("number");
		// entering the id min.length
		driver.findElement(By.id("payment_gateway_master_txn_id_min_length")).sendKeys("7 ");
		// entering the id max.length
		driver.findElement(By.id("payment_gateway_master_txn_id_max_length")).sendKeys("10");
		// selecting the enddate as start date is today
		driver.findElement(By.id("payment_gateway_master_trmntn_dt")).click();
		// 20
		driver.findElement(By.xpath("//button[text()='25']")).click();
		// clicking on the save button
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[4]/input[1]")).click();
		Thread.sleep(3000);
		driver.close();
	}
}