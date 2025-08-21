package Masterdata;

//change end date
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class Diseaseprogram {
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
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[1]/a")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(1000);
		// entering the program name
		driver.findElement(By.id("package_master_pckg_nm")).sendKeys("Programpro116");
		Thread.sleep(1000);
		// selecting the effective date
		driver.findElement(By.id("package_master_start_date")).click();
		Thread.sleep(1000);
		// 20
		driver.findElement(By.xpath("//button[text()='22']")).click();
		Thread.sleep(1000);
		// selecting the end date
		driver.findElement(By.id("package_master_end_date")).click();
		Thread.sleep(1000);
		// 28
		driver.findElement(By.xpath("(//button[text()='29'])[2]")).click();
		Thread.sleep(1000);
		// entering the duration
		driver.findElement(By.id("duration")).sendKeys("2");
		Thread.sleep(1000);
		// selecting the months
		driver.findElement(
				By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[1]/div[5]/div/span/span[1]/span/span[1]"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Weeks']")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("package_master_pckg_desc")).sendKeys("demo disease program");
		Thread.sleep(1000);
		// sending the demo pro.image
		driver.findElement(By.id("package_image_url")).sendKeys("C:\\Users\\admin\\Downloads\\program.png");
		Thread.sleep(1000);
		WebElement print = driver.findElement(By.xpath("//label[text()='Print description']"));
		print.click();
		Thread.sleep(1000);
		WebElement radio = driver.findElement(By.xpath("//label[text()='Is Visible Web']"));
		radio.click();
		Thread.sleep(1000);
		driver.findElement(
				By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[2]/div[5]/div/span/span[1]/span/span[1]"))
				.click();
		Thread.sleep(1000);
		// driver.findElement(By.xpath("//li[text()='CardiologyPackage s']")).click();
		driver.findElement(By.xpath("//li[text()='CardiologyPackage s']")).click();
		Thread.sleep(1000);
		driver.findElement(
				By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[3]/div/div/div[1]/span/span[1]/span")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Doctor Consultation']")).click();
		Thread.sleep(1000);
		// selecting the service name
		driver.findElement(
				By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[3]/div/div/div[2]/span/span[1]/span")).click();
		// selecting the whose resp
		driver.findElement(
				By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[3]/div/div/div[4]/div[2]/span/span[1]/span"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Doctor']")).click();
		// entering the cost
		driver.findElement(By.id("package_master_patient_package_details_attributes_0_service_cost")).sendKeys("1000");
		// entering the gst
		driver.findElement(By.id("package_master_patient_package_details_attributes_0_gst_amt")).sendKeys("9");
		// entering the pay %
		driver.findElement(By.id("package_master_patient_package_details_attributes_0_min_pay")).sendKeys("40");
		// entering the time cycle
		driver.findElement(By.id("package_master_patient_package_details_attributes_0_time_cycle")).sendKeys("1");
		// selecting the time cycle type i.e dys,weeks,months etc.
		driver.findElement(By.xpath(
				"/html/body/main/div/div[3]/div/div[2]/form/div[3]/div/div/div[5]/div[5]/span/span[1]/span/span[1]"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Weeks']")).click();
		Thread.sleep(1000);
		// entering the time
		driver.findElement(By.id("package_master_patient_package_details_attributes_0_service_time")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//div[text()='12']")).click(); // 12
		Thread.sleep(1000);
		driver.findElement(By.xpath("//div[text()='30']")).click(); // 30 mins
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='Ok'])[1]")).click();
		Thread.sleep(1000);
		// clicking on the submit btn
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[6]/input[1]")).click();
		Thread.sleep(2000);
		// driver.close();

	}
}