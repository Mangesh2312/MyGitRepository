package mangeshrane;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TawdeVivahMnadal2 {

	static WebDriverWait wait;
	static JavascriptExecutor js;
	public static void main(String[] args) throws Exception{
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		js = (JavascriptExecutor)driver;
		
		driver.manage().window().maximize();
		driver.get("https://www.tawdevivah.com/index.php?option=com_content&view=article&id=6&Itemid=145");
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.cssSelector("div#sbox-window"))));
		
		driver.switchTo().activeElement().findElement(By.cssSelector("a#sbox-btn-close")).click();
		
		driver.findElement(By.id("modlgn-username")).sendKeys("Mangesh2312");
		
		js.executeScript("arguments[0].value='Vivah@2022'", driver.findElement(By.id("modlgn-passwd")));
		js.executeScript("arguments[0].click();", driver.findElement(By.cssSelector("button.btn")));
		
		driver.findElement(By.cssSelector("div[id='partnersearch'] input:nth-child(7)")).click();
		
		selectValues(driver,"cb_maritalstatus", "Unmarried");
		selectValues(driver,"cb_dob__maxval","28");
		
		driver.findElement(By.cssSelector("input.button")).click();
		
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("(//a[@href='#end'])[1]"))));
		js.executeScript("arguments[0].scrollIntoView();", driver.findElement(By.xpath("(//a[@href='#end'])[1]")));
		String lastPage = driver.findElement(By.xpath("(//a[@href='#end'])[1]")).getText();
		System.out.println("LAST PAGE NUMBER:-"+lastPage);
		
		List<WebElement> profiles;
//		for(int j=1;j<=Integer.parseInt(lastPage);j++)
//		{
//			profiles= driver.findElements(By.xpath("//div[@id='cbUserTable']/div"));
//			System.out.println("TOTAL NO OF PROFILES "+profiles.size());
//			for(int i=0;i<=profiles.size();i++) 
//			{
//				if(i==21)
//				{
//					System.out.println("INSIDE IF LOOP TO CLICK NEXT...");
//					js.executeScript("arguments[0].scrollIntoView();", driver.findElement(By.xpath("//a[@href='#next']")));
//					driver.findElement(By.xpath("//a[@href='#next']")).click();
//					i=0;
//					break;
//				}
//				profiles.get(i).click();
//				Thread.sleep(2000);
//				js.executeScript("arguments[0].scrollIntoView();", driver.findElement(By.xpath("(//div[@id='cb_tabid_23']//div)[3]")));
//				String profileName = driver.findElement(By.xpath("(//div[@id='cb_tabid_23']//div)[3]")).getText();
//				String profileNumber = driver.findElement(By.xpath("(//div[@id='cb_tabid_23']//div)[6]")).getText();
//				String monthlySalary = driver.findElement(By.xpath("//div[@id='cbtf_26']/div[4]/div")).getText();
//				System.out.println(i+":- "+"Profile Name:- "+profileName+": :"+"Profile Number:- "+profileNumber+"Monthly Salary:- "+monthlySalary);
//				Thread.sleep(2000);
//				driver.navigate().back();
//				//wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//div[@class='page-header cbUserListTitle']/h3"))));			
//			}
//		}
		for(int j=1;j<Integer.parseInt(lastPage);j++)
		{
			profiles = driver.findElements(By.xpath("//div[@id='cbUserTable']/div//a/img"));
			List<WebElement> profileNumber = driver.findElements(By.cssSelector("span.cbUserListFC_cb_profileno"));
			System.out.println("Page Number:- "+j);
			for(int i=0;i<profiles.size();i++) 
			{
				System.out.println(i+":"+"NAME:- "+profiles.get(i).getAttribute("title")+" Profile Number:- "+profileNumber.get(i).getText());
			}
			js.executeScript("arguments[0].scrollIntoView();", driver.findElement(By.xpath("//a[@href='#next']")));
			driver.findElement(By.xpath("//a[@href='#next']")).click();
			wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//div[@class='page-header cbUserListTitle']/h3"))));
		}

	}
	
	
	
	public static void selectValues(WebDriver driver,String id,String visibleText)
	{
		Select select = new Select(driver.findElement(By.id(id)));
		select.selectByVisibleText(visibleText);
	}

}
