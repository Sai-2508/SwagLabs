package objectRepository;



import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class InventoryPage
{

	@FindBy(name="Open Menu")
	private WebElement MenuBtn;
	
	@FindBy(xpath="//*[@data-test='shopping-cart-link']")
	private WebElement AddtocartBtn;
	
	@FindBy(className = "inventory_item_name")
	  private List<WebElement> Allproducts;

	
	@FindBy(id="inventory_sidebar_link")
	private WebElement AllItemsLnk;
	
	@FindBy(id="about_sidebar_link")
	private WebElement AboutLnk;
	
	@FindBy(linkText="Logout")
	private WebElement LogoutLnk;
	
	@FindBy(id="reset_sidebar_link")
	private WebElement ResetLinkText;
	
	
	
	public InventoryPage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}


	public WebElement getMenuBtn() {
		return MenuBtn;
	}


	public WebElement getAddtocartBtn() {
		return AddtocartBtn;
	}

	public WebElement getAllItemsLnk() {
		return AllItemsLnk;
	}


	public WebElement getAboutLnk() {
		return AboutLnk;
	}


	public WebElement getLogoutLnk() {
		return LogoutLnk;
	}


	public WebElement getResetLinkText() {
		return ResetLinkText;
	}

	
	
	public void ClickProduct(int index)
	{
		Allproducts.get(index).click();
		
	}
	
	public int getProductCount() {
      return Allproducts.size();
	}
	public String getprodName(int index) 
	{
		 return Allproducts.get(index).getText();
		
	}
	
	public void logoutlnk(WebDriver driver)
	{
		MenuBtn.clear();
		LogoutLnk.click();
		
	}
	
	
	
	
	
	

	
	
	
	
	
	
	
}
