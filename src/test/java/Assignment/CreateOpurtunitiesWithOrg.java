package Assignment;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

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
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateOpurtunitiesWithOrg {

	public static void main(String[] args) throws Exception {

		final Map<String, Object> chromePrefs = new HashMap<>();
		chromePrefs.put("credentials_enable_service", false);
		chromePrefs.put("profile.password_manager_enabled", false);
		chromePrefs.put("profile.password_manager_leak_detection", false); 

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

		if(BROWSER.equalsIgnoreCase("chrome")){
			driver = new ChromeDriver(options);
		}
		else if (BROWSER.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}else if (BROWSER.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		}

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		driver.get(URL);

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();

		driver.findElement(By.name("user_name")).sendKeys(UserName);

		driver.findElement(By.name("user_password")).sendKeys(PassWord);

		driver.findElement(By.id("submitButton")).click();

		driver.findElement(By.xpath("//td[@class='tabUnSelected']/a[text()='Opportunities']")).click();

		driver.findElement(By.xpath("//img[@title='Create Opportunity...']")).click();

		FileInputStream fisCel = new FileInputStream(".\\src\\test\\resources\\vTiger_TestData.xlsx");

		Workbook wb = WorkbookFactory.create(fisCel);

		Sheet sh = wb.getSheet("Opertunities");

		Row row = sh.getRow(1);

		String opertunityName = row.getCell(2).toString();
		String organ = row.getCell(3).toString();

		driver.findElement(By.name("potentialname")).sendKeys(opertunityName);

		String pw = driver.getWindowHandle();

		WebElement organizationAddBtn = driver.findElement(By.cssSelector("#related_to_display+img[title='Select']"));

		Actions act = new Actions(driver);
		act.moveToElement(organizationAddBtn).click().perform();
		//		wait.until(ExpectedConditions.alertIsPresent()).accept();

		Set<String> cw = driver.getWindowHandles();

		for(String cwh :cw)
		{
			if(!cwh.equals(pw))
			{
				driver.switchTo().window(cwh);
				List<WebElement> orgNamesWE = driver.findElements(By.xpath("//form[@name='selectall']//td/a"));

				for(WebElement orgName :orgNamesWE)
				{
					if(orgName.getText().equalsIgnoreCase(organ))
					{
						orgName.click();
						driver.switchTo().window(pw);
						break;
					}
				}

			}
		}

		driver.findElement(By.xpath("(//input[@title='Save [Alt+S]'])[1]")).click();

		String actOperName = driver.findElement(By.xpath("//span[@id='dtlview_Opportunity Name']")).getText();
		String actOrganisation = driver.findElement(By.xpath("//a[@title='Organizations']")).getText();


		if(actOperName.contains(opertunityName))
		{
			System.out.println(actOperName+" opertunity is created==>PASS");
		}else {
			System.out.println(actOperName+" opertunity is not created==>FAIL");
		}

		if(actOrganisation.contains(organ))
		{
			System.out.println(actOrganisation+" Organisation is selected==>PASS");
		}else {
			System.out.println(actOrganisation+" Organisation is not selected==>FAIL");
		}

		driver.quit();

	}

}
