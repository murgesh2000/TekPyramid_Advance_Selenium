package DDT;

import java.io.FileReader;
import java.time.Duration;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import net.datafaker.Faker;

public class test_Using_JSONFile  {

	public static void main(String[] args) throws Exception {


		FileReader fr = new FileReader("./src/test/resources/CommanData.json");

		JSONParser parser = new JSONParser();

		Object obj = parser.parse(fr);

		JSONObject map = (JSONObject) obj;

		String BROWSER = map.get("Browser").toString();
		String URL = map.get("Url").toString();
		String UserName = map.get("username").toString();
		String PassWord = map.get("password").toString();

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
