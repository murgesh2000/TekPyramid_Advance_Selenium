package Assignment;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import net.datafaker.Faker;

public class DemoWebShopAssignement {

	public static void main(String[] args) throws Exception {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		Faker faker = new Faker();

		driver.get("https://demowebshop.tricentis.com/");

		driver.findElement(By.className("ico-register")).click();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.textToBePresentInElementLocated(By.cssSelector("h1"), "Register"));

		driver.findElement(By.id("gender-male")).click();
		driver.findElement(By.id("FirstName")).sendKeys(faker.name().firstName());
		driver.findElement(By.id("LastName")).sendKeys(faker.name().lastName());
		driver.findElement(By.id("Email")).sendKeys(faker.name().username()+"@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("Maddy123");
		driver.findElement(By.id("ConfirmPassword")).sendKeys("Maddy123");		
		driver.findElement(By.id("register-button")).click();	
		wait.until(ExpectedConditions.textToBePresentInElementLocated(By.className("result"), "registration completed"));
		
		driver.findElement(By.xpath("//input[contains(@class,'register')]")).click();
		driver.findElement(By.cssSelector(".button-2.product-box-add-to-cart-button")).click();
		driver.findElement(By.id("giftcard_2_RecipientName")).sendKeys(faker.name().firstName());
		driver.findElement(By.id("giftcard_2_RecipientEmail")).sendKeys(faker.name().username()+"@gmail.com");
		driver.findElement(By.cssSelector(".qty-input")).clear();
		driver.findElement(By.cssSelector(".qty-input")).sendKeys("2");
		driver.findElement(By.cssSelector("input#add-to-cart-button-2")).click();
		driver.findElement(By.xpath("(//a[@href='/books'])[3]")).click();
		driver.findElement(By.xpath("//h2//a[@href='/computing-and-internet']")).click();
		driver.findElement(By.cssSelector(".qty-input")).clear();
		driver.findElement(By.cssSelector(".qty-input")).sendKeys("2");
		driver.findElement(By.cssSelector("input#add-to-cart-button-13")).click();
		driver.findElement(By.xpath("(//a[@href='/cart'])[1]")).click();

		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File(".\\src\\test\\resources\\Screenshot\\DemoWebBeforeCart.png");
		FileHandler.copy(src, dest);

		driver.findElement(By.xpath("(//input[contains(@name,'itemquantity')])[1]")).clear();
		driver.findElement(By.xpath("(//input[contains(@name,'itemquantity')])[1]")).sendKeys("1");
		driver.findElement(By.name("updatecart")).click();

		File src1 = ts.getScreenshotAs(OutputType.FILE);
		File dest1 = new File(".\\src\\test\\resources\\Screenshot\\DemoWebAfterCart.png");
		FileHandler.copy(src1, dest1);

		driver.quit();




	}

}
