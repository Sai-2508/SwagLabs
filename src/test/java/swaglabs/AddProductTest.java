package swaglabs;

import org.testng.annotations.Test;

import objectRepository.InventoryItemPage;
import objectRepository.InventoryPage;
import objectRepository.LoginpageSwag;
import swagLabsGenericUtilities.BaseClass1;

public class AddProductTest  extends BaseClass1

{

	@Test(groups = {"smoke","Regression"})
	public void Addprodswag()
	{
	LoginpageSwag lp = new LoginpageSwag(driver);
	
	InventoryPage Ip = new InventoryPage(driver);
	
	InventoryItemPage IIp= new InventoryItemPage(driver);
	
	
	   Ip.ClickProduct(1);
	   
	   IIp.AddProduct();
	   
	
	}
	
}
