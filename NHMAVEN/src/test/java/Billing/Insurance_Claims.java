package Billing;

//wip
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class Insurance_Claims {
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
		driver.findElement(By.xpath("//*[@id=\"account-selection\"]/div/div[2]/a[9]/div/div/div/div[2]")).click();
		Thread.sleep(1000);
		Thread.sleep(1000);
		// hover the mouse on Reports
		Actions action = new Actions(driver);
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("admin-billing-tab"))).build().perform();
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("insClaims_report"))).click().build().perform();
		Thread.sleep(1000);
		// patient name
		driver.findElement(By.id("q_patient_master_frst_nm_or_patient_master_lst_nm_eq")).sendKeys("sneha");
		Thread.sleep(2000);
		// search
		driver.findElement(By.xpath("//input[@value='Search']")).click();
		Thread.sleep(3000);
		// invoice
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div/table/tbody/tr/td[8]/a[1]/img")).click();
		Thread.sleep(3000);
		String parentwindow = driver.getWindowHandle();
		// health insurance claim sheet
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div/table/tbody/tr/td[8]/a[2]/img")).click();
		Thread.sleep(3000);
		Set<String> childwindow = driver.getWindowHandles();
		for (String handle : childwindow) {
			if (!childwindow.equals(parentwindow)) {
				driver.switchTo().window(parentwindow);
			}
		}
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/form/div/div/div[6]/a")).click();
		Thread.sleep(3000);
	}
}