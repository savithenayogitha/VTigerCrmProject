package VTigerPomPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateContactPomPage {
	@FindBy(xpath="//span[text()=\"Creating New Contact\"]")
	private WebElement createcon_header;
	
	@FindBy(name="lastname")
	private WebElement lastnameTF;
	
	@FindBy(xpath="//img[@alt='Select']")
	private WebElement orgplusicon;
	
	@FindBy(id="search_txt")
	private WebElement orgsearchTf;
	
	@FindBy(name="search")
	private WebElement orgsearchBtn;
	
	@FindBy(linkText="accountname")
	private WebElement orgname;
	
	@FindBy(name="button")
	private WebElement saveBtn;
	
	@FindBy(name="support_start_date")
	private WebElement startdateTF;
	
	@FindBy(name="support_end_date")
	private WebElement enddateTF;
	
	public  CreateContactPomPage (WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		
	}

	public String getCreatecon_header() {
		return createcon_header.getText();
	}


	public void getLastnameTF(String lastname) {
		 lastnameTF.sendKeys(lastname);
	}

	public void getOrgplusicon() {
		 orgplusicon.click();
	}

	public void getOrgsearchTf(String orgname) {
		orgsearchTf.sendKeys(orgname);
	}

	public void getOrgsearchBtn() {
		orgsearchBtn.click();
	}

	public void getOrgname() {
		 orgname.click();
	}

	public void getSaveBtn() {
		 saveBtn.click();
	}
	
	public WebElement getEnddateTF() {
		return enddateTF;
	}
	
	public WebElement getStartdateTF() {
		return startdateTF;
	}

	

}
