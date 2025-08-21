package Bookings;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class Delete_patient {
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
		Thread.sleep(2000);
		// selecting Role clicking on Clinic manager Role
		driver.findElement(By.xpath("//*[@id=\"account-selection\"]/div/div[2]/a[2]/div/div/div/div[2]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.id("admin-reports"))).build().perform();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		try {
			action.moveToElement(driver.findElement(By.id("admin-list-patients"))).click().build().perform();
			Thread.sleep(2000);
		} catch (Exception e) {
			// TODO: handle exception
		}
		for (int i = 0; i <= 12; i++) {
			Thread.sleep(2000);
			if (driver.findElement(By.xpath("/html/body/main/div/div[2]/div[20]/div/div[1]/span/i")).isDisplayed()) {
				driver.findElement(By.xpath("/html/body/main/div/div[2]/div[20]/div/div[1]/span/i")).click();
				Thread.sleep(1000);
				driver.findElement(By.id("admin-billing-tab")).click();
				// clicking on the delete
				driver.findElement(By.xpath("/html/body/header/div[1]/nav[2]/div/ul/li[7]/a")).click();
				Thread.sleep(1000);
			} else {
				// clicking on the delete
				driver.findElement(By.xpath("/html/body/header/div[1]/nav[2]/div/ul/li[7]/a")).click();
				Thread.sleep(1000);
			}

			// deleteing
			driver.findElement(By.xpath("//button[text()='Confirm!']")).click();
			Thread.sleep(1000);
		}
	}
}