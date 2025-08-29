package objectRepository;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage
{

	@FindBy(className = "inventory_item_name")
	private List<WebElement> productsT;
	
	@FindBy(id="remove-sauce-labs-backpack")
	private WebElement removebtn;
	
	@FindBy(id="checkout")
	private WebElement checkoutbtn;
	
	@FindBy(id="continue-shopping")
	private WebElement continue_Shopping;
	
	public CartPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}

	public String getProductT(int index) {
		return productsT.get(index).getText();
	}
	
	public void clickOnContinueShopping() {
		continue_Shopping.click();
	}
	
	

}
