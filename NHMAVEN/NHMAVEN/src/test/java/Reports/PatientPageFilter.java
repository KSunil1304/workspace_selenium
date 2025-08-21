package Reports;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class PatientPageFilter {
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
		// from the patient
		// mouse-hovering to the reports
		Actions reports = new Actions(driver);
		reports.moveToElement(driver.findElement(By.cssSelector("a#admin-reports"))).build().perform();
		Thread.sleep(1000);
		// clicking on the patients
		reports.moveToElement(driver.findElement(By.xpath("(//a[@id='admin-list-patients'])[1]"))).click().build()
				.perform();
		Thread.sleep(10000);
		// clicking on the filter
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		// wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.cssSelector("span#filter_ico>img")))).click();
		driver.findElement(By.cssSelector("span#filter_ico>img")).click();
		Thread.sleep(3000);
		// searching with program+startdate+enddate
		driver.findElement(By.xpath("(//span[@class='selection'])[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='NanoHealth-HYD'])[1]")).click();
		Thread.sleep(1000);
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
		Thread.sleep(3000);
		// clicking on the filter
		driver.findElement(By.cssSelector("span#filter_ico>img")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
		Thread.sleep(5000);
		// clicking on the filter img icon
		driver.findElement(By.cssSelector("span#filter_ico>img")).click();
		Thread.sleep(2000);
		// clicking on the ops status
		driver.findElement(By.xpath("(//span[@class='selection'])[3]")).click();
		Thread.sleep(1000);
		// selecting IP
		driver.findElement(By.xpath("(//li[text()='IP'])[1]")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(10000);
		// download
		driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[2]")).click();
		Thread.sleep(3000);
		// clicking on the filter
		driver.findElement(By.cssSelector("span#filter_ico>img")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
		Thread.sleep(5000);
		// clicking on the filter img icon
		driver.findElement(By.cssSelector("span#filter_ico>img")).click();
		Thread.sleep(2000);
		// clicking on the disease
		driver.findElement(By.xpath("(//span[@class='selection'])[5]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='Hypertension (BP)'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(5000);
		// download
		driver.findElement(By.xpath("(//a[@data-tooltip='Download'])[2]")).click();
		Thread.sleep(3000);
		// clicking on the filter
		driver.findElement(By.cssSelector("span#filter_ico>img")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
		Thread.sleep(5000);

		// clicking on the groups
		driver.findElement(By.xpath("//a[text()='Groups']")).click();
		Thread.sleep(1000);
		// searching group name
		driver.findElement(By.id("q_group_name_cont")).sendKeys("test");
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@name='commit'])[1]")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(2000);

		// clicking on the banner logo
		driver.findElement(By.xpath("(//a[@class='brand-logo'])[1]")).click();
		Thread.sleep(2000);
		// clicking on the clinic manager ip ward
		driver.findElement(By.xpath("(//div[@class='col s3 m2'])[10]")).click();
		Thread.sleep(2000);
		// hover the mouse on Reports
		Actions reports2 = new Actions(driver);
		Thread.sleep(1000);
		reports2.moveToElement(driver.findElement(By.id("admin-reports"))).build().perform();
		Thread.sleep(1000);
		reports2.moveToElement(driver.findElement(By.id("admin-list-patients"))).click().build().perform();
		Thread.sleep(10000);
		// clicking on the ip icon
		driver.findElement(By.xpath("(//a[@data-tooltip='IP Patients'])[1]")).click();
		Thread.sleep(5000);
		// mouse hovering to the ipicon
		Actions ip = new Actions(driver);
		ip.moveToElement(driver.findElement(By.xpath("(//span[@class='ip_card ip_ico'])[1]"))).build().perform();
		Thread.sleep(3000);
		driver.quit();
		// clicking on the banner logo
		driver.findElement(By.xpath("(//a[@class='brand-logo'])[1]")).click();
		Thread.sleep(2000);
		// clicking on the clinic manager ip ward
		driver.findElement(By.xpath("(//div[@class='col s3 m2'])[9]")).click();
		Thread.sleep(2000);

	}
}
