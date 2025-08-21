package CRMLeader;

import org.openqa.selenium.By;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Dashboard {
	WebDriver driver = null;

	@Test(priority = 0)
	public void Dashboard() throws Exception {
	}

	@BeforeClass
	public void Login() throws Exception {
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "\\driver\\chromedriver131.exe");
		ChromeOptions co = new ChromeOptions();
		co.addArguments("--remote-allow-origins=*");
		driver = new ChromeDriver(co);
		co.setPageLoadStrategy(PageLoadStrategy.NONE);
		driver.get("https://customer.nanohealthplan.com/users/sign_in");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		driver.findElement(By.id("user_login")).sendKeys("sunilcm@gmail.com"); //9499490439
		Thread.sleep(1000);
		driver.findElement(By.id("user_password")).sendKeys("Demo@1234");
		Thread.sleep(2000);
		driver.findElement(By.name("commit")).click();
		Thread.sleep(3000);
		// selecting Role clicking on CRM Leader role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[12]/div/div/div/div[2]")).click();
		Thread.sleep(3000);
	}

	@AfterClass
	public void Close() {
	}

}
