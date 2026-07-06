package DDT;

import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import net.datafaker.Faker;

public class DDTUsingRandomClass {

	public static void main(String[] args) {


		WebDriver driver = new ChromeDriver();
		driver.get("http://localhost:8888/");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		
		Random random = new Random();
		
		// Create a Faker instance
        Faker faker = new Faker();

		driver.findElement(By.name("user_name")).sendKeys("admin");

		driver.findElement(By.name("user_password")).sendKeys("admin");

		driver.findElement(By.id("submitButton")).click();

		driver.findElement(By.xpath("(//a[text()='Organizations'])[1]")).click();

		driver.findElement(By.cssSelector("img[title='Create Organization...']")).click();

		driver.findElement(By.name("accountname")).sendKeys(faker.company().name());

		driver.findElement(By.cssSelector("input[title='Save [Alt+S]']")).click();

		System.out.println(driver.findElement(By.cssSelector(".dvHeaderText")).getText() +" is Created ");

	}

}
