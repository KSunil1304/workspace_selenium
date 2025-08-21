package Masterdata;

//done
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class MedicineTypes {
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
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[25]/a")).click();
		Thread.sleep(1000);
		// clicking on the add new vaccine +
		driver.findElement(By.xpath("//i[text()='add']")).click();
		Thread.sleep(1000);
		// entering the medicine name
		driver.findElement(By.id("medicine_type_master_medicine_type_name")).sendKeys("Demo Medicine921");
		Thread.sleep(1000);
		// selecting the start date
		driver.findElement(By.id("medicine_type_master_effctv_dt")).click();
		Thread.sleep(1000);
		// 18
		driver.findElement(By.xpath("//button[text()='1']")).click();
		Thread.sleep(1000);
		// selecting the end date
		driver.findElement(By.id("medicine_type_master_trmntn_dt")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/div[33]/div/div[2]/div[1]/div[1]/div/div[2]/input")).click();
		Thread.sleep(1000);
		// 2026
		driver.findElement(By.xpath("/html/body/ul[3]/li[14]")).click();
		Thread.sleep(1000);
		// apr 1
		driver.findElement(By.xpath("(//button[text()='1'])[2]")).click();
		Thread.sleep(1000);

		/*
		 * //selecting the end date
		 * driver.findElement(By.id("medicine_type_master_trmntn_dt")).click();
		 * Thread.sleep(1000);
		 * driver.findElement(By.xpath("(//button[text()='25'])[2]")).click();
		 * Thread.sleep(1000);
		 */
		// sending the medicine image
		driver.findElement(By.id("icon_img_url")).sendKeys("C:\\Users\\admin\\Downloads\\medicine.png");
		Thread.sleep(1000);
		// clicking on the save button
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div[2]/form/div[3]/input[1]")).click();
		Thread.sleep(5000);
		driver.close();
	}
}