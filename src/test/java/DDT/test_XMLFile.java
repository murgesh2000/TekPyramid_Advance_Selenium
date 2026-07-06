package DDT;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;
import org.testng.xml.XmlTest;

import net.datafaker.Faker;

public class test_XMLFile {

	@Test
	public void XMLFileTest(XmlTest test)
	{

		String BROWSER = test.getParameter("browser");
		String URL = test.getParameter("url");
		String UserName = test.getParameter("username");
		String PassWord = test.getParameter("password");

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

		System.out.println(driver.findElement(By.cssSelector(".dvHeaderText")).getText().substring(10) +" is Created ");

		driver.quit();
	}

}
