package LabTechnician;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Searching_appointments {
	public static void main(String[] args) throws Exception {
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "\\driver\\chromedriver120.exe");
		ChromeOptions co = new ChromeOptions();
		co.addArguments("--remote-allow-origins=*");
		WebDriver driver = new ChromeDriver(co);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://customer.nanohealthplan.com/users/sign_in");
		driver.manage().window().maximize();
		driver.findElement(By.id("user_login")).sendKeys("Lt@yourclinic.com");
		driver.findElement(By.id("user_password")).sendKeys("Demo@123");
		// driver.findElement(By.xpath("/html/body/main/div[2]/div/div/div[2]/form/div[2]/i[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.name("commit")).click();
		Thread.sleep(2000);
		// searching the appointments
		driver.findElement(By.id("q_appointment_id_cont")).sendKeys("500330");
		Thread.sleep(2000);
		driver.findElement(By.name("commit")).click();
		Thread.sleep(2000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(5000);
		driver.findElement(By.id("q_patient_master_frst_nm_or_patient_master_lst_nm_cont")).sendKeys("test");
		Thread.sleep(2000);
		driver.findElement(By.name("commit")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("//a[text()='Reset']")).click();
		Thread.sleep(5000);
		// status
		driver.findElement(By.id("q_apmnt_status_cont")).sendKeys("completed");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[text()='Collected']")).click();
		Thread.sleep(1000);

		/*
		 * //clicking on the id
		 * driver.findElement(By.xpath("//a[text()='929738']")).click();
		 * Thread.sleep(2000); driver.navigate().to(
		 * "https://customer.nanohealthplan.com/lab_technician_orders?role=Lab_Technician"
		 * ); Thread.sleep(3000);
		 */

		driver.findElement(By.xpath("//a[text()='Delivered']")).click();
		Thread.sleep(3000);

		driver.findElement(By.xpath("//a[text()='Digitalized']")).click();
		Thread.sleep(3000);

		driver.findElement(By.xpath("//a[text()='Approved']")).click();
		Thread.sleep(3000);

		driver.findElement(By.xpath("//a[text()='Completed']")).click();
		Thread.sleep(3000);

		/*
		 * Robot robot = new Robot(); for(int i = 0; i<2; i++) {
		 * robot.keyPress(KeyEvent.VK_PAGE_DOWN); } //searching the appointments
		 * driver.findElement(By.xpath("//a[text()='953667']")).click();
		 * Thread.sleep(2000); driver.findElement(By.name("commit")).click();
		 * Thread.sleep(2000); //reset
		 * driver.findElement(By.xpath("//a[text()='Reset']")).click();
		 * Thread.sleep(5000);
		 */

	}

}