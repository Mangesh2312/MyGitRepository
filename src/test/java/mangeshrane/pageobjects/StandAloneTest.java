package mangeshrane.pageobjects;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import io.github.bonigarcia.wdm.WebDriverManager;

public class StandAloneTest {

	public static void main(String[] args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://rahulshettyacademy.com/client/");
		
		LandingPage lp = new LandingPage(driver);
		
		
		driver.findElement(By.cssSelector("#userEmail")).sendKeys("m.rane@testmail.com");
		driver.findElement(By.cssSelector("#userPassword")).sendKeys("Iamtester@2022");
		driver.findElement(By.id("login")).click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		
		String productName = "zara coat 3";
		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
		
		WebElement DesiredProduct = products.stream().filter(product->
		product.findElement(By.cssSelector("b")).getText().equalsIgnoreCase(productName)).findFirst().orElse(null);
		
		DesiredProduct.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
		
		//ng-animating
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
		//Thread.sleep(5000);
		
		driver.findElement(By.xpath("(//button[@class='btn btn-custom'])[3]")).click();
		
		List<WebElement> cartProducts = driver.findElements(By.cssSelector("div.cartSection h3"));
		
		Boolean match =  cartProducts.stream().anyMatch(cartProd->cartProd.getText().equalsIgnoreCase(productName));
		Assert.assertTrue(match);
		
		driver.findElement(By.xpath("(//button[@type='button'])[2]")).click();
		
		Actions act = new Actions(driver);
		String countryName = "India";
		act.sendKeys(driver.findElement(By.cssSelector("input[placeholder='Select Country']")), countryName ).build().perform();
		
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.cssSelector("section.ta-results"))));
		driver.findElement(By.xpath("(//button[@type='button'])[2]")).click();
		
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("arguments[0].scrollIntoView()", driver.findElement(By.cssSelector("a.action__submit"))); 
		jse.executeScript("arguments[0].click();", driver.findElement(By.cssSelector("a.action__submit")));
		
		String confirmMsg = driver.findElement(By.cssSelector("h1:nth-child(1)")).getText();
		Assert.assertTrue(confirmMsg.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		
		
//		Thread.sleep(5000);
		driver.quit();

	}

}
