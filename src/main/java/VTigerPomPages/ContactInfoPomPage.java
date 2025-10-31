package VTigerPomPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactInfoPomPage {
	//Declaration
	
	@FindBy(xpath = "//span[contains(text(),'Contact Information')]")
	private WebElement conInfo_header;
	
	@FindBy(id="dtlview_Last Name")
	private WebElement verifyLastnameTF;
	
	@FindBy(xpath = "//td[@id=\"mouseArea_Organization Name\"]/a")
	private WebElement verifyOrgnameTF;
	
	@FindBy(id="dtlview_Support Start Date")
	private WebElement verifyStartDateTF;
	
	@FindBy(id="dtlview_Support End Date")
	private WebElement verifyEndDateTF;

	//Initialization
	public ContactInfoPomPage(WebDriver driver) 
	 {
		PageFactory.initElements(driver,this);
	}
	
	//utilization

	public String getConInfo_header() {
		return conInfo_header.getText();
	}

	public String getVerifyLastnameTF() {
		return verifyLastnameTF.getText();
	}

	public String getVerifyOrgnameTF() {
		return verifyOrgnameTF.getText();
	}

	public String getVerifyStartDateTF() {
		return verifyStartDateTF.getText();
	}

	public String getVerifyEndDateTF() {
		return verifyEndDateTF.getText();
	}
	
	


}
