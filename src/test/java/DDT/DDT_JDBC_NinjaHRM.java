package DDT;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.mysql.jdbc.Driver;

import net.datafaker.Faker;

public class DDT_JDBC_NinjaHRM {

	public static void main(String[] args) throws Exception {

		final Map<String, Object> chromePrefs = new HashMap<>();
		chromePrefs.put("credentials_enable_service", false);
		chromePrefs.put("profile.password_manager_enabled", false);
		chromePrefs.put("profile.password_manager_leak_detection", false); // <======== This is the important one

		final ChromeOptions options = new ChromeOptions();
		options.setExperimentalOption("prefs", chromePrefs);

		WebDriver driver = new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().window().maximize();

		Faker fake = new Faker();
		String project_name = fake.company().name();

		driver.get("http://49.249.29.4:8091/");

		driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
		driver.findElement(By.xpath("//button[text()='Sign in']")).click();

		/*
		 * Alert art = wait.until(ExpectedConditions.alertIsPresent()); art.accept();
		 */

		//		Thread.sleep(3000);

		driver.findElement(By.xpath("//a[text()='Projects']")).click();

		driver.findElement(By.xpath("//span[text()='Create Project']")).click();

		driver.findElement(By.name("projectName")).sendKeys(project_name);

		driver.findElement(By.name("createdBy")).sendKeys("Murugesh");

		WebElement SelectProjStatus = driver.findElement(By.xpath("(//select[@name='status'])[2]"));

		Select selProj = new Select(SelectProjStatus);
		//		select.selectByVisibleText("OnGoing");
		selProj.selectByIndex(1);

		driver.findElement(By.xpath("//input[@value='Add Project']")).click();

		String URL = "jdbc:mysql://49.249.29.4:3307";
		String USN = "root@%";
		String PWD = "root";

		Driver driverRef = new Driver();

		DriverManager.registerDriver(driverRef);

		Connection conn = DriverManager.getConnection(URL, USN, PWD);

		Statement stat = conn.createStatement();

		stat.execute("use ninza_hrm;");

		ResultSet resSet = stat.executeQuery("select * from project where project_name='"+project_name+"';");

		//		System.out.println(resSet.getString(0));
		while(resSet.next())
		{
			System.out.println(resSet.getString(1)+"\t"+resSet.getString(2)+"\t"+resSet.getString(3)+"\t"+resSet.getString(4)+"\t"+resSet.getString(5)+"\t"+resSet.getString(6));
		}

		driver.quit();


	}

}
