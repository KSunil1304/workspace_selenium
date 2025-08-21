package ReadyKare;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Checkin_Checkout_Case1 {
	WebDriver driver = null;

	@Test(priority = 0)
	public void Campcreate() throws Exception {

		// selecting the cluster
		driver.findElement(By.xpath("(//label[text()='Cluster'])[1]/following-sibling::span[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='ReadykareTest_area'])[1]")).click();
		Thread.sleep(1000);
		try {
			driver.findElement(By.cssSelector("input#q_screening_start_date_gteq")).click();
			Thread.sleep(2000);
			LocalDate today = LocalDate.now(); // Get today's date
			String todayDate = String.valueOf(today.getDayOfMonth()); // Extract today's day as string
			boolean dateFound = false;

			// Locate all date elements in the current month
			List<WebElement> dateElements = driver.findElements(By.xpath("(//button[@class='datepicker-day-button'])")); // Replace
																															// with
			// correct
			// selector

			for (WebElement dateElement : dateElements) {
				if (dateElement.getText().trim().equals(todayDate)) { // Check if the date matches today
					System.out.println("Selecting today's date: " + todayDate);
					dateElement.click();
					dateFound = true;
					break;
				}
			}
			// If today's date is not found, navigate to next month and select
			if (!dateFound) {
				System.out.println("Today's date not available in the current month. Moving to next month...");
				WebElement nextMonthButton = driver.findElement(By.xpath("(//button[@class='month-next'])")); // Replace
				// with
				// actual
				// next-month
				// button
				// selector
				nextMonthButton.click();
				// Wait and fetch next month's dates
				Thread.sleep(2000); // Adjust wait time as needed
				List<WebElement> nextMonthDates = driver
						.findElements(By.xpath("(//button[@class='datepicker-day-button'])"));

				for (WebElement dateElement : nextMonthDates) {
					if (dateElement.getText().trim().equals(todayDate)) { // Check for today's date in next month
						System.out.println("Selecting today's date in next month: " + todayDate);
						dateElement.click();
						break;
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		// search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(2000);
		Actions camp = new Actions(driver);
		camp.moveToElement(driver.findElement(By.xpath("(//a[@data-tooltip='Add New Camp'])[1]/i[1]"))).build()
				.perform();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//a[@data-tooltip='Add New Camp'])[1]/i[1]")).click();
		Thread.sleep(5000);
		// selecting camp type - case1
		driver.findElement(By.xpath("(//label[text()='Camp Type'])[1]/following-sibling::span[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='ReadyKare'])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='Dr. Cucum Doctorone'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//li[text()='Sunil K'])[1]")).click();
		Thread.sleep(1000);
		// driver.findElement(By.xpath("(//input[@id='slot_time2'])[1]")).click();
		// Thread.sleep(2000);

		try {
			// driver.get("YOUR_TIME_PICKER_URL"); // Replace with actual URL of your time
			// picker

			// Open the time picker by clicking the input field
			WebElement timeInput = driver.findElement(By.xpath("(//input[@id='slot_time2'])[1]")); // Update with
																									// correct
																									// selector
			timeInput.click();
			Thread.sleep(2000); // Wait for time picker to appear

			// Get current system time
			LocalTime now = LocalTime.now();
			int currentHour = now.getHour(); // Get the hour (24-hour format)
			int currentMinute = now.getMinute(); // Get the minute

			// Convert 24-hour format to 12-hour format (if needed)
			boolean isPM = currentHour >= 12;
			int hourToSelect = (currentHour > 12) ? currentHour - 12 : (currentHour == 0 ? 12 : currentHour);

			// Select the hour
			List<WebElement> hourElements = driver
					.findElements(By.xpath("(//div[@class='timepicker-dial timepicker-hours'])[1]")); // Update
			// with
			// correct
			// selector
			for (WebElement hourElement : hourElements) {
				if (hourElement.getText().equals(String.valueOf(hourToSelect))) {
					hourElement.click();
					break;
				}
			}

			Thread.sleep(1000); // Wait before selecting minutes

			// Select the minute (optional)
			List<WebElement> minuteElements = driver
					.findElements(By.xpath("(//div[@class='timepicker-dial timepicker-minutes'])[1]")); // Update
			// with
			// correct
			// selector
			for (WebElement minuteElement : minuteElements) {
				if (minuteElement.getText().equals("00")) { // Selecting 00 minutes as per the image
					minuteElement.click();
					break;
				}
			}

			// Click OK to confirm the selection
			WebElement okButton = driver.findElement(By.xpath("/html/body/div[65]/div/div[2]/div[2]/div/button[2]")); // Update
																														// with
																														// correct
																														// //
																														// selector
			okButton.click();

			System.out.println("Time selected: " + hourToSelect + ":00 " + (isPM ? "PM" : "AM"));

		} catch (Exception e) {
			e.printStackTrace();
		}

		// submit button
		driver.findElement(By.cssSelector("input#submit")).click();
		Thread.sleep(3000);

		// clicking on the camp
		driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])/div[1]")).click();
		Thread.sleep(2000);
		// mouse-hover on the assign technician
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("(//a[@data-tooltip='Assign Health Coach'])[1]/img"))).build()
				.perform();
		Thread.sleep(1000);

		// clicking on the assign healthcoach
		driver.findElement(By.xpath("(//a[@data-tooltip='Assign Health Coach'])[1]/img")).click();
		Thread.sleep(1000);
		// clicking on the dropdown and assigning healthcoach
		driver.findElement(By.xpath("(//span[@class='selection'])[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='Sunil K'])[1]")).click();
		Thread.sleep(1000);
		// clicking on the submit button
		driver.findElement(By.cssSelector("input#submit")).click();
		Thread.sleep(3000);
		// clicking on the camp
		driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])/div[1]")).click();
		Thread.sleep(2000);

		// clicking on the logo and selecting the Camp_technician
		// clicking on the brand logo
		driver.findElement(By.xpath("//a[@class='brand-logo']/img")).click();
		Thread.sleep(2000);
		// selecting the ReadyKare CDP
		driver.findElement(By.xpath("(//a[text()='ReadyKare'])[1]")).click();
		Thread.sleep(3000);
		// clickin on the Camp_technician role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[3]/div/div/div/div[2]")).click();
		Thread.sleep(2000);
		try {
			driver.findElement(By.cssSelector("input#q_screening_start_date_gteq")).click();
			Thread.sleep(2000);
			LocalDate today = LocalDate.now(); // Get today's date
			String todayDate = String.valueOf(today.getDayOfMonth()); // Extract today's day as string
			boolean dateFound = false;

			// Locate all date elements in the current month
			List<WebElement> dateElements = driver.findElements(By.xpath("(//button[@class='datepicker-day-button'])")); // Replace
																															// with
			// correct
			// selector

			for (WebElement dateElement : dateElements) {
				if (dateElement.getText().trim().equals(todayDate)) { // Check if the date matches today
					System.out.println("Selecting today's date: " + todayDate);
					dateElement.click();
					dateFound = true;
					break;
				}
			}
			// If today's date is not found, navigate to next month and select
			if (!dateFound) {
				System.out.println("Today's date not available in the current month. Moving to next month...");
				WebElement nextMonthButton = driver.findElement(By.xpath("(//button[@class='month-next'])")); // Replace
				// with
				// actual
				// next-month
				// button
				// selector
				nextMonthButton.click();
				// Wait and fetch next month's dates
				Thread.sleep(2000); // Adjust wait time as needed
				List<WebElement> nextMonthDates = driver
						.findElements(By.xpath("(//button[@class='datepicker-day-button'])"));

				for (WebElement dateElement : nextMonthDates) {
					if (dateElement.getText().trim().equals(todayDate)) { // Check for today's date in next month
						System.out.println("Selecting today's date in next month: " + todayDate);
						dateElement.click();
						break;
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		// clicking on the search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the camp
		driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])/div[1]")).click();
		Thread.sleep(2000);
		// clicking on the checkin button
		driver.findElement(By.xpath("(//a[text()='CheckIn'])[1]")).click();
		Thread.sleep(2000);
		// clicking on the yes button
		driver.findElement(By.xpath("(//input[@value='Yes'])[1]")).click();
		Thread.sleep(2000);

		// clicking on the add patient
		Actions pat = new Actions(driver);
		pat.moveToElement(driver.findElement(By.xpath("(//a[@data-tooltip='Add Patient'])[1]/img"))).build().perform();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//a[@data-tooltip='Add Patient'])[1]/img")).click();
		Thread.sleep(1000);
		// selecting the title
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		Thread.sleep(1000);
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_DOWN);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		Robot robot1 = new Robot();
		robot1.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(1000);
		// firstname
		driver.findElement(By.xpath("(//input[@id='first_name'])[1]")).sendKeys("Test");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// lastname
		driver.findElement(By.xpath("(//input[@id='lst_name'])[1]")).sendKeys("Camppatient");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// age
		driver.findElement(By.xpath("(//input[@id='age'])[1]")).sendKeys("45");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// phone
		driver.findElement(By.xpath("(//input[@id='nmbr'])[1]")).sendKeys("8790098500");
		Thread.sleep(2000);
		Robot tab = new Robot();
		tab.keyPress(KeyEvent.VK_TAB);
		Thread.sleep(1000);
		// submit
		driver.findElement(By.cssSelector("input#update_submit")).click();
		Thread.sleep(30000);
		// enter the otp and verify the patient
		driver.findElement(By.xpath("(//input[@value='Submit'])[2]")).click();
		Thread.sleep(5000);
		// edit the patient and change the number
		driver.findElement(By.xpath("(//a[@data-tooltip='Edit Profile'])/i[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//input[@id='nmbr'])[1]")).clear();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("(//input[@id='nmbr'])[1]")).sendKeys("8790098543");
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@id='nmbr'])[1]")).sendKeys(Keys.TAB);
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input#update_submit")).click();
		Thread.sleep(1000);
//		// adding mail
//		driver.findElement(By.xpath("(//input[@id='email'])[1]")).sendKeys("camppat543@gmail.com");
//		Thread.sleep(2000);
//		driver.findElement(By.cssSelector("input#update_submit")).click();
//		Thread.sleep(5000);

		Actions form = new Actions(driver);
		form.moveToElement(driver.findElement(By.xpath("(//a[@data-tooltip='Kare Questionnaire'])[1]"))).build()
				.perform();
		Thread.sleep(2000);
		form.moveToElement(driver.findElement(By.xpath("(//a[@data-tooltip='Kare Questionnaire'])[1]"))).click().build()
				.perform();
		Thread.sleep(2000);
		// driver.findElement(By.xpath("")).click();
		// Thread.sleep(2000);
		WebElement neuropathy = driver.findElement(By.xpath("(//label[text()='Neuropathy'])[1]"));
		neuropathy.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		WebElement no1 = driver.findElement(By.xpath("(//label[text()='No'])[1]"));
		no1.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		WebElement yes1 = driver.findElement(By.xpath("(//label[text()='Yes'])[2]"));
		yes1.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		WebElement yes2 = driver.findElement(By.xpath("(//label[text()='Yes'])[3]"));
		yes2.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		Robot submit = new Robot();
		submit.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);

//		// submit
//		driver.findElement(By.cssSelector("input#update_submit")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.cssSelector("div#call_score_engine")).click();
//		Thread.sleep(2000);
		// submit
		driver.findElement(By.cssSelector("input#update_submit")).click();
		Thread.sleep(3000);
		Robot pgdwn = new Robot();
		pgdwn.keyPress(KeyEvent.VK_PAGE_DOWN);
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("a#patientHistoryBtn")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//span[text()='Kare Questionnaire'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//a[@data-tooltip='Print With Header & Footer'])[1]/img[1]")).click();
		Thread.sleep(3000);
		// clicking on the camps list
		driver.findElement(By.xpath("(//a[@id='admin-camp-list'])[2]")).click();
		Thread.sleep(3000);
		try {
			driver.findElement(By.cssSelector("input#q_screening_start_date_gteq")).click();
			Thread.sleep(2000);
			LocalDate today = LocalDate.now(); // Get today's date
			String todayDate = String.valueOf(today.getDayOfMonth()); // Extract today's day as string
			boolean dateFound = false;

			// Locate all date elements in the current month
			List<WebElement> dateElements = driver.findElements(By.xpath("(//button[@class='datepicker-day-button'])")); // Replace
																															// with
			// correct
			// selector

			for (WebElement dateElement : dateElements) {
				if (dateElement.getText().trim().equals(todayDate)) { // Check if the date matches today
					System.out.println("Selecting today's date: " + todayDate);
					dateElement.click();
					dateFound = true;
					break;
				}
			}
			// If today's date is not found, navigate to next month and select
			if (!dateFound) {
				System.out.println("Today's date not available in the current month. Moving to next month...");
				WebElement nextMonthButton = driver.findElement(By.xpath("(//button[@class='month-next'])")); // Replace
				// with
				// actual
				// next-month
				// button
				// selector
				nextMonthButton.click();
				// Wait and fetch next month's dates
				Thread.sleep(2000); // Adjust wait time as needed
				List<WebElement> nextMonthDates = driver
						.findElements(By.xpath("(//button[@class='datepicker-day-button'])"));

				for (WebElement dateElement : nextMonthDates) {
					if (dateElement.getText().trim().equals(todayDate)) { // Check for today's date in next month
						System.out.println("Selecting today's date in next month: " + todayDate);
						dateElement.click();
						break;
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		// clicking on the search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the camp
		driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])/div[1]")).click();
		Thread.sleep(2000);
		// enter
		driver.findElement(By.xpath("(//a[text()='Enter'])[1]")).click();
		Thread.sleep(2000);
		// status
		driver.findElement(By.xpath("(//a[@data-tooltip='Status'])[1]/img[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//i[@data-tooltip='Refresh'])[1]")).click();
		Thread.sleep(2000);
		// ok
		driver.findElement(By.xpath("(//input[@value='OK'])[1]")).click();
		Thread.sleep(2000);
		// clicking on the checkout button
		driver.findElement(By.cssSelector("a.btn.green.btn-loader.right")).click();
		Thread.sleep(2000);
		// no.of.patients
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div[1]/div[2]/div[1]/div/div[2]/input"))
				.sendKeys("1");
		Thread.sleep(1000);
		// submit
		driver.findElement(By.cssSelector("input#update_submit")).click();
		Thread.sleep(2000);
		for (int i = 0; i <= 2; i++) {
			WebElement asm = driver.findElement(By.xpath("(//label[text()=' AM'])[1]"));
			asm.click();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		}
		Thread.sleep(5000);
		// submit
		driver.findElement(By.cssSelector("input#update_submit")).click();
		Thread.sleep(2000);
		// yes
		driver.findElement(By.xpath("(//a[text()='Yes'])[1]")).click();
		Thread.sleep(3000);
//				// clicking on the camp
//				driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])/div[1]")).click();
//				Thread.sleep(2000);

		// clicking on the brand logo
		driver.findElement(By.xpath("(//a[@class='brand-logo'])[1]/img[1]")).click();
		Thread.sleep(2000);
		// selecting the ReadyKare CDP
		driver.findElement(By.xpath("(//a[text()='ReadyKare'])[1]")).click();
		Thread.sleep(3000);

		// clicking on the AM/PM role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[1]/div/div/div/div[2]")).click();
		Thread.sleep(2000);
		try {
			driver.findElement(By.cssSelector("input#q_screening_start_date_gteq")).click();
			Thread.sleep(2000);
			LocalDate today = LocalDate.now(); // Get today's date
			String todayDate = String.valueOf(today.getDayOfMonth()); // Extract today's day as string
			boolean dateFound = false;

			// Locate all date elements in the current month
			List<WebElement> dateElements = driver.findElements(By.xpath("(//button[@class='datepicker-day-button'])")); // Replace
																															// with
			// correct
			// selector

			for (WebElement dateElement : dateElements) {
				if (dateElement.getText().trim().equals(todayDate)) { // Check if the date matches today
					System.out.println("Selecting today's date: " + todayDate);
					dateElement.click();
					dateFound = true;
					break;
				}
			}
			// If today's date is not found, navigate to next month and select
			if (!dateFound) {
				System.out.println("Today's date not available in the current month. Moving to next month...");
				WebElement nextMonthButton = driver.findElement(By.xpath("(//button[@class='month-next'])")); // Replace
				// with
				// actual
				// next-month
				// button
				// selector
				nextMonthButton.click();
				// Wait and fetch next month's dates
				Thread.sleep(2000); // Adjust wait time as needed
				List<WebElement> nextMonthDates = driver
						.findElements(By.xpath("(//button[@class='datepicker-day-button'])"));

				for (WebElement dateElement : nextMonthDates) {
					if (dateElement.getText().trim().equals(todayDate)) { // Check for today's date in next month
						System.out.println("Selecting today's date in next month: " + todayDate);
						dateElement.click();
						break;
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		// clicking on the search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the camp
		driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])/div[1]")).click();
		Thread.sleep(2000);
		// enter
		driver.findElement(By.xpath("(//a[text()='Enter'])[1]")).click();
		Thread.sleep(2000);
		// clicking on the checkin button
		driver.findElement(By.xpath("(//a[text()='CheckIn'])[1]")).click();
		Thread.sleep(2000);
		// yes
		driver.findElement(By.xpath("(//input[@value='Yes'])[1]")).click();
		Thread.sleep(4000);
		driver.findElement(By.xpath("(//a[@class='brand-logo'])[1]/img[1]")).click();
		Thread.sleep(2000);
		// selecting the ReadyKare CDP
		driver.findElement(By.xpath("(//a[text()='ReadyKare'])[1]")).click();
		Thread.sleep(3000);

		// clicking on the CampTechnician role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[3]/div/div/div/div[2]")).click();
		Thread.sleep(2000);
		try {
			driver.findElement(By.cssSelector("input#q_screening_start_date_gteq")).click();
			Thread.sleep(2000);
			LocalDate today = LocalDate.now(); // Get today's date
			String todayDate = String.valueOf(today.getDayOfMonth()); // Extract today's day as string
			boolean dateFound = false;

			// Locate all date elements in the current month
			List<WebElement> dateElements = driver.findElements(By.xpath("(//button[@class='datepicker-day-button'])")); // Replace
																															// with
			// correct
			// selector

			for (WebElement dateElement : dateElements) {
				if (dateElement.getText().trim().equals(todayDate)) { // Check if the date matches today
					System.out.println("Selecting today's date: " + todayDate);
					dateElement.click();
					dateFound = true;
					break;
				}
			}
			// If today's date is not found, navigate to next month and select
			if (!dateFound) {
				System.out.println("Today's date not available in the current month. Moving to next month...");
				WebElement nextMonthButton = driver.findElement(By.xpath("(//button[@class='month-next'])")); // Replace
				// with
				// actual
				// next-month
				// button
				// selector
				nextMonthButton.click();
				// Wait and fetch next month's dates
				Thread.sleep(2000); // Adjust wait time as needed
				List<WebElement> nextMonthDates = driver
						.findElements(By.xpath("(//button[@class='datepicker-day-button'])"));

				for (WebElement dateElement : nextMonthDates) {
					if (dateElement.getText().trim().equals(todayDate)) { // Check for today's date in next month
						System.out.println("Selecting today's date in next month: " + todayDate);
						dateElement.click();
						break;
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		// clicking on the search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the camp
		driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])/div[1]")).click();
		Thread.sleep(2000);
		// enter
		driver.findElement(By.xpath("(//a[text()='Enter'])[1]")).click();
		Thread.sleep(3000);
		// adding another patient
		driver.findElement(By.xpath("(//a[@data-tooltip='Add Patient'])[1]/img")).click();
		Thread.sleep(1000);
		// selecting the title
		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
		Thread.sleep(1000);
		Robot mr = new Robot();
		mr.keyPress(KeyEvent.VK_DOWN);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		Robot mr1 = new Robot();
		mr1.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(1000);
		// firstname
		driver.findElement(By.xpath("(//input[@id='first_name'])[1]")).sendKeys("Test");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// lastname
		driver.findElement(By.xpath("(//input[@id='lst_name'])[1]")).sendKeys("Camppatienttwo");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// age
		driver.findElement(By.xpath("(//input[@id='age'])[1]")).sendKeys("55");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// number
		driver.findElement(By.cssSelector("input#nmbr")).sendKeys("8790098544");
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input#nmbr")).sendKeys(Keys.TAB);
		Thread.sleep(2000);
		// submit
		driver.findElement(By.cssSelector("input#update_submit")).click();
		Thread.sleep(4000);
		// closing otp popup
		driver.findElement(By.xpath("(//div[@id='invoice_modal'])[1]/div/div[1]/span[1]/i[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//a[@id='admin-camp-list'])[2]")).click();
		Thread.sleep(2000);
		try {
			driver.findElement(By.cssSelector("input#q_screening_start_date_gteq")).click();
			Thread.sleep(2000);
			LocalDate today = LocalDate.now(); // Get today's date
			String todayDate = String.valueOf(today.getDayOfMonth()); // Extract today's day as string
			boolean dateFound = false;

			// Locate all date elements in the current month
			List<WebElement> dateElements = driver.findElements(By.xpath("(//button[@class='datepicker-day-button'])")); // Replace
																															// with
			// correct
			// selector

			for (WebElement dateElement : dateElements) {
				if (dateElement.getText().trim().equals(todayDate)) { // Check if the date matches today
					System.out.println("Selecting today's date: " + todayDate);
					dateElement.click();
					dateFound = true;
					break;
				}
			}
			// If today's date is not found, navigate to next month and select
			if (!dateFound) {
				System.out.println("Today's date not available in the current month. Moving to next month...");
				WebElement nextMonthButton = driver.findElement(By.xpath("(//button[@class='month-next'])")); // Replace
				// with
				// actual
				// next-month
				// button
				// selector
				nextMonthButton.click();
				// Wait and fetch next month's dates
				Thread.sleep(2000); // Adjust wait time as needed
				List<WebElement> nextMonthDates = driver
						.findElements(By.xpath("(//button[@class='datepicker-day-button'])"));

				for (WebElement dateElement : nextMonthDates) {
					if (dateElement.getText().trim().equals(todayDate)) { // Check for today's date in next month
						System.out.println("Selecting today's date in next month: " + todayDate);
						dateElement.click();
						break;
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		// clicking on the search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);

		// clicking on the camp
		driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])/div[1]")).click();
		Thread.sleep(2000);
		// enter
		driver.findElement(By.xpath("(//a[text()='Enter'])[1]")).click();
		Thread.sleep(3000);
		// searching patient with name
		driver.findElement(By.xpath("(//input[@id='q_frst_nm_or_lst_nm_cont'])[1]")).sendKeys("camp");
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//a[text()='Test Camppatient'])[1]")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//a[@id='admin-camp-list'])[2]")).click();
		Thread.sleep(2000);
		try {
			driver.findElement(By.cssSelector("input#q_screening_start_date_gteq")).click();
			Thread.sleep(2000);
			LocalDate today = LocalDate.now(); // Get today's date
			String todayDate = String.valueOf(today.getDayOfMonth()); // Extract today's day as string
			boolean dateFound = false;

			// Locate all date elements in the current month
			List<WebElement> dateElements = driver.findElements(By.xpath("(//button[@class='datepicker-day-button'])")); // Replace
																															// with
			// correct
			// selector

			for (WebElement dateElement : dateElements) {
				if (dateElement.getText().trim().equals(todayDate)) { // Check if the date matches today
					System.out.println("Selecting today's date: " + todayDate);
					dateElement.click();
					dateFound = true;
					break;
				}
			}
			// If today's date is not found, navigate to next month and select
			if (!dateFound) {
				System.out.println("Today's date not available in the current month. Moving to next month...");
				WebElement nextMonthButton = driver.findElement(By.xpath("(//button[@class='month-next'])")); // Replace
				// with
				// actual
				// next-month
				// button
				// selector
				nextMonthButton.click();
				// Wait and fetch next month's dates
				Thread.sleep(2000); // Adjust wait time as needed
				List<WebElement> nextMonthDates = driver
						.findElements(By.xpath("(//button[@class='datepicker-day-button'])"));

				for (WebElement dateElement : nextMonthDates) {
					if (dateElement.getText().trim().equals(todayDate)) { // Check for today's date in next month
						System.out.println("Selecting today's date in next month: " + todayDate);
						dateElement.click();
						break;
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		// clicking on the search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the camp
		driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])/div[1]")).click();
		Thread.sleep(2000);
		// enter
		driver.findElement(By.xpath("(//a[text()='Enter'])[1]")).click();
		Thread.sleep(3000);
		// checkout
		driver.findElement(By.xpath("(//a[text()='CheckOut'])[1]")).click();
		Thread.sleep(2000);
		// no.of.patients
		driver.findElement(By.xpath("/html/body/main/div/form/div[2]/div[1]/div/div[1]/div[2]/input")).sendKeys("2");
		Thread.sleep(1000);
		for (int i = 0; i <= 2; i++) {
			WebElement asm = driver.findElement(By.xpath("(//label[text()='ASM'])[1]"));
			asm.click();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		}
		Thread.sleep(5000);
		try {
			// submit
			driver.findElement(By.cssSelector("input#update_submit")).click();
			Thread.sleep(2000);
		} catch (Exception e) {
			// TODO: handle exception
		}
		// yes
		driver.findElement(By.xpath("(//a[text()='Yes'])[1]")).click();
		Thread.sleep(3000);
		try {
			driver.findElement(By.cssSelector("input#q_screening_start_date_gteq")).click();
			Thread.sleep(2000);
			LocalDate today = LocalDate.now(); // Get today's date
			String todayDate = String.valueOf(today.getDayOfMonth()); // Extract today's day as string
			boolean dateFound = false;

			// Locate all date elements in the current month
			List<WebElement> dateElements = driver.findElements(By.xpath("(//button[@class='datepicker-day-button'])")); // Replace
																															// with
			// correct
			// selector

			for (WebElement dateElement : dateElements) {
				if (dateElement.getText().trim().equals(todayDate)) { // Check if the date matches today
					System.out.println("Selecting today's date: " + todayDate);
					dateElement.click();
					dateFound = true;
					break;
				}
			}
			// If today's date is not found, navigate to next month and select
			if (!dateFound) {
				System.out.println("Today's date not available in the current month. Moving to next month...");
				WebElement nextMonthButton = driver.findElement(By.xpath("(//button[@class='month-next'])")); // Replace
				// with
				// actual
				// next-month
				// button
				// selector
				nextMonthButton.click();
				// Wait and fetch next month's dates
				Thread.sleep(2000); // Adjust wait time as needed
				List<WebElement> nextMonthDates = driver
						.findElements(By.xpath("(//button[@class='datepicker-day-button'])"));

				for (WebElement dateElement : nextMonthDates) {
					if (dateElement.getText().trim().equals(todayDate)) { // Check for today's date in next month
						System.out.println("Selecting today's date in next month: " + todayDate);
						dateElement.click();
						break;
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		// clicking on the search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the camp
		driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])/div[1]")).click();
		Thread.sleep(2000);
		// enter
		driver.findElement(By.xpath("(//a[text()='Enter'])[1]")).click();
		Thread.sleep(3000);
		Actions cmp = new Actions(driver);
		cmp.moveToElement(driver.findElement(
				By.xpath("/html/body/main/div/div[2]/div/div[2]/div/form/div/div[4]/div/div/div/a[2]/img"))).build()
				.perform();
		Thread.sleep(2000);

		driver.findElement(By.xpath("(//a[@class='brand-logo'])[1]/img[1]")).click();
		Thread.sleep(2000);
		// selecting the ReadyKare CDP
		driver.findElement(By.xpath("(//a[text()='ReadyKare'])[1]")).click();
		Thread.sleep(3000);

		// clicking on the AM/PM role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[1]/div/div/div/div[2]")).click();
		Thread.sleep(2000);
		try {
			driver.findElement(By.cssSelector("input#q_screening_start_date_gteq")).click();
			Thread.sleep(2000);
			LocalDate today = LocalDate.now(); // Get today's date
			String todayDate = String.valueOf(today.getDayOfMonth()); // Extract today's day as string
			boolean dateFound = false;

			// Locate all date elements in the current month
			List<WebElement> dateElements = driver.findElements(By.xpath("(//button[@class='datepicker-day-button'])")); // Replace
																															// with
			// correct
			// selector

			for (WebElement dateElement : dateElements) {
				if (dateElement.getText().trim().equals(todayDate)) { // Check if the date matches today
					System.out.println("Selecting today's date: " + todayDate);
					dateElement.click();
					dateFound = true;
					break;
				}
			}
			// If today's date is not found, navigate to next month and select
			if (!dateFound) {
				System.out.println("Today's date not available in the current month. Moving to next month...");
				WebElement nextMonthButton = driver.findElement(By.xpath("(//button[@class='month-next'])")); // Replace
				// with
				// actual
				// next-month
				// button
				// selector
				nextMonthButton.click();
				// Wait and fetch next month's dates
				Thread.sleep(2000); // Adjust wait time as needed
				List<WebElement> nextMonthDates = driver
						.findElements(By.xpath("(//button[@class='datepicker-day-button'])"));

				for (WebElement dateElement : nextMonthDates) {
					if (dateElement.getText().trim().equals(todayDate)) { // Check for today's date in next month
						System.out.println("Selecting today's date in next month: " + todayDate);
						dateElement.click();
						break;
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		// clicking on the search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the camp
		driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])/div[1]")).click();
		Thread.sleep(2000);
		// enter
		driver.findElement(By.xpath("(//a[text()='Enter'])[1]")).click();
		Thread.sleep(3000);
		Actions cmp1 = new Actions(driver);
		cmp1.moveToElement(driver.findElement(
				By.xpath("/html/body/main/div/div[2]/div/div[2]/div/form/div/div[4]/div/div/div/a[2]/img"))).build()
				.perform();
		Thread.sleep(2000);

		driver.findElement(By.xpath("(//a[@class='brand-logo'])[1]/img[1]")).click();
		Thread.sleep(2000);
		// clicking on the ASM role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[1]/div/div/div/div[2]")).click();
		Thread.sleep(2000);
		try {
			driver.findElement(By.cssSelector("input#q_screening_start_date_gteq")).click();
			Thread.sleep(2000);
			LocalDate today = LocalDate.now(); // Get today's date
			String todayDate = String.valueOf(today.getDayOfMonth()); // Extract today's day as string
			boolean dateFound = false;

			// Locate all date elements in the current month
			List<WebElement> dateElements = driver.findElements(By.xpath("(//button[@class='datepicker-day-button'])")); // Replace
																															// with
			// correct
			// selector

			for (WebElement dateElement : dateElements) {
				if (dateElement.getText().trim().equals(todayDate)) { // Check if the date matches today
					System.out.println("Selecting today's date: " + todayDate);
					dateElement.click();
					dateFound = true;
					break;
				}
			}
			// If today's date is not found, navigate to next month and select
			if (!dateFound) {
				System.out.println("Today's date not available in the current month. Moving to next month...");
				WebElement nextMonthButton = driver.findElement(By.xpath("(//button[@class='month-next'])")); // Replace
				// with
				// actual
				// next-month
				// button
				// selector
				nextMonthButton.click();
				// Wait and fetch next month's dates
				Thread.sleep(2000); // Adjust wait time as needed
				List<WebElement> nextMonthDates = driver
						.findElements(By.xpath("(//button[@class='datepicker-day-button'])"));

				for (WebElement dateElement : nextMonthDates) {
					if (dateElement.getText().trim().equals(todayDate)) { // Check for today's date in next month
						System.out.println("Selecting today's date in next month: " + todayDate);
						dateElement.click();
						break;
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		// clicking on the search
		driver.findElement(By.xpath("(//input[@value='Search'])[1]")).click();
		Thread.sleep(3000);
		// clicking on the camp
		driver.findElement(By.xpath("(//div[@class='upld_dropdown camp_upld_dropdown'])/div[1]")).click();
		Thread.sleep(3000);
	}

	@BeforeTest
	public void beforeTest() throws Exception {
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
		// selecting the Readykare CDP
		driver.findElement(By.xpath("(//a[text()='ReadyKare'])[1]")).click();
		Thread.sleep(3000);
		// selecting Role clicking on AM Role
		driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div[2]/a[1]/div/div/div/div[2]")).click();
		Thread.sleep(3000);
	}

	@AfterTest
	public void afterTest() {
	}

}
