	package genericUtility;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebdriverUtility {

	//implicit wait
	public void waitForPageToLoad(WebDriver driver)
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	//explicit wait
	public void waitForVisibilityOfElement(WebDriver driver,WebElement element)
	{
		
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(element));
	}
	
	//frame -frame(int index)
	public void switchToFrame(WebDriver driver,int index)
	{
		driver.switchTo().frame(index);
	}
	
	//frame -frame(String idorname )
	public void switchToFrame(WebDriver driver,String nameorId)
	{
		driver.switchTo().frame(nameorId);
	}
	
	//frame -frame(frameElement)
	public void switchToFrame(WebDriver driver,WebElement frameElement)
	{
		driver.switchTo().frame(frameElement);
	}
	
	public void switchToAlertAndAccept(WebDriver driver)
	{
		driver.switchTo().alert().accept();
	}

	public void switchToAlertAndDismiss(WebDriver driver)
	{
		driver.switchTo().alert().dismiss();
	}
	
	public String switchToAlertAndText(WebDriver driver)
	{
		String text1 = driver.switchTo().alert().getText();
		return text1;
	}
	
	public void switchToAlertAndSendKeys(WebDriver driver,String text)
	{
		driver.switchTo().alert().sendKeys(text);
	}
	
	public void select(WebElement element,int index)
	{
		Select s=new Select(element);
		s.selectByIndex(index);
	}
	
	public void select1(WebElement element,String value)
	{
		Select s=new Select(element);
		s.selectByValue(value);
	}
	
	public void select2(WebElement element,String text)
	{
		Select s=new Select(element);
		s.selectByVisibleText(text);
	}
	
	public void mouseHoverOnWebElement(WebDriver driver,WebElement element)
	{
		Actions a=new Actions(driver);
		a.moveToElement(element).perform();
		
	}
	
	public void clickOnWebElement(WebDriver driver,WebElement element)
	{
		Actions a=new Actions(driver);
		a.moveToElement(element).click().perform();
	}
	
	public void doubleClickOnWebElement(WebDriver driver,WebElement element)
	{
		Actions a=new Actions(driver);
		a.doubleClick(element).perform();
	}
	
	public void rightClickOnWebElement(WebDriver driver,WebElement element)
	{
		Actions a=new Actions(driver);
		a.contextClick(element).perform();
	}
	
	public void passInput(WebDriver driver,WebElement element,String text)
	{
		Actions a=new Actions(driver);
		a.click(element).sendKeys(text).perform();
	}
	
	public void switchToWindow(WebDriver driver)
	{
		Set<String> allWindId = driver.getWindowHandles();
		for(String id:allWindId)
		{
			driver.switchTo().window(id);
		}
	}
	
	public void takeScreenshot(WebDriver driver,String filename) throws IOException
	{
		TakesScreenshot tks=(TakesScreenshot)driver;
		File src = tks.getScreenshotAs(OutputType.FILE);
		File dest = new File("./errorshots/"+filename+".png");
		FileHandler.copy(src, dest);
	}
	
	public void toScrollBy(WebDriver driver,int x,int y)
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy("+x+","+y+")");
	}
	
	
	
}


