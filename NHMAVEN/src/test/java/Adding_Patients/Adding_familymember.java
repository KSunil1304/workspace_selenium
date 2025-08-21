package Adding_Patients;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Adding_familymember {
	public static void main(String[] args) throws Exception {
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "\\driver\\chromedriver120.exe");
		WebDriver driver = new ChromeDriver();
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
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("/html/body/header/nav/ul/span[1]/li[1]/div/a/img")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[3]/div[2]/span/span[1]/span"))
				.sendKeys(Keys.DOWN);
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[3]/div[2]/span/span[1]/span"))
				.sendKeys(Keys.DOWN);
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[3]/div[2]/span/span[1]/span"))
				.sendKeys(Keys.ENTER);
		// details
		driver.findElement(By.id("first_name")).sendKeys("demo");
		driver.findElement(By.id("lst_name")).sendKeys("patienttt");
		Thread.sleep(1000);
		WebElement m = driver.findElement(By.xpath("//label[text()='F']"));
		m.click();
		// driver.findElement(By.id("patient_master_dob")).click();
		Thread.sleep(1000);
		// entering the age
		driver.findElement(By.id("age")).sendKeys("30");
		Thread.sleep(1000);
		// country code
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[5]/div[2]/span/span[1]/span"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='+91']")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("nmbr")).sendKeys("9922498890");
		Thread.sleep(1000);
		driver.findElement(By.id("email")).click();
		Thread.sleep(3000);
		// clicking on the here
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div/ul/li/div/div[5]/div[1]/div[3]/span/a"))
				.click();
		Thread.sleep(2000);
		// entering the gmail
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/div/div[3]/form/div[3]/div[4]/input"))
				.sendKeys("demopat123@gmail.com");
		Thread.sleep(1000);
		// selecting the relation
		driver.findElement(
				By.xpath("/html/body/main/div/div[3]/div/div[2]/div/div[3]/form/div[4]/div[2]/span/span[1]/span"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Mother']")).click();
		Thread.sleep(1000);
		Robot robot2 = new Robot();
		robot2.keyPress(KeyEvent.VK_CONTROL);
		robot2.keyPress(KeyEvent.VK_SUBTRACT);
		robot2.keyPress(KeyEvent.VK_SUBTRACT);
		robot2.keyPress(KeyEvent.VK_CONTROL);
		Thread.sleep(2000);
		// clicking on the home address checkbox
		WebElement cbox = driver
				.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/div/div[3]/form/div[5]/div/div[1]/label"));
		cbox.click();
		Thread.sleep(2000);
		// submit
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/div/div[3]/form/div[6]/input[1]")).click();
		Thread.sleep(5000);
		driver.close();
	}
}