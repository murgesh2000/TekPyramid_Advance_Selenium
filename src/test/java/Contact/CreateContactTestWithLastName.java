package Contact;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CreateContactTestWithLastName {

	public static void main(String[] args) throws Exception {

		final Map<String, Object> chromePrefs = new HashMap<>();
		chromePrefs.put("credentials_enable_service", false);
		chromePrefs.put("profile.password_manager_enabled", false);
		chromePrefs.put("profile.password_manager_leak_detection", false); // <======== This is the important one

		final ChromeOptions options = new ChromeOptions();
		options.setExperimentalOption("prefs", chromePrefs);

		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\vTigerCommanData.properties");

		Properties pObj = new Properties();
		pObj.load(fis);

		String BROWSER = pObj.getProperty("Browser");
		String URL = pObj.getProperty("URL");
		String UserName = pObj.getProperty("Username");
		String PassWord = pObj.getProperty("password");

		WebDriver driver = null;

		if(BROWSER.equalsIgnoreCase("chrome"))
		{
			driver = new ChromeDriver(options);
		}
		else if (BROWSER.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}else if (BROWSER.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		}

		driver.get(URL);

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();

		driver.findElement(By.name("user_name")).sendKeys(UserName);

		driver.findElement(By.name("user_password")).sendKeys(PassWord);

		driver.findElement(By.id("submitButton")).click();

		driver.findElement(By.xpath("//div[@id='miniCal']/following-sibling::table/tbody/tr/td[@class='small']/table//a[text()='Contacts']")).click();

		driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();


		FileInputStream fisCel = new FileInputStream(".\\src\\test\\resources\\vTiger_TestData.xlsx");

		Workbook wb = WorkbookFactory.create(fisCel);

		Sheet sh = wb.getSheet("Contact");

		Row row = sh.getRow(1);

		String LastNameData = row.getCell(2).toString();

		driver.findElement(By.name("lastname")).sendKeys(LastNameData);

		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();

		String actLastName = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();

		if(actLastName.contains(LastNameData))
		{
			System.out.println(LastNameData+" contact is created==>PASS");
		}else {
			System.out.println(LastNameData+" contact is not created==>FAIL");
		}

		driver.quit();



	}

}
