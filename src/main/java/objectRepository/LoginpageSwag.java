package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginpageSwag
{

	@FindBy(id="user-name")
	private WebElement UsernameTF;
	
	@FindBy(id="password")
	private WebElement PasswordTF;
	
	@FindBy(id="login-button")
	private WebElement LoginBtn;
	
	
	public LoginpageSwag(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}


	public WebElement getUsernameTF() {
		return UsernameTF;
	}


	public WebElement getPasswordTF() {
		return PasswordTF;
	}


	public WebElement getLoginBtn() {
		return LoginBtn;
	}
	
	public void loginToApp(String username, String password)
	{
		UsernameTF.sendKeys(username);
		PasswordTF.sendKeys(password);
		LoginBtn.click();	
	}
	
}
