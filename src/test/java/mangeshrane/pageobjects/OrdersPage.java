package mangeshrane.pageobjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrdersPage extends AbstractComponents {
	WebDriver driver;
	
	public OrdersPage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css="tr td:nth-child(3)")
	List<WebElement> orderedProducts;
	
	
	public List<WebElement> getOrderedProducts()
	{
		return orderedProducts;
	}
	
	
	public Boolean verifyOrderDisplay(String productName)
	{
		Boolean match =  getOrderedProducts().stream().anyMatch(cartProd->cartProd.getText().equalsIgnoreCase(productName));
		return match;
	}

}
