package swagLabsGenericUtilities;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import io.github.bonigarcia.wdm.WebDriverManager;
import objectRepository.InventoryPage;
import objectRepository.LoginpageSwag;

public class BaseClass1
{

	
	 private static final boolean True = true;
	 public FileUtility futil = new FileUtility();
	 public Webdriverutility wutil = new Webdriverutility();
	 public Javautility jutil = new Javautility();
	 public WebDriver driver;
	 public static WebDriver sdriver;
	 
	 @BeforeSuite(alwaysRun=True)
	 public void bsConfig()
	 {
		 System.out.println("==========DB CONNECTION SUCCESSFUL=========");
	 }
	 
	 @BeforeTest
	 @BeforeClass(alwaysRun=True)
	 public void bcconfig(/*String BROWSER*/) throws IOException
		{
			String BROWSER = futil.readDataFromPropertyFile("browser");
			String  URL= futil.readDataFromPropertyFile("url");
			if(BROWSER.equals("edge"))
			   {
				   WebDriverManager.edgedriver().setup();
				   driver=new EdgeDriver();
			   }
			   else if (BROWSER.equals("firefox")) {
				 WebDriverManager.firefoxdriver().setup();
				   driver= new FirefoxDriver();
			}
			
			wutil.maximizeWindow(driver);

			driver.get(URL);

			System.out.println("-------Browser updated----------");
			//For Listeners
			sdriver= driver;

		}

		@BeforeMethod(alwaysRun = True)

		public void bmconfig() throws Throwable {

			String USERNAME = futil.readDataFromPropertyFile("username");

			String PASSWORD = futil.readDataFromPropertyFile("password");

			LoginpageSwag lp= new LoginpageSwag(driver);

			lp.loginToApp(USERNAME, PASSWORD);

			System.out.println("-------------------login successful-----------------------------");

			

		}
			
		
	     @AfterMethod(alwaysRun = True)

	 	public void amconfig() throws InterruptedException {

	 		InventoryPage Ip=new InventoryPage(driver);

	 		Ip.logoutlnk(driver);

	 		System.out.println("-------------------logout successful------------------------");

	 	}

	  //   @AfterTest
	 	@AfterClass(alwaysRun = True)

	 	public void acconfig() {

	 		driver.quit();

	 		System.out.println("------------Browser closed-------------------");

	 	}

	 	@AfterSuite(alwaysRun = True)

	 	public void asconfig() {

	 		System.out.println("-----------db close---------------------------------");

	 	}



	 	
	 	
	 	
	 	
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
}
