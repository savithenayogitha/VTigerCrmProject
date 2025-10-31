package VTigerPomPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateOrganizationPomPage {
	@FindBy(xpath = "//span[text()=\"Creating New Organization\"]")
	private WebElement createorg_header;
	
	@FindBy(name="accountname")
	private WebElement orgnameTF;
	
	@FindBy(name="button")
	private WebElement saveBtn;
	
	@FindBy(name="industry")
	private WebElement industrydropdown;
	
	@FindBy(name="accounttype")
	private WebElement typedropdown;
	
	@FindBy(id="phone")
	private WebElement PhnoTF;
	
	//Initialization
	public CreateOrganizationPomPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		
	}

	//Utilization
	
	public String getCreateorg_header() {
		return createorg_header.getText();
	}

	
	public void getOrgnameTF(String orgname ) {
		 orgnameTF.sendKeys(orgname);
	}

	public void getSaveBtn() {
	saveBtn.click();
	}

	public WebElement getIndustrydropdown() {
		return industrydropdown;
	}

	public WebElement getTypedropdown() {
		return typedropdown;
	}

	public void getPhnoTF(String phno) {
		 PhnoTF.sendKeys(phno);
	}
	

}
