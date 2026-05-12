package TestCases;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Addprod {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://49.249.28.218:8098/");
		Thread.sleep(2000);
		driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(3000);
		Date date=new Date();
		SimpleDateFormat sim=new SimpleDateFormat("dd-MM-yyyy");
		sim.format(date);
		Calendar cal = sim.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH,30);
		String daterequired = sim.format(cal.getTime());

		Random ran = new Random();
		int rand = ran.nextInt(1000);
		driver.findElement(By.linkText("Products")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[text()='Add Product']")).click();
		driver.findElement(By.name("productName")).sendKeys("prod"+rand);
		WebElement quan = driver.findElement(By.name("quantity"));
		quan.clear();
		quan.sendKeys("5");
		WebElement price = driver.findElement(By.name("price"));
		price.clear();
		price.sendKeys("0.02");
		WebElement prodcat = driver.findElement(By.name("productCategory"));
		Select s=new Select(prodcat);
		prodcat.click();
		s.selectByValue("Furniture");
		Thread.sleep(2000);
		WebElement vid = driver.findElement(By.name("vendorId"));
		Select s1=new Select(vid);
		vid.click();
		s1.selectByIndex(4);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(2000);
		//validate
		WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));
		//Explicit wait
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(toastmsg));
		String msg = toastmsg.getText();
		if(msg.contains("prod"))
		{
			System.out.println("Product created");
		}
		else
		{
			System.out.println("Product not created");
		}
		

		Thread.sleep(4000);
		
		//validate
		WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
		Actions a=new Actions(driver);
		a.moveToElement(icon).perform();
		WebElement Logout = driver.findElement(By.xpath("//div[@class='dropdown-item logout']"));
		a.moveToElement(Logout).click().perform();
		driver.quit();
		
	}

}
