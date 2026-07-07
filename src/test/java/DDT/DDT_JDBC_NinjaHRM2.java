package DDT;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

import com.mysql.jdbc.Driver;

import net.datafaker.Faker;

public class DDT_JDBC_NinjaHRM2 {

	public static void main(String[] args) throws Exception {


		Faker fake = new Faker();
		Random random = new Random();

		String URL = "jdbc:mysql://49.249.29.4:3307/ninza_hrm";
		String USN = "root@%";
		String PWD = "root";
		String companyName = fake.company().name();
		int ranNum = random.nextInt(500);


		String insertQueary = "INSERT INTO project ( project_id,created_by, created_on, project_name, status, team_size) VALUES ( 'NH_PROJ_"+ranNum+"','Murugesh', '07/07/2026', '"+companyName+"', 'Created', 1)";

		Driver driverRef = new Driver();

		DriverManager.registerDriver(driverRef);

		Connection conn = DriverManager.getConnection(URL, USN, PWD);

		Statement stat = conn.createStatement();

		System.out.println(stat.executeUpdate(insertQueary));

		ChromeOptions options = new ChromeOptions();
		options.addArguments("--incognito");

		WebDriver driver = new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().window().maximize();

		driver.get("http://49.249.29.4:8091/");

		driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
		driver.findElement(By.xpath("//button[text()='Sign in']")).click();


		driver.findElement(By.xpath("//a[text()='Projects']")).click();

		WebElement SelectByOpt = driver.findElement(By.xpath("(//select[@class='form-control'])[1]"));
		Select selOpt = new Select(SelectByOpt);
		selOpt.selectByValue("projectName");

		driver.findElement(By.xpath("(//input[@type='text'])[1]")).sendKeys(companyName);

		System.out.println(driver.findElement(By.xpath("//tbody//tr//td[2]")).getText());

		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File(".\\src\\test\\resources\\Screenshot\\NinjaHRMSS2.png");
		FileHandler.copy(src, dest);

		driver.quit();



	}

}
