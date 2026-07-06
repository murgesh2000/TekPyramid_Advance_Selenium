package DDT;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class ExcellIntegrationSelenium {

	public static void main(String[] args) throws Exception {

		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\CommanData.properties");
		Properties prop = new Properties();
		prop.load(fis);

		String BROWSER = prop.getProperty("Browser");
		String URL = prop.getProperty("URL");
		String UserName = prop.getProperty("Username");
		String PassWord = prop.getProperty("password");

		WebDriver driver = null;

		if(BROWSER.equalsIgnoreCase("chrome"))
		{
			driver = new ChromeDriver();
		}
		else if (BROWSER.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}else if (BROWSER.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		}

		FileInputStream fExcelis = new FileInputStream(".\\src\\\\test\\resources\\Normal_ExcellFile.xlsx");

		Workbook wb = WorkbookFactory.create(fExcelis);
		Sheet sh =  wb.getSheet("Sheet1");
		String orgnisationTD = sh.getRow(1).getCell(1).toString();


		driver.get(URL);

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();

		driver.findElement(By.name("user_name")).sendKeys(UserName);

		driver.findElement(By.name("user_password")).sendKeys(PassWord);

		driver.findElement(By.id("submitButton")).click();

		driver.findElement(By.xpath("(//a[text()='Organizations'])[1]")).click();

		driver.findElement(By.cssSelector("img[title='Create Organization...']")).click();

		driver.findElement(By.name("accountname")).sendKeys(orgnisationTD);

		driver.findElement(By.cssSelector("input[title='Save [Alt+S]']")).click();

		System.out.println(driver.findElement(By.cssSelector(".dvHeaderText")).getText() +" is Created ");
		
		wb.close();
		driver.quit();

	}

}
