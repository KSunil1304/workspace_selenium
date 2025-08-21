package ReadyKare;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class AM_Devices {
	WebDriver driver = null;

	@Test(priority = 0)
	public void Devicetypeanddevicedeletion() throws Exception {
		driver.findElement(By.xpath("(//a[@id='manage_device'])[2]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//a[text()='Device Details'])[1]")).click();
		Thread.sleep(2000);
		// device id search
		// filter
		driver.findElement(By.xpath("(//span[@class='selection'])[2]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// clicking on the id
		driver.findElement(By.xpath("(//li[text()='87900'])[1]")).click();
		Thread.sleep(2000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the user icon
		driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div/div[1]/div/div/table/tbody/tr/td[7]/a[2]/img"))
				.click();
		Thread.sleep(2000);
		// delinking the user with the device
		WebElement delink1 = driver.findElement(By.xpath("(//a[@class='unlink_btn btn-loader'])[1]/img[1]"));
		// delink1.click();
		WebElement delink2 = driver.findElement(By.xpath("(//a[@class='unlink_btn btn-loader'])[1]/img[1]"));
		if (delink1.isDisplayed()) {
			delink1.click();
			System.out.println("button is clicked");
		} else {
			delink2.click();
			// System.out.println("second one is clicked");
		}
//		driver.findElement(By.xpath("(//a[@class='unlink_btn btn-loader'])[1]/img[1]")).click();
//		Thread.sleep(2000);
		driver.navigate().refresh();
		Thread.sleep(2000);
		// delete
		driver.findElement(By.xpath("(//i[@class='fa fa-trash-o'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the confirm button
		driver.findElement(By.xpath("(//button[text()='Confirm!'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the device type details
		driver.findElement(By.xpath("(//a[text()='Device Type Details'])[1]")).click();
		Thread.sleep(2000);
		// filter search
		driver.findElement(By.xpath("(//input[@class='select2-search__field'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//li[text()='Cucumcamp device'])[1]")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// delete
		driver.findElement(By.xpath("(//i[@class='fa fa-trash-o'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the confirm button
		driver.findElement(By.xpath("(//button[text()='Confirm!'])[1]")).click();
		Thread.sleep(3000);
	}

	@Test(priority = 1)
	public void DevicesType() throws Exception {
		driver.findElement(By.xpath("(//a[@id='manage_device'])[2]")).click();
		Thread.sleep(2000);
		// clicking on the device type details
		driver.findElement(By.xpath("(//a[text()='Device Type Details'])[1]")).click();
		Thread.sleep(2000);
		// click on the plus to add
		driver.findElement(By.xpath("(//a[@data-tooltip='Add new device'])[1]/i")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input#device_type_master_device_type")).sendKeys("Cucumcamp device");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#device_type_master_desc")).sendKeys("Cucumcamp device description");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		for (int i = 0; i <= 1; i++) {
			WebElement ac = driver.findElement(By.xpath("(//label[text()='Active'])[1]"));
			ac.click();
		}
		Thread.sleep(1000);
		// save
		driver.findElement(By.xpath("(//input[@value='Save'])[1]")).click();
		Thread.sleep(3000);
		// edit
		driver.findElement(By.cssSelector("i.fa.fa-pencil:nth-of-type(1)")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#device_type_master_desc")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#device_type_master_desc")).sendKeys("Cucumcamp description");
		Thread.sleep(1000);
		// save
		driver.findElement(By.xpath("(//input[@value='Save'])[1]")).click();
		Thread.sleep(3000);

		// filter search
		driver.findElement(By.xpath("(//input[@class='select2-search__field'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//li[text()='Cucumcamp device'])[1]")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the device name
		driver.findElement(By.xpath("(//a[text()='Cucumcamp device'])[1]")).click();
		Thread.sleep(2000);
		// closing
		driver.findElement(By.cssSelector("span.btn-close.nh_close.btn-floating>i")).click();
		Thread.sleep(2000);
		// reset
		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
		Thread.sleep(3000);
	}

	@Test(priority = 2)
	public void Devices() throws Exception {
		driver.findElement(By.xpath("(//a[text()='Device Details'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//a[@data-tooltip='Add new device'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//span[@class='selection'])[4]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//li[text()='Cucumcamp device'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#device_master_device_id")).sendKeys("87900");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#device_master_device_name")).sendKeys("Campdevice");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#device_master_uuid")).sendKeys("12345");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#device_master_rent_per_day")).sendKeys("1000");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#device_master_sale_price")).sendKeys("30000");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		for (int i = 0; i <= 1; i++) {
			WebElement ava = driver.findElement(By.xpath("(//label[text()='Available'])[2]"));
			ava.click();
		}
		Thread.sleep(1000);
		// save
		driver.findElement(By.xpath("(//input[@value='Save'])[1]")).click();
		Thread.sleep(3000);

		// edit
		driver.findElement(By.cssSelector("i.fa.fa-pencil:nth-of-type(1)")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#device_master_uuid")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.cssSelector("input#device_master_uuid")).sendKeys("12345");
		Thread.sleep(1000);
		// save
		driver.findElement(By.xpath("(//input[@value='Save'])[1]")).click();
		Thread.sleep(3000);

		// filter
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// clicking on the device name
		driver.findElement(By.xpath("(//li[text()='Cucumcamp device'])[1]")).click();
		Thread.sleep(2000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
		Thread.sleep(3000);

		// device id search
		// filter
		driver.findElement(By.xpath("(//span[@class='selection'])[2]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// clicking on the id
		driver.findElement(By.xpath("(//li[text()='87900'])[1]")).click();
		Thread.sleep(2000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
		Thread.sleep(3000);

//		// avaibility
//		// search
//		driver.findElement(By.xpath("(//span[@class='selection'])[3]")).click();
//		Thread.sleep(1000);
//		//
//		driver.findElement(By.xpath("(//li[text()='Available Only'])[1]")).click();
//		Thread.sleep(1000);
//		// search
//		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
//		Thread.sleep(2000);
//		// reset
//		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
//		Thread.sleep(3000);
		// download devices
		Actions down = new Actions(driver);
		down.moveToElement(driver.findElement(By.xpath("(//a[@data-tooltip='Download Reports'])[1]/i[1]"))).build()
				.perform();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//a[@data-tooltip='Download Reports'])[1]/i[1]")).click();
		Thread.sleep(3000);
		driver.findElement(
				By.xpath("/html/body/main/div/div[3]/div/div/div[1]/div/div/table/tbody/tr[1]/td[7]/a[2]/img")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//span[@class='selection'])[7]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='Sunil K'])[1]")).click();
		Thread.sleep(1000);
//		Robot robot = new Robot();
//		robot.keyPress(KeyEvent.VK_DOWN);
//		Thread.sleep(1000);
//		robot.keyPress(KeyEvent.VK_ENTER);
//		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@value='Submit'])[1]")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//a[@class='device_name'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(
				By.xpath("(//a[@class='btn-floating btn-large waves-effect waves-light red divc_card_rmv'])[1]"))
				.click();
		Thread.sleep(3000);
	}

	@BeforeClass
	public void Login() throws Exception {
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "\\driver\\chromedriver133.exe");
		ChromeOptions co = new ChromeOptions();
		co.addArguments("--remote-allow-origins=*");
		driver = new ChromeDriver(co);
		co.setPageLoadStrategy(PageLoadStrategy.NONE);
		driver.get("https://customer.nanohealthplan.com/users/sign_in");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		driver.findElement(By.id("user_login")).sendKeys("Sunilk@nh.com");
		Thread.sleep(1000);
		driver.findElement(By.id("user_password")).sendKeys("Chakra@1");
		Thread.sleep(2000);
		driver.findElement(By.name("commit")).click();
		Thread.sleep(3000);
		// selecting the NanoHealth CDP
		driver.findElement(By.xpath("(//a[text()='ReadyKare'])[1]")).click();
		Thread.sleep(3000);
		// selecting Role clicking on AM Role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[1]/div/div/div/div[2]")).click();
		Thread.sleep(3000);
	}

	@AfterClass
	public void Close() {
	}

}
