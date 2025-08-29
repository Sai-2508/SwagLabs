package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class InventoryItemPage 

{

	@FindBy(id="add-to-cart")
	private WebElement AddtocartBtn1;
	
	@FindBy(id="back-to-products")
	private WebElement BackPageBtn;
	
	@FindBy(xpath="//A[@data-test='shopping-cart-link']")
	private WebElement cartBtn;
	
	public InventoryItemPage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}

	public WebElement getAddtocartBtn1() {
		return AddtocartBtn1;
	}

	public WebElement getBackPageBtn() {
		return BackPageBtn;
	}

	public WebElement getAddtocartInvenBtn() {
		return cartBtn;
	}

	
	public void AddProduct()
	{
		AddtocartBtn1.click();
		
		cartBtn.click();
		
	}
	
	
	
}
