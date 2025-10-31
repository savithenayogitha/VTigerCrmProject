package VTigerPomPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationPomPage {
	       //Declaration
			@FindBy(linkText = "Organizations")
			private WebElement org_header;
			
			@FindBy(xpath = "//img[@title=\"Create Organization...\"]")
			private WebElement orgplusicon;
			
			
			//Initialization
			public  OrganizationPomPage(WebDriver driver) 
			 {
				PageFactory.initElements(driver,this);
			}
			
			//Utilization
			public String getOrg_header() {
				return org_header.getText();
			}


			public void getOrgplusicon() {
				 orgplusicon.click();
			}
			


}
