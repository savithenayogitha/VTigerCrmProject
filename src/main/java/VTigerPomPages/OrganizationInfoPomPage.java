package VTigerPomPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationInfoPomPage {
	// Declaration
	@FindBy(xpath = "//span[@class=\"dvHeaderText\"]")
	private WebElement orgInfo_header;

	@FindBy(id = "dtlview_Organization Name")
	private WebElement verifyOrgnameTF;

	@FindBy(id = "dtlview_Phone")
	private WebElement verifyphnoTF;

	@FindBy(id = "dtlview_Industry")
	private WebElement verifyIndustryDDTF;

	@FindBy(id = "dtlview_Type")
	private WebElement verifyTypeDDTF;

	// Initialization
	public OrganizationInfoPomPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	// Utilization
	public String getOrgInfo_header() {
		return orgInfo_header.getText();
	}

	public String getVerifyOrgnameTF() {
		return verifyOrgnameTF.getText();
	}

	public String getVerifyphnoTF() {
		return verifyphnoTF.getText();
	}

	public String getVerifyIndustryDDTF() {
		return verifyIndustryDDTF.getText();
	}

	public String getVerifyTypeDDTF() {
		return verifyTypeDDTF.getText();
	}

}
