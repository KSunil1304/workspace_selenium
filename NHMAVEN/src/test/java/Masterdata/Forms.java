package Masterdata;

//done
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class Forms {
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
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[22]/a")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(1000);
		// entering the template name
		driver.findElement(By.id("custom_template_pdf_detail_template_name")).sendKeys("Demo Template132");
		Thread.sleep(1000);
		// selecting the service
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/form/div[2]/div[3]/span/span[1]/span/ul/li/input"))
				.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Doctor Consultation']")).click();
		Thread.sleep(1000);
		// sending the header image [demo]
		driver.findElement(By.id("custom_template_pdf_detail_template_header_url"))
				.sendKeys("C:\\Users\\admin\\Downloads\\header.png");
		Thread.sleep(2000);
		// sending the footer image [demo]
		driver.findElement(By.id("custom_template_pdf_detail_footer_header_url"))
				.sendKeys("C:\\Users\\admin\\Downloads\\footer.png");
		Thread.sleep(1000);
		// entering the header height
		driver.findElement(By.id("custom_template_pdf_detail_template_header_height")).sendKeys("80");
		Thread.sleep(1000);
		// entering the footer height
		driver.findElement(By.id("custom_template_pdf_detail_template_footer_height")).sendKeys("30");
		Thread.sleep(1000);
		// clicking on the save
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/form/div[4]/input[2]")).click();
		Thread.sleep(3000);
		driver.close();
	}
}