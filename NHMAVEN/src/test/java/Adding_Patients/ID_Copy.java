package Adding_Patients;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class ID_Copy {
	public static void main(String[] args) throws Exception {
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "//driver//chromedriver120.exe");
		ChromeOptions co = new ChromeOptions();
		co.addArguments("--remote-allow-origins=*");
		WebDriver driver = new ChromeDriver(co);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://customer.nanohealthplan.com/users/sign_in");
		driver.manage().window().maximize();
		driver.findElement(By.id("user_login")).sendKeys("sunilcm@gmail.com");
		driver.findElement(By.id("user_password")).sendKeys("Demo@1234");
		// driver.findElement(By.xpath("/html/body/main/div[2]/div/div/div[2]/form/div[2]/i[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.name("commit")).click();
		// selecting Role clicking on Clinic manager Role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[9]/div/div/div/div[2]")).click();
		Thread.sleep(1000);
		// add patient
		driver.findElement(By.xpath("/html/body/header/nav/ul/span[1]/li[1]/div/a/img")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[3]/div[2]/span/span[1]/span"))
				.sendKeys(Keys.DOWN);
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[3]/div[2]/span/span[1]/span"))
				.sendKeys(Keys.ENTER);
		// details
		driver.findElement(By.id("first_name")).sendKeys("Demo");
		driver.findElement(By.id("lst_name")).sendKeys("IDcopy");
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
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys("21");
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/span/span/span[1]/input")).sendKeys("Apr"); // april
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
		driver.findElement(By.id("nmbr")).sendKeys("7754491224");
		Thread.sleep(1000);
		driver.findElement(By.id("email")).sendKeys("demom01234@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.id("address-line1")).sendKeys("Hyderabad");
		driver.findElement(By.name("adrs_line2")).sendKeys("Hyderabad");
		driver.findElement(By.id("landmark")).sendKeys("Ameerpet");
		Thread.sleep(3000);
		// profession
		driver.findElement(By.name("patient_master[profession]")).sendKeys("Student");
		Thread.sleep(1000);
		// Referred by - web
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[10]/div[2]/a")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/form/div[3]/div/div[2]/div/div[1]/div/div[2]/div/div"))
				.click(); // web
		Thread.sleep(1000);
		// selecting facebook from web
		driver.findElement(By.xpath("/html/body/main/div/form/div[3]/div/div[2]/div/div[6]/div/div[1]/i")).click(); // facebook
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
		Thread.sleep(5000);
		driver.navigate().to("https://customer.nanohealthplan.com/admin/search_patients");
		Thread.sleep(1000);
		// mouse hover on the patients name
		Actions action1 = new Actions(driver);
		action1.moveToElement(driver
				.findElement(By.xpath("/html/body/main/div[1]/div[3]/div/div/div/form/table/tbody/tr[1]/td[3]/div/a")))
				.build().perform();
		Thread.sleep(1000);
		action1.moveToElement(driver.findElement(By.xpath(
				"/html/body/main/div[1]/div[3]/div/div/div/form/table/tbody/tr[1]/td[3]/div/div/div/div[2]/div[3]/img")))
				.click().build().perform();
		Thread.sleep(5000);

		// searching the id by pasting id
		driver.findElement(By.id("frst_nm")).click();
		Thread.sleep(1000);
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		Thread.sleep(2000);
		String ds = driver.findElement(By.id("frst_nm")).getText();
		Thread.sleep(2000);
		Robot robot1 = new Robot();
		robot1.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(3000);

	}
}
