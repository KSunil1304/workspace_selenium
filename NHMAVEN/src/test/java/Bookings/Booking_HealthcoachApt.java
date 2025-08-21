package Bookings;

//error
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Booking_HealthcoachApt {
	public static void main(String[] args) throws InterruptedException, Exception {
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "\\driver\\chromedriver120.exe");
		ChromeOptions co = new ChromeOptions();
		co.addArguments("--remote-allow-origins=*");
		WebDriver driver = new ChromeDriver(co);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://customer.nanohealthplan.com/users/sign_in");
		driver.manage().window().maximize();
		driver.findElement(By.id("user_login")).sendKeys("sunilcm@gmail.com");
		driver.findElement(By.id("user_password")).sendKeys("Demo@1234");
		// driver.findElement(By.xpath("/html/body/main/div[2]/div/div/div[2]/form/div[2]/i[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.name("commit")).click();
		// selecting Role clicking on Clinic manager Role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[1]/div/div/div/div[2]")).click();
		Thread.sleep(1000);
		// add patient
		driver.findElement(By.xpath("/html/body/header/nav/ul/span[1]/li[1]/div/a/img")).click();
		Thread.sleep(1000);
		// driver.findElement(By.xpath("//*[@id=\"search_bar_panel\"]/span[1]/li[1]/div/a")).click();
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[3]/div[2]/span/span[1]/span"))
				.sendKeys(Keys.DOWN);
		Thread.sleep(1000);
		// driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[3]/div[2]/span/span[1]/span")).sendKeys(Keys.DOWN);
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[3]/div[2]/span/span[1]/span"))
				.sendKeys(Keys.ENTER);
		// details
		driver.findElement(By.id("first_name")).sendKeys("Demo");
		driver.findElement(By.id("lst_name")).sendKeys("Hv");
		Thread.sleep(1000);
		// WebElement m = driver.findElement(By.xpath("//label[text()='F']"));
		// m.click();
		Thread.sleep(1000);
		// driver.findElement(By.id("patient_master_dob")).click();
		// Thread.sleep(1000);
		// entering the age
		driver.findElement(
				By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[4]/div[5]/div[1]/span/span[1]/span"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys("5");
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys("May"); // april
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys("1990");
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		// country code
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[5]/div[2]/span/span[1]/span"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='+91']")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("nmbr")).sendKeys("8734987614");
		Thread.sleep(1000);
		driver.findElement(By.id("email")).sendKeys("Demodsixedcn1@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.id("address-line1")).sendKeys("Hyderabad");
		driver.findElement(By.name("adrs_line2")).sendKeys("Hyderabad");
		driver.findElement(By.id("landmark")).sendKeys("Ameerpet");
		Thread.sleep(3000);
		// profession
		driver.findElement(By.name("patient_master[profession]")).sendKeys("Student");
		// Referred by - web
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[10]/div[2]/a")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/form/div[3]/div/div[2]/div/div[1]/div/div[5]/div/div"))
				.click(); // others

		Thread.sleep(1000);
		// entering the name
		driver.findElement(By.id("other_name")).sendKeys("jay");
		Thread.sleep(1000);
		// entering the note
		driver.findElement(By.id("other_note")).sendKeys("demo notes");
		// clicking on the submit
		driver.findElement(By.xpath("/html/body/main/div/form/div[3]/div/div[2]/div/div[7]/span")).click();
		// Insurance
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[11]/div[2]/a")).click();
		driver.findElement(By.id("policy_no")).sendKeys("12345");
		driver.findElement(By.name("id_card")).sendKeys("13");
		Thread.sleep(2000);
		driver.findElement(By.xpath("/html/body/main/div/form/div[4]/div/div[2]/div[4]/span")).click();
		Thread.sleep(1000);
		// submit
		driver.findElement(By.id("update_submit")).click();
		Thread.sleep(2000);

		// clicking on the healthcoach img icon
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div[1]/div[3]/div/div/div/div/div/a[5]/img")).click();
		Thread.sleep(2000);
		// clicking on the book appointment
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[1]/div/div/div[2]/div[2]/div/a")).click();
		Thread.sleep(2000);
		// clicking on the start date
		driver.findElement(By.id("start_date")).click();
		Thread.sleep(2000);
		// selecting the date
		driver.findElement(By.xpath("//button[text()='17']")).click(); // 17
		Thread.sleep(1000);
		// clicking on the end date
		driver.findElement(By.id("end_date")).click();
		Thread.sleep(1000);
		// selecting the date
		driver.findElement(By.xpath("(//button[text()='20'])[2]")).click(); // 20
		Thread.sleep(1000);
		// clicking on the start time
		driver.findElement(By.id("start_time")).click();
		Thread.sleep(1000);
		// selecting the time
		driver.findElement(By.xpath("(//div[text()='11'])[1]")).click(); // 12
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//div[text()='AM'])[1]")).click(); // am
		Thread.sleep(1000);
		// 00
		driver.findElement(By.xpath("(//div[text()='00'])[1]")).click();
		Thread.sleep(1000);
		// clicking on the ok
		driver.findElement(By.xpath("(//button[text()='Ok'])[3]")).click();
		Thread.sleep(1000);

		// clicking on the end time
		driver.findElement(By.id("end_time")).click();
		Thread.sleep(1000);
		// clicking on the time
		driver.findElement(By.xpath("(//div[text()='10'])[3]")).click(); // 10
		Thread.sleep(1000);
		// clicking on the 00
		driver.findElement(By.xpath("(//div[text()='00'])[2]")).click(); // 00
		Thread.sleep(1000);
		// clicking on the ok
		driver.findElement(By.xpath("(//button[text()='Ok'])[4]")).click();
		Thread.sleep(2000);
		// clicking on the continue
		driver.findElement(By.xpath("/html/body/main/div/div[5]/div/div[2]/form/ul/li[1]/div[2]/div[3]/button"))
				.click();
		Thread.sleep(2000);
		// clicking on the address
		driver.findElement(By.xpath(
				"/html/body/main/div/div[5]/div/div[2]/form/ul/li[2]/div[2]/div[1]/div/div[2]/div/div/div/div[1]/div/div/div[2]"))
				.click();
		Thread.sleep(2000);
		// clicking on the cboxes procedures
		WebElement cbox1 = driver.findElement(By.xpath(
				"/html/body/main/div/div[5]/div/div[2]/form/ul/li[3]/div[2]/div/div/div[1]/div[2]/ul/li[1]/div/div[2]/label"));
		cbox1.click();
		Thread.sleep(2000);
		WebElement cbox2 = driver.findElement(By.xpath(
				"/html/body/main/div/div[5]/div/div[2]/form/ul/li[3]/div[2]/div/div/div[1]/div[2]/ul/li[2]/div/div[2]/label"));
		Thread.sleep(2000);
		cbox2.click();
		Thread.sleep(3000);
		// clicking on the continue
		driver.findElement(
				By.xpath("/html/body/main/div/div[5]/div/div[2]/form/ul/li[3]/div[2]/div/div/div[2]/button[1]"))
				.click();
		Thread.sleep(2000);
		// entering the amount
		driver.findElement(By
				.xpath("/html/body/main/div/div[5]/div/div[2]/form/ul/li[4]/div[2]/div[1]/div[1]/div[4]/div[2]/input"))
				.sendKeys("25000");
		Thread.sleep(1000);
		// clicking on the book now
		driver.findElement(By.id("bookNowBtn")).click();
		Thread.sleep(1000);
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		// clicking on the cash r.btn
		WebElement c = driver.findElement(By.xpath("//label[text()='Cash']"));
		c.click();
		Thread.sleep(1000);
		// entering the amount
		driver.findElement(By.id("advance_field")).sendKeys("37023");
		Thread.sleep(1000);
		// clicking on the comment
		driver.findElement(By.id("paymentComment")).click();
		Thread.sleep(1000);
		// comment
		driver.findElement(By.id("payment_cmnt")).sendKeys("test receipt comment 1");
		Thread.sleep(1000);
		// submit
		driver.findElement(By.xpath("(//a[text()='Ok'])[2]")).click();
		Thread.sleep(1000);
		// clicking on the submit btn
		driver.findElement(By.id("bookNowBtn")).click();
		Thread.sleep(1000);
		// printing
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[1]/div[1]/div/div[1]/a/img")).click();
		Thread.sleep(2000);
		Robot robot6 = new Robot();
		robot6.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		robot6.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		// clicking on the receipt id
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[5]/div[2]/div[2]/a")).click();
		Thread.sleep(3000);
		// clicking on the total receipt
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[5]/div[3]/div[1]/strong/span/a/img"))
				.click();
		Thread.sleep(3000);

		// clicking on the print
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[9]/a[1]/i")).click();
		Thread.sleep(3000);
		// clicking on the share invoice
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[9]/a[3]")).click();
		Thread.sleep(2000);
		// clicking on the submit
		driver.findElement(By.xpath("/html/body/main/div/div[12]/div/div[2]/form/div[2]/input")).click();
		Thread.sleep(5000);
		// driver.close();

	}
}