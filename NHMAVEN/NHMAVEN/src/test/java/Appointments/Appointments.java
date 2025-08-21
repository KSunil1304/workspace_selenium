package Appointments;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Appointments {
	WebDriver driver;

	@Test(priority = 0)
	public void Doctor() throws Exception {
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.cssSelector("a#admin-apmnts"))).build().perform();
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.cssSelector("a#admin-doc-consultations"))).click().build().perform();
		Thread.sleep(3000);
		// clicking on the confirmed status
		driver.findElement(By.cssSelector("a#status_link_Confirmed")).click();
		Thread.sleep(2000);
		// clicking on the apt id
		driver.findElement(By.xpath("(//tr[@class='consultRow odd'])[1]/td[2]/a")).click();
		Thread.sleep(8000);
		Robot robot = new Robot();
		for (int i = 0; i <= 3; i++) {
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_SUBTRACT);
			Thread.sleep(1000);
			robot.keyRelease(KeyEvent.VK_SUBTRACT);
			robot.keyRelease(KeyEvent.VK_CONTROL);

		}
		// printing invoice
		driver.findElement(By.xpath("(//div[@class='price-block'])[1]/div[1]/div[2]/a[2]/img")).click();
		Thread.sleep(2000);
		// clicking on the view
		driver.findElement(By.xpath("(//div[@class='blue_patch'])[3]/a[2]")).click();
		Thread.sleep(2000);
		// print without header and footer
		driver.findElement(By.xpath("(//a[@data-tooltip='Print Without Header & Footer'])[1]/img")).click();
		Thread.sleep(3000);
		// print with header and footer
		// with header & footer
		String parentwind1 = driver.getWindowHandle();
		driver.findElement(By.xpath("(//a[@data-tooltip='Print With Header & Footer'])[1]/img")).click();
		Thread.sleep(2000);
		Set<String> childwind1 = driver.getWindowHandles();
		for (String handle : childwind1) {
			if (!childwind1.equals(parentwind1)) {
				Thread.sleep(2000);
				driver.switchTo().window(parentwind1);
			}
		}
		Thread.sleep(3000);
		Robot robot2 = new Robot();
		for (int i = 0; i <= 3; i++) {
			robot2.keyPress(KeyEvent.VK_CONTROL);
			robot2.keyPress(KeyEvent.VK_ADD);
			Thread.sleep(1000);
			robot.keyRelease(KeyEvent.VK_ADD);
			robot.keyRelease(KeyEvent.VK_CONTROL);

		}
		Thread.sleep(2000);
		// cancel
		driver.findElement(By.xpath("(//div[@class='center-block'])[1]/a[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//input[@id='comments'])[1]")).sendKeys("test comments");
		Thread.sleep(2000);
		// refund
		driver.findElement(By.xpath("(//a[text()='Refund'])[1]")).click();
		Thread.sleep(2000);
		Robot robot1 = new Robot();
		robot1.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(1000);
		// cash
		WebElement cash = driver.findElement(By.xpath("(//label[text()='Cash'])[1]"));
		cash.click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#advance_field")).sendKeys("250");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// paymentcomment
		driver.findElement(By.cssSelector("i#paymentComment")).click();
		Thread.sleep(1000);
		// comment
		driver.findElement(By.cssSelector("textarea#payment_cmnt")).sendKeys("test cmnt");
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("a.modal-close.btn.green.right.payCmntOk")).click();
		Thread.sleep(1000);
		// refund reason
		driver.findElement(By.cssSelector("textarea#refund_rsn")).sendKeys("test refund reason");
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("a.modal-close.btn.green.right.refundOk")).click();
		Thread.sleep(1000);
		// submit
		driver.findElement(By.cssSelector("button#bookNowBtn")).click();
		Thread.sleep(3000);
		driver.findElement(By.cssSelector("a.tooltipped.service_wise_pdf>img")).click();
		Thread.sleep(2000);
	}

	@Test(priority = 1)
	public void Dietician() throws Exception {
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.cssSelector("a#admin-apmnts"))).build().perform();
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.cssSelector("a#admin-dietn-consultations"))).click().build()
				.perform();
		Thread.sleep(3000);
		// clicking on the confirmed status
		driver.findElement(By.cssSelector("a#status_link_Confirmed")).click();
		Thread.sleep(2000);
		// clicking on the apt id
		driver.findElement(By.xpath("(//tr[@class='consultRow odd'])[1]/td[2]/a")).click();
		Thread.sleep(3000);
		Robot robot = new Robot();
		for (int i = 0; i <= 3; i++) {
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_SUBTRACT);
			Thread.sleep(1000);
			robot.keyRelease(KeyEvent.VK_SUBTRACT);
			robot.keyRelease(KeyEvent.VK_CONTROL);

		}
		// printing invoice
		driver.findElement(By.xpath("(//div[@class='price-block'])[1]/div[1]/div[2]/a[2]/img")).click();
		Thread.sleep(2000);
		// clicking on the view
		driver.findElement(By.xpath("(//div[@class='blue_patch'])[3]/a[2]")).click();
		Thread.sleep(2000);
		// reschedule
		driver.findElement(By.xpath("(//a[text()='Reschedule'])[1]")).click();
		Thread.sleep(2000);
		// clicking on the appointment date
		driver.findElement(By.xpath("(//input[@id='slot-date'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='30'])[1]")).click();
		Thread.sleep(1000);
		// reschedule reason
		driver.findElement(By.xpath("(//input[@id='comments'])[1]")).sendKeys("test reschedule reason");
		Thread.sleep(1000);
		if (driver.findElement(By.xpath("(//div[@class='slots'])[2]/div[1]/span")).isDisplayed()) {
			// afternnon slot
			driver.findElement(By.xpath("(//div[@class='slots'])[2]/div[1]/span")).click();
			Thread.sleep(2000);

		} else if (driver.findElement(By.xpath("(//div[@class='slots'])[1]/div[1]/span")).isDisplayed()) {
			// morning slot
			driver.findElement(By.xpath("(//div[@class='slots'])[1]/div[1]/span")).click();
			Thread.sleep(1000);

		} else {
			// evening slot
			driver.findElement(By.xpath("(//div[@class='slots'])[3]/div[1]/span")).click();
			Thread.sleep(1000);
		}
		Thread.sleep(1000);
		// slot time
		driver.findElement(By.xpath("(//input[@id='slot_time'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//div[@class='confirmation-btns'])[5]/button[2]")).click();
		Thread.sleep(1000);
		// clicking on the reschedule
		driver.findElement(By.xpath("(//input[@id='rescheduleButton'])[1]")).click();
		Thread.sleep(10000);
//		Robot robot2 = new Robot();
//		for (int i = 0; i <= 3; i++) {
//			robot2.keyPress(KeyEvent.VK_CONTROL);
//			robot2.keyPress(KeyEvent.VK_ADD);
//			Thread.sleep(1000);
//		}
	}

	@Test(priority = 2)
	public void Diagnostic() throws Exception {
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.cssSelector("a#admin-apmnts"))).build().perform();
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.cssSelector("a#admin-diagnostics"))).click().build().perform();
		Thread.sleep(3000);
		// clicking on the confirmed status
		driver.findElement(By.xpath("(//ul[@class='tabs card'])[1]/li[2]/a")).click();
		Thread.sleep(2000);
		// clicking on the apt id
		driver.findElement(By.xpath("(//a[@class='btn-loader show_apmnts show-highlight'])[1]")).click();
		Thread.sleep(3000);
//		Robot robot = new Robot();
//		for (int i = 0; i <= 3; i++) {
//			robot.keyPress(KeyEvent.VK_CONTROL);
//			robot.keyPress(KeyEvent.VK_SUBTRACT);
//			Thread.sleep(1000);
//			robot.keyRelease(KeyEvent.VK_SUBTRACT);
//			robot.keyRelease(KeyEvent.VK_CONTROL);
//
//		}
		// copying address
		driver.findElement(By.xpath("(//img[@data-tooltip='Copy Address'])[1]")).click();
		Thread.sleep(2000);
		// printing invoice
		driver.findElement(By.xpath("(//div[@class='price-block'])[1]/div[1]/div[2]/a[2]/img")).click();
		Thread.sleep(2000);
		// clicking on the view
		driver.findElement(By.xpath("(//div[@class='blue_patch'])[3]/a[2]")).click();
		Thread.sleep(2000);
		// edit
		driver.findElement(By.xpath("(//a[text()='Edit'])[1]")).click();
		Thread.sleep(2000);
		driver.navigate().back();
		Thread.sleep(2000);
		driver.navigate().refresh();
		Thread.sleep(2000);
		// clicking on the confirmed status
		driver.findElement(By.xpath("(//ul[@class='tabs card'])[1]/li[2]/a")).click();
		Thread.sleep(2000);
		// clicking on the apt id
		driver.findElement(By.xpath("(//a[@class='btn-loader show_apmnts show-highlight'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the cancel
		driver.findElement(By.xpath("(//div[@class='center-block'])[1]/a[1]")).click();
		Thread.sleep(2000);
		// cancel reason
		driver.findElement(By.xpath("(//input[@id='comments'])[1]")).sendKeys("test cancel");
		Thread.sleep(1000);
		// clicking on the yes button
		driver.findElement(By.xpath("(//input[@value='Yes'])[1]")).click();
		Thread.sleep(2000);
		Robot robot1 = new Robot();
		for (int i = 0; i <= 3; i++) {
			robot1.keyPress(KeyEvent.VK_CONTROL);
			robot1.keyPress(KeyEvent.VK_ADD);
			Thread.sleep(1000);
			robot1.keyRelease(KeyEvent.VK_ADD);
			robot1.keyRelease(KeyEvent.VK_CONTROL);

		}
	}

	@Test(priority = 3)
	public void IPProcedures() throws Exception {
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.cssSelector("a#admin-apmnts"))).build().perform();
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.cssSelector("a#admin-surgeries"))).click().build().perform();
		Thread.sleep(3000);
		// clicking on the confirmed status
		driver.findElement(By.xpath("(//ul[@class='tabs card'])[1]/li[2]/a")).click();
		Thread.sleep(2000);
		// clicking on the apt id
		driver.findElement(By.xpath("(//tr[@class='consultRow odd'])[1]/td[2]/a")).click();
		Thread.sleep(3000);
		Robot robot = new Robot();
		for (int i = 0; i <= 4; i++) {
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_SUBTRACT);
			Thread.sleep(1000);
			robot.keyRelease(KeyEvent.VK_SUBTRACT);
			robot.keyRelease(KeyEvent.VK_CONTROL);
		}
		Thread.sleep(2000);
		// printing invoice
		driver.findElement(By.xpath("(//div[@class='price-block'])[1]/div[1]/div[2]/a[2]/img")).click();
		Thread.sleep(2000);
		// clicking on the view
		driver.findElement(By.xpath("(//div[@class='blue_patch'])[3]/a[2]")).click();
		Thread.sleep(2000);
		// closing the alert
		driver.findElement(By.cssSelector("div#modalApmntShow:nth-of-type(2)>div>div>span>i")).click();
		Thread.sleep(5000);
		Robot robot1 = new Robot();
		for (int i = 0; i <= 4; i++) {
			robot1.keyPress(KeyEvent.VK_CONTROL);
			robot1.keyPress(KeyEvent.VK_ADD);
			Thread.sleep(1000);
			robot1.keyRelease(KeyEvent.VK_ADD);
			robot1.keyRelease(KeyEvent.VK_CONTROL);

		}
		Thread.sleep(3000);
	}

	@Test(priority = 4)
	public void OPProcedures() throws Exception {
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.cssSelector("a#admin-apmnts"))).build().perform();
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.cssSelector("a#admin-opsurgeries"))).click().build().perform();
		Thread.sleep(3000);
		// clicking on the confirmed status
		driver.findElement(By.xpath("(//ul[@class='tabs card'])[1]/li[2]/a")).click();
		Thread.sleep(2000);
		// clicking on the apt id
		driver.findElement(By.xpath("(//tr[@class='consultRow odd'])[1]/td[2]/a")).click();
		Thread.sleep(3000);
		Robot robot = new Robot();
		for (int i = 0; i <= 3; i++) {
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_SUBTRACT);
			Thread.sleep(1000);
			robot.keyRelease(KeyEvent.VK_SUBTRACT);
			robot.keyRelease(KeyEvent.VK_CONTROL);
		}
		Thread.sleep(2000);
		// printing invoice
		driver.findElement(By.xpath("(//div[@class='price-block'])[1]/div[1]/div[2]/a[2]/img")).click();
		Thread.sleep(2000);
		// clicking on the view
		driver.findElement(By.xpath("(//div[@class='blue_patch'])[3]/a[2]")).click();
		Thread.sleep(2000);
		// clicking on the complete button
		driver.findElement(By.xpath("(//div[@class='center-block'])[1]/a[2]")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//a[text()='Yes'])[1]")).click();
		Thread.sleep(5000);
		Robot robot1 = new Robot();
		for (int i = 0; i <= 3; i++) {
			robot1.keyPress(KeyEvent.VK_CONTROL);
			robot1.keyPress(KeyEvent.VK_ADD);
			Thread.sleep(1000);
			robot1.keyRelease(KeyEvent.VK_ADD);
			robot1.keyRelease(KeyEvent.VK_CONTROL);
		}
	}

	@Test(priority = 5)
	public void Homecareservices() throws Exception {
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.cssSelector("a#admin-apmnts"))).build().perform();
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.cssSelector("a#admin-opsurgeries"))).click().build().perform();
		Thread.sleep(3000);
		// clicking on the confirmed status
		driver.findElement(By.xpath("(//ul[@class='tabs card'])[1]/li[2]/a")).click();
		Thread.sleep(2000);
		// clicking on the apt id
		driver.findElement(By.xpath("(//tr[@class='consultRow odd'])[1]/td[2]/a")).click();
		Thread.sleep(3000);
		Robot robot = new Robot();
		for (int i = 0; i <= 3; i++) {
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_SUBTRACT);
			Thread.sleep(1000);
			robot.keyRelease(KeyEvent.VK_SUBTRACT);
			robot.keyRelease(KeyEvent.VK_CONTROL);
		}
		Thread.sleep(2000);
		// printing invoice
		driver.findElement(By.xpath("(//div[@class='price-block'])[1]/div[1]/div[2]/a[2]/img")).click();
		Thread.sleep(2000);
		// clicking on the view
		driver.findElement(By.xpath("(//div[@class='blue_patch'])[3]/a[2]")).click();
		Thread.sleep(2000);
		// clicking on the complete button
		driver.findElement(By.xpath("(//div[@class='center-block'])[1]/a[2]")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//a[text()='Yes'])[1]")).click();
		Thread.sleep(5000);
		Robot robot1 = new Robot();
		for (int i = 0; i <= 3; i++) {
			robot1.keyPress(KeyEvent.VK_CONTROL);
			robot1.keyPress(KeyEvent.VK_ADD);
			Thread.sleep(1000);
			robot1.keyRelease(KeyEvent.VK_ADD);
			robot1.keyRelease(KeyEvent.VK_CONTROL);
		}
	}

	@Test(priority = 6)
	public void Ambulance() throws Exception {
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.cssSelector("a#admin-apmnts"))).build().perform();
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.cssSelector("a#admin-ambulance"))).click().build().perform();
		Thread.sleep(3000);
		// clicking on the confirmed status
		driver.findElement(By.xpath("(//ul[@class='tabs card'])[1]/li[2]/a")).click();
		Thread.sleep(2000);
		// clicking on the apt id
		driver.findElement(By.xpath("(//tr[@class='consultRow odd'])[1]/td[2]/a")).click();
		Thread.sleep(3000);
		Robot robot = new Robot();
		for (int i = 0; i <= 3; i++) {
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_SUBTRACT);
			Thread.sleep(1000);
			robot.keyRelease(KeyEvent.VK_SUBTRACT);
			robot.keyRelease(KeyEvent.VK_CONTROL);
		}
		Thread.sleep(2000);
		// printing invoice
		driver.findElement(By.xpath("(//div[@class='price-block'])[1]/div[1]/div[2]/a[2]/img")).click();
		Thread.sleep(2000);
		// clicking on the view
		driver.findElement(By.xpath("(//div[@class='blue_patch'])[3]/a[2]")).click();
		Thread.sleep(2000);
		// clicking on the complete button
		driver.findElement(By.xpath("(//div[@class='center-block'])[1]/a[2]")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//a[text()='Yes'])[1]")).click();
		Thread.sleep(5000);
		Robot robot1 = new Robot();
		for (int i = 0; i <= 3; i++) {
			robot1.keyPress(KeyEvent.VK_CONTROL);
			robot1.keyPress(KeyEvent.VK_ADD);
			Thread.sleep(1000);
			robot1.keyRelease(KeyEvent.VK_ADD);
			robot1.keyRelease(KeyEvent.VK_CONTROL);
		}
	}

	@Test(enabled = false)
	public void Vaccines() throws Exception {
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.cssSelector("a#admin-apmnts"))).build().perform();
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.cssSelector("a#admin-vaccines"))).click().build().perform();
		Thread.sleep(3000);
		// clicking on the confirmed status
		driver.findElement(By.xpath("(//ul[@class='tabs card'])[1]/li[2]/a")).click();
		Thread.sleep(2000);
		// clicking on the apt id
		driver.findElement(By.xpath("(//tr[@class='consultRow odd'])[1]/td[2]/a")).click();
		Thread.sleep(3000);
		Robot robot = new Robot();
		for (int i = 0; i <= 3; i++) {
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_SUBTRACT);
			Thread.sleep(1000);
			robot.keyRelease(KeyEvent.VK_SUBTRACT);
			robot.keyRelease(KeyEvent.VK_CONTROL);
		}
		Thread.sleep(2000);
		// printing invoice
		driver.findElement(By.xpath("(//div[@class='price-block'])[1]/div[1]/div[2]/a[2]/img")).click();
		Thread.sleep(2000);
		// clicking on the view
		driver.findElement(By.xpath("(//div[@class='blue_patch'])[3]/a[2]")).click();
		Thread.sleep(2000);
		// clicking on the complete button
		driver.findElement(By.xpath("(//div[@class='center-block'])[1]/a[2]")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//a[text()='Yes'])[1]")).click();
		Thread.sleep(5000);
		Robot robot1 = new Robot();
		for (int i = 0; i <= 3; i++) {
			robot1.keyPress(KeyEvent.VK_CONTROL);
			robot1.keyPress(KeyEvent.VK_ADD);
			Thread.sleep(1000);
			robot1.keyRelease(KeyEvent.VK_ADD);
			robot1.keyRelease(KeyEvent.VK_CONTROL);
		}
	}

	@Test(priority = 7)
	public void Hospitalbeds() throws Exception {
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.cssSelector("a#admin-apmnts"))).build().perform();
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.xpath("(//a[@id='admin-rooms'])[1]"))).click().build().perform();
		Thread.sleep(3000);
		// selecting the room type
		driver.findElement(By.xpath("(//span[@class='selection'])[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='Single Room'])[1]")).click();
		Thread.sleep(1000);
		// selecting the room
		driver.findElement(By.xpath("(//span[@class='selection'])[3]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='108'])[1]")).click();
		Thread.sleep(1000);
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// bedview
		driver.findElement(By.xpath("(//a[text()='Bed View'])[1]")).click();
		Thread.sleep(3000);
		// reset
		driver.findElement(By.xpath("(//a[text()='Reset'])[1]")).click();
		Thread.sleep(3000);

	}

	@Test(priority = 8)
	public void Pharmacy() throws Exception {
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.cssSelector("a#admin-apmnts"))).build().perform();
		Thread.sleep(1000);
		for (int i = 0; i <= 5; i++) {
			driver.findElement(By.xpath("(//a[@id='admin-rooms'])[1]")).sendKeys(Keys.DOWN);
			Thread.sleep(1000);
		}
		driver.findElement(By.cssSelector("a#admin-medicine-orders")).click();
		Thread.sleep(3000);
		// clicking on the apt id
		driver.findElement(By.xpath("(//tbody[@class='pharma_row'])[1]/tr[1]/td[2]/a")).click();
		Thread.sleep(3000);
		// with header and footer
		String parentwind = driver.getWindowHandle();
		driver.findElement(By.xpath("(//a[@data-tooltip='Print'])[1]/img")).click();
		Thread.sleep(1000);
		Set<String> childwindow = driver.getWindowHandles();
		for (String handle : childwindow) {
			if (!handle.equals(parentwind)) {
				Thread.sleep(2000);
				driver.switchTo().window(parentwind);
			}
		}
		Thread.sleep(3000);
		// clicking on the prescription
		driver.findElement(By.xpath("(//a[text()='Prescription'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the download pdf
		driver.findElement(By.xpath("(//img[@data-tooltip='Download'])[1]")).click();
		Thread.sleep(3000);
		driver.navigate().back();
		Thread.sleep(2000);
		driver.navigate().refresh();
		Thread.sleep(2000);
		// clicking on the delivered status
		driver.findElement(By.xpath("(//ul[@class='tabs card'])[1]/li[4]/a")).click();
		Thread.sleep(3000);
		// clicking on the apt id
		driver.findElement(By.xpath("(//tbody[@class='pharma_row'])[1]/tr[1]/td[2]/a")).click();
		Thread.sleep(3000);
		// clicking on the complete
		driver.findElement(By.xpath("(//div[@class='nested-fields'])[1]/div[3]/div[1]/a[2]")).click();
		Thread.sleep(3000);

	}

	@Test(priority = 9)
	public void Screeningcamps() throws Exception {
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.cssSelector("a#admin-apmnts"))).build().perform();
		Thread.sleep(1000);
		for (int i = 0; i <= 5; i++) {
			driver.findElement(By.xpath("(//a[@id='admin-rooms'])[1]")).sendKeys(Keys.DOWN);
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		}
		driver.findElement(By.cssSelector("a#admin-settings")).click();
		Thread.sleep(3000);
	}

	@Test(priority = 10)
	public void Assignedprogram() throws Exception {
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.cssSelector("a#admin-apmnts"))).build().perform();
		Thread.sleep(1000);
		Thread.sleep(1000);
		for (int i = 0; i <= 5; i++) {
			driver.findElement(By.xpath("(//a[@id='admin-rooms'])[1]")).sendKeys(Keys.DOWN);
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		}
		driver.findElement(By.cssSelector("a#admin-packages")).click();
		Thread.sleep(3000);
		// clicking on the appointment id
		driver.findElement(By.xpath("(//tbody[@class='programs_row'])[1]/tr[1]/td[3]/a")).click();
		Thread.sleep(3000);
		Thread.sleep(3000);
		Robot robot = new Robot();
		for (int i = 0; i <= 3; i++) {
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_SUBTRACT);
			Thread.sleep(1000);
			robot.keyRelease(KeyEvent.VK_SUBTRACT);
			robot.keyRelease(KeyEvent.VK_CONTROL);
		}
		Thread.sleep(2000);
		// printing invoice
		driver.findElement(By.xpath("(//div[@class='price-block'])[1]/div[1]/div[2]/a[2]/img")).click();
		Thread.sleep(2000);
		// clicking on the view
		driver.findElement(By.xpath("(//div[@class='blue_patch'])[3]/a[2]")).click();
		Thread.sleep(2000);
		// cancel
		driver.findElement(By.xpath("(//a[text()='Cancel'])[1]")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//span[text()='Close'])[1]")).click();
		Thread.sleep(2000);
		// closing the alert
		driver.findElement(By.xpath("(//div[@id='modalApmntShow'])[1]/div/div/span/i")).click();
		Thread.sleep(5000);

	}

	@Test(priority = 11)
	public void Devices() throws Exception {
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.cssSelector("a#admin-apmnts"))).build().perform();
		Thread.sleep(1000);
		Thread.sleep(1000);
		for (int i = 0; i <= 5; i++) {
			driver.findElement(By.xpath("(//a[@id='admin-rooms'])[1]")).sendKeys(Keys.DOWN);
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		}
		driver.findElement(By.cssSelector("a#admin-device")).click();
		Thread.sleep(3000);
		// clicking on the appointment id
		driver.findElement(By.xpath("(//tr[@class='consultRow odd'])[1]/td[2]/a")).click();
		Thread.sleep(3000);
		Robot robot = new Robot();
		for (int i = 0; i <= 3; i++) {
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_SUBTRACT);
			Thread.sleep(1000);
			robot.keyRelease(KeyEvent.VK_SUBTRACT);
			robot.keyRelease(KeyEvent.VK_CONTROL);
		}
		Thread.sleep(2000);
		// printing invoice
		driver.findElement(By.xpath("(//div[@class='price-block'])[1]/div[1]/div[2]/a[2]/img")).click();
		Thread.sleep(2000);
		// clicking on the view
		driver.findElement(By.xpath("(//div[@class='blue_patch'])[3]/a[2]")).click();
		Thread.sleep(2000);
		// closing the alert
		driver.findElement(By.xpath("(//div[@id='modalApmntShow'])[1]/div/div/span/i")).click();
		Thread.sleep(5000);
	}

	@BeforeClass
	public void login() throws Exception {
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "\\driver\\chromedriver120.exe");
		ChromeOptions co = new ChromeOptions();
		co.addArguments("--remote-allow-origins=*");
		// WebDriver driver = new ChromeDriver(co);
		driver = new ChromeDriver(co);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://customer.nanohealthplan.com/users/sign_in");
		driver.manage().window().maximize();
		driver.findElement(By.id("user_login")).sendKeys("sunilcm@gmail.com");
		driver.findElement(By.id("user_password")).sendKeys("Demo@1234");
		Thread.sleep(2000);
		driver.findElement(By.name("commit")).click();
		// selecting Role clicking on Clinic manager Role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[9]/div/div/div/div[2]")).click();
		Thread.sleep(3000);
	}

	@AfterClass
	public void close() {
	}

}
