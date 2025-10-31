package VTigerPomPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpage {
	
	//Declaration
		@FindBy(linkText = "vtiger")
		private WebElement vtiger_header;
		
		@FindBy(name = "user_name")
		private WebElement usernameTF;
		
		@FindBy(name ="user_password")
		private WebElement passwordTF;
		
		@FindBy(id="submitButton")
		private WebElement loginBtn;
		
		//Initialization
		public Loginpage(WebDriver driver) {
			PageFactory.initElements(driver,this);
		}

		//utilization
		public String getVtiger_header() {
			return vtiger_header.getText();
		}
		
		public void getUsernameTF(String user) {
			 usernameTF.sendKeys(user);
		}

		public void getPasswordTF(String password) {
			 passwordTF.sendKeys(password);
		}

		public void getLoginBtn() {
			loginBtn.click();
		}
		
		public void login(String username,String password) {
			usernameTF.sendKeys(username);
			passwordTF.sendKeys(password);
			loginBtn.click();
		}

}
