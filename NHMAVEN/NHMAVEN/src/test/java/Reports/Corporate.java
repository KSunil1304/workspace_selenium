package Reports;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class Corporate {
	public static void main(String[] args) throws Exception {
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "\\driver\\chromedriver120.exe");
		ChromeOptions co = new ChromeOptions();

		co.addArguments("--remote-allow-origins=*");
		WebDriver driver = new ChromeDriver(co);
		co.setPageLoadStrategy(PageLoadStrategy.NONE);
		driver.get("https://customer.nanohealthplan.com/users/sign_in");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("user_login")).sendKeys("sunilcm@gmail.com");
		driver.findElement(By.id("user_password")).sendKeys("Demo@1234");
		driver.findElement(By.name("commit")).click();
		Thread.sleep(1000);
		// selecting Role clicking on Clinic manager Role
		driver.findElement(By.xpath("//*[@id=\"account-selection\"]/div/div[2]/a[9]/div/div/div/div[2]")).click();
		// hover the mouse on Reports
		Actions action = new Actions(driver);
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("admin-reports"))).build().perform();
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("corprate-list"))).click().build().perform();
		Thread.sleep(1000);
		// clicking on the add button
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(1000);
		// entering the corporate name
		driver.findElement(By.id("corp_master_corp_name")).sendKeys("Automation corporate");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// clicking on the drop down
		driver.findElement(By.xpath("(//span[@class='selection'])[2]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='NanoHealth-HYD']")).click();
		Thread.sleep(1000);
		// clicking on the save
		driver.findElement(By.xpath("(//div[@class='modal-footer'])[1]/input[1]")).click();
		Thread.sleep(2000);
		driver.navigate().refresh();
		Thread.sleep(1000);
		// clicking on the dropdown
		driver.findElement(By.xpath("//span[@class='selection']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Automation corporate']")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("//input[@value='Search']")).click();
		Thread.sleep(2000);
		// mouse hovering to the active/inactive
		Actions action1 = new Actions(driver);
		action1.moveToElement(driver.findElement(By.xpath("//td[@class='ip_modal']/a[4]"))).build().perform();
		Thread.sleep(1000);
		action1.moveToElement(driver.findElement(By.xpath("//td[@class='ip_modal']/a[4]"))).click().build().perform();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//a[text()='Yes']")).click();
		Thread.sleep(1000);
		driver.navigate().refresh();
		// clicking on the inactive
		driver.findElement(By.xpath("//a[text()='Inactive']")).click();
		Thread.sleep(1000);
		// mouse hovering to the active
		Actions action2 = new Actions(driver);
		action2.moveToElement(driver.findElement(By.xpath("(//tbody[@id='saved-corps'])[2]/tr/td[5]/a/img"))).build()
				.perform();
		Thread.sleep(1000);
		action2.moveToElement(driver.findElement(By.xpath("(//tbody[@id='saved-corps'])[2]/tr/td[5]/a/img"))).click()
				.build().perform();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//a[text()='Yes']")).click();
		Thread.sleep(1000);
		driver.navigate().refresh();
		// clicking on the dropdown
		driver.findElement(By.xpath("//span[@class='selection']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Automation corporate']")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("//input[@value='Search']")).click();
		Thread.sleep(2000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);
	}
}
