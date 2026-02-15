package mangeshrane.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class CheckOutPage extends AbstractComponents{
	WebDriver driver;
	
	public CheckOutPage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css="input[placeholder='Select Country']")
	WebElement country;
	
	@FindBy(xpath="(//button[@type='button'])[2]")
	WebElement selectCountry;
	
	@FindBy(css="a.action__submit")
	WebElement placeOrder;
	
	By results = By.cssSelector("section.ta-results");
	
	
	public void selectCountry(String countryName)
	{
		Actions act = new Actions(driver);
		act.sendKeys(country, countryName ).build().perform();
		waitForElementToAppear(results);
		selectCountry.click();
	}
	
	public ConfirmationPage submitOrder()
	{
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("arguments[0].scrollIntoView()", placeOrder); 
		jse.executeScript("arguments[0].click();", placeOrder);
		ConfirmationPage confirmPage = new ConfirmationPage(driver);
		return confirmPage;
	}
	
	
}
