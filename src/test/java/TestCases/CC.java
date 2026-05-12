package TestCases;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CC {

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

		driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
		Thread.sleep(2000);
		driver.findElement(By.name("campaignName")).sendKeys("infy");
		WebElement target = driver.findElement(By.name("targetSize"));
		target.clear();
		target.sendKeys("10");
		driver.findElement(By.name("campaignStatus")).sendKeys("ACTIVE");
		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
		Thread.sleep(2000);
		WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));
		//Explicit wait
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(toastmsg));
		String msg = toastmsg.getText();
		if(msg.contains("infy"))
		{
			System.out.println("Campaign created");
		}
		else
		{
			System.out.println("Campaign not created");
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
