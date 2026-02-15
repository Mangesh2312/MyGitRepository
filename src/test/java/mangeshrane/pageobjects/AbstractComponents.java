package mangeshrane.pageobjects;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



public class AbstractComponents{

	WebDriver driver;
	public AbstractComponents(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	

	@FindBy(xpath="(//button[@class='btn btn-custom'])[3]")
	WebElement cartButton;
	
	@FindBy(xpath="(//button[@class='btn btn-custom'])[2]")
	WebElement ordersButton;
	
	
	public void waitForElementToAppear(By findBy)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
	}
	
	public void waitForElementToDisappear(WebElement ele)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.invisibilityOf((ele)));
	}
	
	public CartPage goToCartPage() throws InterruptedException
	{
		Thread.sleep(3000);
		cartButton.click();
		CartPage cartPage = new CartPage(driver);
		return cartPage;
	}
	
	public OrdersPage goToOrdersPage() throws InterruptedException
	{
		Thread.sleep(3000);
		cartButton.click();
		OrdersPage orderPage = new OrdersPage(driver);
		return orderPage;
	}
	
}
