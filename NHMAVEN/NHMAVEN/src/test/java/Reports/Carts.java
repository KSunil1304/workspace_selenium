package Reports;

//done
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class Carts {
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
		action.moveToElement(driver.findElement(By.id("admin-carts"))).click().build().perform();
		Thread.sleep(1000);
		// entering the name
		driver.findElement(By.id("q_patient_master_frst_nm_or_patient_master_lst_nm_cont")).sendKeys("Test");
		Thread.sleep(1000);
//		// from-date
//		driver.findElement(By.id("q_created_at_gteq")).click();
//		Thread.sleep(1000);
//		// 20
//		driver.findElement(By.xpath("//button[text()='1']")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.id("q_created_at_lteq")).click();
//		Thread.sleep(1000);
//		// 25
//		driver.findElement(By.xpath("(//td[contains(@class,'is-today')])[2]/button")).click();
//		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);
		// searching through phone
		driver.findElement(By.id("q_patient_master_nmbr_cont")).sendKeys("8790098500");
		Thread.sleep(1000);
		// from-date
		driver.findElement(By.id("q_created_at_gteq")).click();
		Thread.sleep(1000);
		// 20
		driver.findElement(By.xpath("//button[text()='1']")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("q_created_at_lteq")).click();
		Thread.sleep(1000);
		// 25
		driver.findElement(By.xpath("(//td[contains(@class,'is-today')])[2]/button")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);
		// clicking on the view
		driver.findElement(By.xpath("(//a[text()='View'])[1]")).click();
		Thread.sleep(2000);
		// closing
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[1]/span/i")).click();
		Thread.sleep(2000);

	}
}