package Masterdata;
//issue in event not showing after selecting the program
import java.awt.Robot;
import java.awt.event.KeyEvent;
//w
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
public class Screening_Camps {
	public static void main(String[] args) throws Exception {
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "\\driver\\chromedriver.exe");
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
		//selecting Role clicking on Clinic manager Role
		driver.findElement(By.xpath("//*[@id=\"account-selection\"]/div/div[2]/a[1]/div/div/div/div[2]")).click();
		Thread.sleep(1000);
		//hover the mouse on Reports
		Actions action = new Actions(driver); Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("admin-reports"))).build().perform(); 
		action.moveToElement(driver.findElement(By.xpath("//a[text()='Master Data']"))).click().build().perform();
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div[23]/a")).click();
		Thread.sleep(1000);
		//clicking on the add new camp
		driver.findElement(By.xpath("//i[text()='add']")).click();
		//entering the camp name
		Thread.sleep(1000);
		driver.findElement(By.id("camp_name")).sendKeys("Demo Camp123456");
		Thread.sleep(1000);
		//selecting the camp type
		driver.findElement(By.xpath("/html/body/main/div[1]/div[2]/div[3]/div/form/div/div/div[1]/div[2]/span/span[1]/span")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Doctor Consultation']")).click();
		Thread.sleep(2000);
		//selecting the doctor
		//driver.findElement(By.xpath("/html/body/main/div[1]/div[2]/div[3]/div/form/div/div/div[1]/div[4]/span/span[1]/span/ul/li/input")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Harshitha Jain']")).click();
		//selecting the location
		driver.findElement(By.xpath("/html/body/main/div[1]/div[2]/div[3]/div/form/div/div/div[1]/div[8]/span/span[1]/span")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//li[text()='HanumanNagar']")).click();
		Thread.sleep(1000);
		//selecting the programs
		//driver.findElement(By.xpath("/html/body/main/div[1]/div[2]/div[3]/div/form/div/div/div[2]/div[2]/span/span[1]/span/ul/li/input")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='NanoHealth-HYD']")).click();
		Thread.sleep(1000);
		//selecting the event name 
		driver.findElement(By.xpath("//li[text()='ff']")).click();
		Thread.sleep(2000);
		//entering the sponsor name
		driver.findElement(By.id("sponsor_name")).sendKeys("demo sponsor1");
		Thread.sleep(1000);
		//entering the capacity
		driver.findElement(By.id("capacity")).sendKeys("12345");
		Thread.sleep(2000);
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_PAGE_DOWN);
		//selecting the time
		driver.findElement(By.id("screening_camp_master_start_time")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/div[88]/div/div[2]/div[1]/div[2]/div[7]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/div[88]/div/div[2]/div[1]/div[3]/div[7]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/div[88]/div/div[2]/div[2]/div/button[2]")).click();
		Thread.sleep(1000);
		//selecting the end time
		driver.findElement(By.id("screening_camp_master_end_time")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/div[89]/div/div[2]/div[1]/div[2]/div[8]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/div[89]/div/div[2]/div[1]/div[3]/div[7]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/div[89]/div/div[2]/div[2]/div/button[2]")).click();
		Thread.sleep(2000);
		//entering the age from months 
		driver.findElement(By.id("age_lwr_lmt")).sendKeys("216");
		Thread.sleep(1000);
		//entering the age to months
		driver.findElement(By.id("age_upr_lmt")).sendKeys("960");
		//clicking on the is public 
		//driver.findElement(By.xpath("//label[text()='Is Public']")).click();
		/*
		 * WebElement box = driver.findElement(By.xpath("//label[text()='Is Public']"));
		 * box.click();
		 */
		//clicking on the submit button
		//driver.findElement(By.xpath("/html/body/main/div[1]/div[2]/div[3]/div/form/div/div/div[5]/input[1]")).click();
		Thread.sleep(2000);
		driver.close();

}
}