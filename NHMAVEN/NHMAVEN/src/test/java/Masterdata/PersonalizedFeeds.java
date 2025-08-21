package Masterdata;

//done
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class PersonalizedFeeds {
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
		action.moveToElement(driver.findElement(By.xpath("//a[text()='Master Data']"))).click().build().perform();
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[27]/a")).click();
		Thread.sleep(1000);
		// clicking on the add new personalized feeds
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(1000);
		// entering the title
		driver.findElement(By.id("personalized_feed_title")).sendKeys("About bp");
		// selecting the disease
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[2]/span/span[1]/span"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Hypertension (BP)']")).click();
		Thread.sleep(1000);
		// entering the description
		driver.findElement(By.id("personalized_feed_feed_desc")).sendKeys(
				"High blood pressure is a common condition that affects the body's arteries. It's also called hypertension. If you have high blood pressure, the force of the blood pushing against the artery walls is consistently too high. The heart has to work harder to pump blood.\r\n"
						+ "\r\n"
						+ "Blood pressure is measured in millimeters of mercury (mm Hg). In general, hypertension is a blood pressure reading of 130/80 mm Hg or higher.\r\n"
						+ "\r\n"
						+ "The American College of Cardiology and the American Heart Association divide blood pressure into four general categories. Ideal blood pressure is categorized as normal.)\r\n"
						+ "\r\n" + "Normal blood pressure. Blood pressure is 120/80 mm Hg or lower.\r\n"
						+ "Elevated blood pressure. The top number ranges from 120 to 129 mm Hg and the bottom number is below, not above, 80 mm Hg.\r\n"
						+ "Stage 1 hypertension. The top number ranges from 130 to 139 mm Hg or the bottom number is between 80 and 89 mm Hg.\r\n"
						+ "Stage 2 hypertension. The top number is 140 mm Hg or higher or the bottom number is 90 mm Hg or higher.\r\n"
						+ "Blood pressure higher than 180/120 mm Hg is considered a hypertensive emergency or crisis. Seek emergency medical help for anyone with these blood pressure numbers.\r\n"
						+ "\r\n"
						+ "Untreated, high blood pressure increases the risk of heart attack, stroke and other serious health problems. It's important to have your blood pressure checked at least every two years starting at age 18. Some people need more-frequent checks.\r\n"
						+ "\r\n"
						+ "Healthy lifestyle habits —such as not smoking, exercising and eating well — can help prevent and treat high blood pressure. Some people need medicine to treat high blood pressure.");
		Thread.sleep(1000);
		// sending the feed url - demo url
		driver.findElement(By.id("feed_url")).sendKeys("C:\\Users\\admin\\Downloads\\feed.jpg");
		Thread.sleep(2000);
		// sending the feed img
		driver.findElement(By.id("image_url")).sendKeys("C:\\Users\\admin\\Downloads\\feed.jpg");
		Thread.sleep(1000);
		// clicking on the save button
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[3]/input[1]")).click();
		Thread.sleep(3000);
		driver.close();
	}
}