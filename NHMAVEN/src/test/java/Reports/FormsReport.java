package Reports;

//done
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class FormsReport {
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
		Thread.sleep(2000);

		// hover the mouse on Reports
		Actions action = new Actions(driver);
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("admin-reports"))).build().perform();
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("forms_report"))).click().build().perform();
		Thread.sleep(1000);
		// selecting the program and clicking on the search button
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/form/div/div/div[1]/span/span[1]/span/span[1]"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='NanoHealth-HYD']")).click();
		Thread.sleep(1000);
		driver.findElement(By.name("commit")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);
		// selecting the program,selecting the Form and clicking on the search button
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/form/div/div/div[1]/span/span[1]/span/span[1]"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='NanoHealth-HYD']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/form/div/div/div[2]/span/span[1]/span/span[1]"))
				.click();
		Thread.sleep(1000);
		// selected form = registration
		driver.findElement(By.xpath("(//li[text()='Registration'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.name("commit")).click();
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);
		// selecting the program,selecting the date and clicking on the search button
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/form/div/div/div[1]/span/span[1]/span/span[1]"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='NanoHealth-HYD']")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("from-date")).click();
		Thread.sleep(1000);
		// date
		driver.findElement(By.xpath("//button[text()='1']")).click();
		Thread.sleep(1000);
		driver.findElement(By.name("commit")).click();
		Thread.sleep(10000);
		// clicking on the reset button
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(1000);
		// clicking on the user dropdown
		driver.findElement(By.xpath("(//span[@class='selection'])[3]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//li[text()='New'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.name("commit")).click();
		Thread.sleep(2000);
		// clicking on the reset button
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(1000);
		// clicking on the user dropdown
		driver.findElement(By.xpath("(//span[@class='selection'])[3]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//li[text()='Existing'])[1]")).click();
		Thread.sleep(1000);
		Thread.sleep(1000);
		driver.findElement(By.name("commit")).click();
		Thread.sleep(2000);
		// clicking on the reset button
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(1000);

	}
}