package mangeshrane.pageobjects;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import mangeshrane.TestComponents.BaseTest;
import mangeshrane.data.DataReader;


public class SubmitOrderTest extends BaseTest{

		String productName = "zara coat 3";
	
		@Test(dataProvider = "getDataFromJson" , groups = {"Purchase"})
		public void sumbitOrder(HashMap<String, String> input) throws Exception{
		ProductCatalogue productCatalogue =landingPage.loginApplication(input.get("email"),input.get("password"));
		//useid:- dummy.test@testing.com  pwd:- Test@1234
		
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(input.get("product"));
		
		CartPage cartPage = productCatalogue.goToCartPage();
		List<WebElement> cartProducts = cartPage.getCartProducts();
		cartPage.verifyProductDisplay(input.get("product"));
		Assert.assertTrue(cartPage.verifyProductDisplay(input.get("product")));
		CheckOutPage checkoutpage = cartPage.goToCheckOutPage();
		
		String countryName = "India";
		checkoutpage.selectCountry(countryName);
		ConfirmationPage confirmPage = checkoutpage.submitOrder();
		confirmPage.getHeader();
		System.out.println(confirmPage.getHeader());
		Assert.assertTrue(confirmPage.getHeader().equalsIgnoreCase("THANKYOU FOR THE ORDER."));
	}
		
//		@Test(dependsOnMethods = {"sumbitOrder"})
//		public void orderHistoryTest() throws InterruptedException
//		{
//			ProductCatalogue productCatalogue =landingPage.loginApplication("m.rane@testmail.com", "Iamtester@2022");
//			OrdersPage orderPage = productCatalogue.goToOrdersPage();
//			Assert.assertTrue(orderPage.verifyOrderDisplay(productName));
//		}
		
		@DataProvider
		public Object[][] getData()
		{
			return new Object[][] {{"m.rane@testmail.com","Iamtester@2022","zara coat 3"},{"dummy.test@testing.com","Test@1234","adidas original"}};
		}
		
		@DataProvider
		public Object[][] getData1()
		{
			HashMap<String,String> map = new HashMap<String,String>();
			map.put("email", "m.rane@testmail.com");
			map.put("password", "Iamtester@2022");
			map.put("product", "zara coat 3");
			
			HashMap<String,String> map1 = new HashMap<String,String>();
			map1.put("email", "dummy.test@testing.com");
			map1.put("password", "Test@1234");
			map1.put("product", "adidas original");
						
			return new Object[][] {{map},{map1}};
		}
		
		@DataProvider
		public Object[][] getDataFromJson() throws Exception
		{
			DataReader dataReader = new DataReader();
			
			List<HashMap<String,String>> data = dataReader.getJsonData("C:\\Automation Data\\SeleniumFrameworkDesign\\src\\test\\java\\mangeshrane\\data\\PurchaseOrderData.json");
			
			return new Object[][] {{data.get(0)},{data.get(1)}};
		}
		
	
		
		
}
	

