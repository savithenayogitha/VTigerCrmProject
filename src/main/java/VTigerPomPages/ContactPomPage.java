package VTigerPomPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactPomPage {
	//Declaration
		@FindBy(linkText = "contacts")
		private WebElement contact_header;
		
		@FindBy(xpath = "//img[@title=\"Create Contact...\"]")
		private WebElement contactplusicon;
		
		
		//Initialization
		public  ContactPomPage(WebDriver driver) 
		 {
			PageFactory.initElements(driver,this);
		}
		
		//Utilization
		public String getContact_header() {
			return contact_header.getText();
		}


		public void getContactplusicon() {
			 contactplusicon.click();
		}
		
		

}
