package mangeshrane.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;



public class CartPage extends AbstractComponents{

	WebDriver driver;
	public CartPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css="div.cartSection h3")
	List<WebElement> cartProducts;
	
	@FindBy(xpath="(//button[@type='button'])[2]")
	WebElement checkOutButton;
	
	
	
	public List<WebElement> getCartProducts()
	{
		return cartProducts;
	}
	
	public Boolean verifyProductDisplay(String productName)
	{
		Boolean match =  getCartProducts().stream().anyMatch(cartProd->cartProd.getText().equalsIgnoreCase(productName));
		return match;
	}
	
	public CheckOutPage goToCheckOutPage()
	{
		checkOutButton.click();
		CheckOutPage checkoutpage = new CheckOutPage(driver);
		return checkoutpage;
	}
	
	
}
