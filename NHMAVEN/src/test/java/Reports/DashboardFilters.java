package Reports;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DashboardFilters {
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
		Thread.sleep(3000);

		// clicking on the filter from clinic manager dashboard
		driver.findElement(By.cssSelector("span#header_filter_ico>img")).click();
		Thread.sleep(3000);
		// searching with patient id
		driver.findElement(By.cssSelector("input#q_ptnt_rgstrtn_id_cont")).sendKeys("NHIN1697786754321");
		Thread.sleep(2000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(5000);
		// download
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[2]"))))
				.click();
		// driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[2]")).click();
		Thread.sleep(2000);
		// clicking on the dashboard
		driver.findElement(By.xpath("//ul[@class='row ']/li[1]/a[1]")).click();
		Thread.sleep(2000);
		// clicking on the filter
		driver.findElement(By.cssSelector("span#header_filter_ico>img")).click();
		Thread.sleep(5000);
		// searching with patient name
		driver.findElement(By.cssSelector("input#q_frst_nm_or_lst_nm_cont")).sendKeys("Sunil");
		Thread.sleep(2000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(5000);
		// download
		// download
		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait1.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[2]"))))
				.click();
		// driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[2]")).click();
		Thread.sleep(2000);
		// clicking on the dashboard
		driver.findElement(By.xpath("//ul[@class='row ']/li[1]/a[1]")).click();
		Thread.sleep(2000);
		// clicking on the filter
		driver.findElement(By.cssSelector("span#header_filter_ico>img")).click();
		Thread.sleep(3000);
		// searching with mobile
		driver.findElement(By.cssSelector("input#q_nmbr_cont")).sendKeys("8790098500");
		Thread.sleep(2000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(5000);
		// download
		// download
		WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait2.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[2]"))))
				.click();
		// driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[2]")).click();
		Thread.sleep(2000);
		// clicking on the dashboard
		driver.findElement(By.xpath("//ul[@class='row ']/li[1]/a[1]")).click();
		Thread.sleep(2000);
		// clicking on the filter
		driver.findElement(By.cssSelector("span#header_filter_ico>img")).click();
		Thread.sleep(3000);
		// disease+program
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//li[text()='Hypertension (BP)'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//span[@class='selection'])[3]")).click();
		driver.findElement(By.xpath("(//span[@class='selection'])[3]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//li[text()='NanoHealth-HYD'])[1]")).click();
		Thread.sleep(2000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(5000);
		// download
		// download
		WebDriverWait wait3 = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait3.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[2]"))))
				.click();
		// driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[2]")).click();
		Thread.sleep(2000);
		// clicking on the dashboard
		driver.findElement(By.xpath("//ul[@class='row ']/li[1]/a[1]")).click();
		Thread.sleep(2000);
		// clicking on the filter
		driver.findElement(By.cssSelector("span#header_filter_ico>img")).click();
		Thread.sleep(3000);
		// service+source+startdate+enddate
		driver.findElement(By.xpath("(//span[@class='selection'])[6]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//li[text()='Lab'])[1]")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("(//span[@class='selection'])[7]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//li[text()='FBS'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// fromdate
		driver.findElement(By.cssSelector("input#q_created_at_gteq")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("//button[text()='1']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// enddate
		driver.findElement(By.cssSelector("input#q_created_at_lteq")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//td[@class='is-today'])[2]/button")).click();
		Thread.sleep(2000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(5000);
		// download
		// download
		WebDriverWait wait4 = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait4.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[2]"))))
				.click();
		// driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[2]")).click();
		Thread.sleep(2000);
		// clicking on the dashboard
		driver.findElement(By.xpath("//ul[@class='row ']/li[1]/a[1]")).click();
		Thread.sleep(2000);
		// clicking on the filter
		driver.findElement(By.cssSelector("span#header_filter_ico>img")).click();
		Thread.sleep(3000);
		// blood group
		driver.findElement(By.xpath("(//span[@class='selection'])[10]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//li[text()='O+'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		Thread.sleep(2000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(5000);
		// download
		WebDriverWait wait6 = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait6.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[2]"))))
				.click();
		// driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[2]")).click();
		Thread.sleep(2000);
		// clicking on the dashboard
		driver.findElement(By.xpath("//ul[@class='row ']/li[1]/a[1]")).click();
		Thread.sleep(2000);
		// clicking on the filter
		driver.findElement(By.cssSelector("span#header_filter_ico>img")).click();
		Thread.sleep(3000);
		// fromdate
		driver.findElement(By.cssSelector("input#q_created_at_gteq")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("//button[text()='1']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// enddate
		driver.findElement(By.cssSelector("input#q_created_at_lteq")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//td[@class='is-today'])[2]/button")).click();
		Thread.sleep(2000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(10000);
		// download
		WebDriverWait wait7 = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait7.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[2]"))))
				.click();
		// driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[2]")).click();
		Thread.sleep(5000);

//			// from the patient
//			// mouse-hovering to the reports
//			Actions reports = new Actions(driver);
//			reports.moveToElement(driver.findElement(By.cssSelector("a#admin-reports"))).build().perform();
//			Thread.sleep(1000);
//			// clicking on the patients
//			reports.moveToElement(driver.findElement(By.xpath("(//a[@id='admin-list-patients'])[1]"))).click().build()
//					.perform();
//			Thread.sleep(10000);
//			// clicking on the filter
//			// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
//			// wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.cssSelector("span#filter_ico>img")))).click();
//			driver.findElement(By.cssSelector("span#filter_ico>img")).click();
//			Thread.sleep(3000);
//			// searching with program+startdate+enddate
//			driver.findElement(By.xpath("(//span[@class='selection'])[2]")).click();
//			Thread.sleep(1000);
//			driver.findElement(By.xpath("(//li[text()='NanoHealth-HYD'])[1]")).click();
//			Thread.sleep(1000);
//			// startdate
//			driver.findElement(By.cssSelector("input#q_created_at_gteq")).click();
//			Thread.sleep(1000);
//			driver.findElement(By.xpath("//button[text()='1']")).click();
//			Thread.sleep(1000);
//			// enddate
//			driver.findElement(By.cssSelector("input#q_created_at_lteq")).click();
//			Thread.sleep(1000);
//			driver.findElement(By.xpath("(//td[@class='is-today'])[2]/button")).click();
//			Thread.sleep(1000);
//			// search
//			driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
//			Thread.sleep(5000);
//			// download
//			driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[2]")).click();
//			Thread.sleep(3000);
//			// clicking on the filter
//			driver.findElement(By.cssSelector("span#filter_ico>img")).click();
//			Thread.sleep(3000);
//			// reset
//			driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
//			Thread.sleep(5000);

		// from the masterdata
		// mouse-hovering to the reports
		Actions md = new Actions(driver);
		md.moveToElement(driver.findElement(By.cssSelector("a#admin-reports"))).build().perform();
		Thread.sleep(1000);
		// clicking on the masterdata
		md.moveToElement(driver.findElement(By.xpath("(//a[text()='Master Data'])[1]"))).click().build().perform();
		Thread.sleep(5000);
		// clicking on the filter icon
		driver.findElement(By.cssSelector("span#header_filter_ico>img")).click();
		Thread.sleep(3000);
		driver.findElement(By.cssSelector("input#q_frst_nm_or_lst_nm_cont")).sendKeys("sunil");
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(10000);
		// download
		driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[2]")).click();
		Thread.sleep(5000);
		// clicking on the filter icon
		driver.findElement(By.cssSelector("span#header_filter_ico>img")).click();
		Thread.sleep(3000);
		// startdate
		driver.findElement(By.cssSelector("input#q_created_at_gteq")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='1']")).click();
		Thread.sleep(1000);
		// enddate
		driver.findElement(By.cssSelector("input#q_created_at_lteq")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//td[@class='is-today'])[2]/button")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(5000);
		// download
		driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[2]")).click();
		Thread.sleep(000);
		// clicking on the filter
		driver.findElement(By.cssSelector("span#filter_ico>img")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
		Thread.sleep(5000);

	}
}
