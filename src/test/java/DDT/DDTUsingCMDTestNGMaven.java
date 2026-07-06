package DDT;

import java.io.FileInputStream;
import java.time.Duration;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import net.datafaker.Faker;

public class DDTUsingCMDTestNGMaven {

	@Test
	public void readDatafromCMD() throws Exception
	{
		String BROWSER = System.getProperty("Browser");
		String URL = System.getProperty("URL");
		String UserName = System.getProperty("Username");
		String PassWord = System.getProperty("password");

		System.out.println(BROWSER);
		System.out.println(URL);
		System.out.println(UserName);
		System.out.println(PassWord);

		Faker faker = new Faker();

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

		driver.findElement(By.name("accountname")).sendKeys(faker.company().name());

		driver.findElement(By.cssSelector("input[title='Save [Alt+S]']")).click();

		System.out.println(driver.findElement(By.cssSelector(".dvHeaderText")).getText() +" is Created ");

		wb.close();
		driver.quit();

		//mvn -Dtest="DDTUsingCMDTestNGMaven" test -DURL="http://localhost:8888" -DBrowser="chrome" -DUsername="admin" -Dpassword="admin"


	}

}
