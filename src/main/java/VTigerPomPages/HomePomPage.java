package VTigerPomPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePomPage {
	
	//Declaration
	@FindBy(partialLinkText = "Home")
	private WebElement home_header;
	
	@FindBy(linkText = "Contacts")
	private WebElement contacttab;
	
	@FindBy(linkText = "Organizations")
	private WebElement organizationtab;
	
	@FindBy(xpath = "//img[contains(@src,'user')]")
	private WebElement admin;
	
	@FindBy(linkText = "Sign Out")
	private WebElement signoutbtn;
	

	//Initialization
	public HomePomPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	
	//Utilization
	public String getHome_header() {
		return home_header.getText();
	}

	public void getContacttab() {
		 contacttab.click();
	}

	public void getOrganizationtab() {
		 organizationtab.click();
	}

	public WebElement getAdmin() {
		  return admin;
	}

	public WebElement getSignoutbtn() {
		return signoutbtn;
	}

	
	

	
	
	

}
