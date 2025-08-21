package Reports;

//d
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class Pharmacy {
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
		// selecting Role clicking on Clinic manager
		driver.findElement(By.xpath("//*[@id=\"account-selection\"]/div/div[2]/a[9]/div/div/div/div[2]")).click();
		Thread.sleep(2000);
		// hover the mouse on Reports
		// DAILY REPORT
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.id("admin-reports"))).build().perform();
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("brand-sale-list"))).build().perform();
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("phrmcy_daywise_report"))).click().build().perform();
		Thread.sleep(1000);
		// selecting the from and to dates
		driver.findElement(By.cssSelector("input#from-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='1'])[1]")).click();
		Thread.sleep(1000);
//				//todate
//				driver.findElement(By.cssSelector("input#to-date")).click();
//				Thread.sleep(1000);
		driver.findElement(By.name("commit")).click();
		Thread.sleep(3000);
		// Downloading the report
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(3000);
		// clicking on the bookings radio button
		WebElement bookings = driver.findElement(By.xpath("(//label[text()='Bookings'])[1]"));
		bookings.click();
		Thread.sleep(1000);
		// Downloading the report
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(3000);
		// clicking on the profit radio button
		WebElement profit = driver.findElement(By.xpath("(//label[text()='Profit'])[1]"));
		profit.click();
		Thread.sleep(1000);
		// Downloading the report
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);

		// PATIENTWISE REPORT
		Actions action1 = new Actions(driver);
		action1.moveToElement(driver.findElement(By.id("admin-reports"))).build().perform();
		Thread.sleep(1000);
		action1.moveToElement(driver.findElement(By.id("brand-sale-list"))).build().perform();
		Thread.sleep(1000);
		action1.moveToElement(driver.findElement(By.id("phrmcy_revenue_report"))).click().build().perform();
		Thread.sleep(1000);
		driver.findElement(By.id("from-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='1']")).click();
		Thread.sleep(1000);
		driver.findElement(By.name("commit")).click();
		Thread.sleep(2000);
		// clicking on the download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);
		// entering the patient name
		driver.findElement(By.id("q_patient_master_frst_nm_cont")).sendKeys("test");
		Thread.sleep(1000);
		driver.findElement(By.id("from-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='1']")).click();
		Thread.sleep(3000);
		driver.findElement(By.name("commit")).click();
		Thread.sleep(3000);
		// Downloading the report
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);
		// clicking on the payment gateway
		driver.findElement(By.xpath("(//span[@class='selection'])[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Cash']")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("from-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//div[@class='selects-container']/div[1]/input")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li/span[text()='October']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//button[text()='1']")).click();
		Thread.sleep(1000);
		driver.findElement(By.name("commit")).click();
		Thread.sleep(2000);
		// clicking on the download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);
		///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
		// clicking on the bookings
		WebElement book = driver.findElement(By.xpath("//label[text()='Bookings']"));
		book.click();
		Thread.sleep(1000);
		driver.findElement(By.id("from-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//div[@class='selects-container']/div[1]/input")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li/span[text()='October']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//button[text()='1']")).click();
		Thread.sleep(1000);
		driver.findElement(By.name("commit")).click();
		Thread.sleep(2000);
		// clicking on the bookings
		WebElement book1 = driver.findElement(By.xpath("//label[text()='Bookings']"));
		book1.click();
		Thread.sleep(1000);
		// clicking on the download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);

		// MONTHLY WISE REPORT
		Actions action2 = new Actions(driver);
		action2.moveToElement(driver.findElement(By.id("admin-reports"))).build().perform();
		Thread.sleep(1000);
		action2.moveToElement(driver.findElement(By.id("brand-sale-list"))).build().perform();
		Thread.sleep(1000);
		action2.moveToElement(driver.findElement(By.id("phrmcy_monthwise_report"))).click().build().perform();
		Thread.sleep(2000);
		// selecting the date and clicking on the search button
		driver.findElement(By.id("from-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//tr[@class='mtz-monthpicker'])[3]/td[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// driver.findElement(By.xpath("//button[text()='1']")).click(); // YEAR
		Thread.sleep(1000);
		driver.findElement(By.name("commit")).click();
		Thread.sleep(3000);
		// download
//				driver.findElement(By.xpath("//i[text()='file_download']")).click();
//				Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);
		// clicking on the bookings
		WebElement bookings2 = driver.findElement(By.xpath("//label[text()='Bookings']"));
		bookings2.click();
		Thread.sleep(1000);
		// selecting the date and clicking on the search button
		driver.findElement(By.id("from-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//tr[@class='mtz-monthpicker'])[3]/td[2]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// driver.findElement(By.xpath("//button[text()='1']")).click(); // YEAR
		Thread.sleep(1000);
		driver.findElement(By.name("commit")).click();
		Thread.sleep(3000);

		// clicking on the bookings
		WebElement bookings1 = driver.findElement(By.xpath("//label[text()='Bookings']"));
		bookings1.click();
		Thread.sleep(1000);
		// download
//				driver.findElement(By.xpath("//i[text()='file_download']")).click();
//				Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);
		// clicking on the profit
		WebElement profit2 = driver.findElement(By.xpath("//label[text()='Profit']"));
		profit2.click();
		Thread.sleep(1000);
		// selecting the date and clicking on the search button
		driver.findElement(By.id("from-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//tr[@class='mtz-monthpicker'])[3]/td[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// driver.findElement(By.xpath("//button[text()='1']")).click(); // YEAR
		Thread.sleep(1000);
		driver.findElement(By.name("commit")).click();
		Thread.sleep(3000);
		// clicking on the bookings
		WebElement bookings3 = driver.findElement(By.xpath("//label[text()='Profit']"));
		bookings3.click();
		Thread.sleep(1000);
		// download
//				driver.findElement(By.xpath("//i[text()='file_download']")).click();
//				Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);

		// BRANDWISE REPORT
		Actions action3 = new Actions(driver);
		action3.moveToElement(driver.findElement(By.id("admin-reports"))).build().perform();
		Thread.sleep(1000);
		action3.moveToElement(driver.findElement(By.id("brand-sale-list"))).build().perform();
		Thread.sleep(1000);
		action3.moveToElement(driver.findElement(By.id("phrmcy_brndwise_report"))).click().build().perform();
		Thread.sleep(2000);
		// selecting the date and clicking on the search
		driver.findElement(By.id("from-date")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='1']")).click();
		Thread.sleep(3000);
		driver.findElement(By.name("commit")).click();
		Thread.sleep(3000);
		// download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);
		// selecting the batch
		driver.findElement(By.xpath("(//span[@class='selection'])[2]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//li[text()='1234']")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(2000);
		// download
		driver.findElement(By.xpath("//i[text()='file_download']")).click();
		Thread.sleep(2000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);
		// driver.close();
	}
}