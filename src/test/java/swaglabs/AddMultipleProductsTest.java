package swaglabs;

import org.testng.annotations.Test;

import objectRepository.CartPage;
import objectRepository.InventoryItemPage;
import objectRepository.InventoryPage;
import swagLabsGenericUtilities.BaseClass1;

public class AddMultipleProductsTest extends BaseClass1
{
	
	
	@Test(groups = {"smoke","Regression"})
	public void AddToCartProd() throws InterruptedException 
	{
		InventoryPage ip= new InventoryPage(driver);
		
		InventoryItemPage iip= new InventoryItemPage(driver);
	
		CartPage cp= new CartPage(driver);
		
		int totalProds = ip.getProductCount();
		
		for (int i = 0; i < totalProds; i++) {
            String expectedprod = ip.getprodName(i);
            
            ip.ClickProduct(i);
            
            iip.AddProduct();
            
            String actualprod = cp.getProductT(i);
            
            if(expectedprod.equalsIgnoreCase(actualprod))
            {
            	System.out.println((i+1)+"---------product added---------------------------------------");
            }
            
            cp.clickOnContinueShopping();
		
		
		
	}

	}

}



