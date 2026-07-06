package Assignment;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;

public class FlipkartAssignment {

	public static void main(String[] args) throws Exception {

		ChromeOptions op = new ChromeOptions();
		op.addArguments("--incognito");

		WebDriver driver = new ChromeDriver(op);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		Actions act = new Actions(driver);

		driver.get("https://www.flipkart.com/");

		driver.findElement(By.className("b3wTlE")).click();

		driver.findElement(By.name("q")).sendKeys("Samsung mobile");

		driver.findElement(By.className("XFwMiH")).click();

		List<WebElement> txtPhoneNames = driver.findElements(By.xpath("//div[@class='RG5Slk']"));

		for(WebElement phnName :txtPhoneNames)
		{
			System.out.println(phnName.getText());
		}

		String pw = driver.getWindowHandle();
		for(int i=0;i<=txtPhoneNames.size();i++)
		{
			if(i==3)
			{
				txtPhoneNames.get(i).click();
			}
		}

		Set<String> cw = driver.getWindowHandles();

		for(String cws :cw)
		{
			if(driver.getTitle().equalsIgnoreCase("Samsung Mobile- Buy Products Online at Best Price in India - All Categories | Flipkart.com"))
			{
				driver.switchTo().window(cws);
				System.out.println(driver.getTitle());
				/*
				 * WebElement btnAdd =
				 * driver.findElement(By.xpath("(//*[local-name()='svg'])[87]/parent::div"));
				 * act.click(btnAdd).perform();
				 */
			}
		}

		driver.findElement(By.xpath("(//div[@class='_1psv1zeb9 _1psv1ze0 _7dzyg20 _1psv1ze9l _1psv1ze7o _1psv1ze2u _1psv1ze53']/div/div)[1]")).click();


		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File(".\\src\\test\\resources\\Screenshot\\FileKart4thProduct.png");
		FileHandler.copy(src, dest);


		//		driver.quit();

	}

}
