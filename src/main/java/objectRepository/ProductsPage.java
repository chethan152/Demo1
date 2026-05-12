package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductsPage {
	
	WebDriver driver;
	public ProductsPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(linkText="Products")
	private WebElement prod;
	
	@FindBy(xpath="//span[text()='Add Product']")
	private WebElement addProdBtn;
	
	@FindBy(name="productName")
	private WebElement prodnameTF;
	
	@FindBy(name="productCategory")
	private WebElement prodcatdropdown;
	
	@FindBy(name="vendorId")
	private WebElement vendorIddropdown;
	
	@FindBy(name="quantity")
	private WebElement quanTF;
	
	@FindBy(name="price")
	private WebElement priceTF;
	
    @FindBy(xpath="//button[@type='submit']")
	private WebElement createprodSubmitBtn;
	
	@FindBy(xpath="//div[@role='alert']")
	private WebElement toastmsg;
	
	@FindBy(xpath="//button[@aria-label='close']")
	private WebElement closemsg;

	public WebElement getProd() {
		return prod;
	}

	public WebElement getAddProdBtn() {
		return addProdBtn;
	}

	public WebElement getProdnameTF() {
		return prodnameTF;
	}

	public WebElement getProdcatdropdown() {
		return prodcatdropdown;
	}

	public WebElement getVendorIddropdown() {
		return vendorIddropdown;
	}

	public WebElement getQuanTF() {
		return quanTF;
	}
	
	public WebElement getpriceTF() {
		return priceTF;
	}

	public WebElement getCreateprodSubmitBtn() {
		return createprodSubmitBtn;
	}

	public WebElement getToastmsg() {
		return toastmsg;
	}

	public WebElement getClosemsg() {
		return closemsg;
	}
	
	

}

