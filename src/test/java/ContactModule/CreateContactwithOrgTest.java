package ContactModule;


import java.io.IOException;
import java.time.Duration;

import java.util.Set;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import BaseClassUtilities.BaseClass;
import GenericUtilities.ExcelFileUtility;
import GenericUtilities.JavaUtility;
import GenericUtilities.PropertyFileUtility;
import GenericUtilities.WebDriverUtility;
import VTigerPomPages.ContactInfoPomPage;
import VTigerPomPages.ContactPomPage;
import VTigerPomPages.CreateContactPomPage;
import VTigerPomPages.CreateOrganizationPomPage;
import VTigerPomPages.HomePomPage;
import VTigerPomPages.Loginpage;
import VTigerPomPages.OrganizationInfoPomPage;
import VTigerPomPages.OrganizationPomPage;

public class CreateContactwithOrgTest extends BaseClass{
	@Test(groups = "regression")
	public void CreateContactWithOrg() throws InterruptedException, IOException {

		// fetch random date and concatenate with name
		
		JavaUtility jutil = new JavaUtility();
		int randomint = jutil.fetchRandomNumber();

		ExcelFileUtility exl = new ExcelFileUtility();
		String lastname = exl.fetchDataFromExcelFile("contact", 7, 3) + randomint;
		String orgname = exl.fetchDataFromExcelFile("contact", 7, 2) + randomint;

		WebDriverUtility wutil = new WebDriverUtility();

		// click on organization link
		HomePomPage home = new HomePomPage(driver);
		SoftAssert soft = new SoftAssert();
		soft.assertEquals(home.getHome_header(), "Home");

		home.getOrganizationtab();

		// click on plus icon
		OrganizationPomPage org = new OrganizationPomPage(driver);
		org.getOrgplusicon();

		// Enter organization name and save it
		CreateOrganizationPomPage createorg = new CreateOrganizationPomPage(driver);
		createorg.getOrgnameTF(orgname);
		createorg.getSaveBtn();

		// verify the created organization
		OrganizationInfoPomPage orginfo = new OrganizationInfoPomPage(driver);
		String header = orginfo.getVerifyOrgnameTF();
		Assert.assertEquals(header, orgname);
		// if(header.contains(orgname)) {
		// System.out.println("organization created");
		// }
		// else {
		// System.out.println("organization is not created");
		// }

		// click on contacts tab
		//home.getContacttab();
		// Identify contact tab and click on it
		home.getContacttab();

		// Identify plus icon and click on it
		ContactPomPage con = new ContactPomPage(driver);
		con.getContactplusicon();

		// Enter lastname and click on save
		CreateContactPomPage createcon = new CreateContactPomPage(driver);
		// Identify the lastname TF and pass value
		createcon.getLastnameTF(lastname);
		Thread.sleep(3000);

		// parent window
		String pwid = wutil.fetchParentWindowId(driver);
		driver.findElement(By.xpath("//img[contains(@onclick,'module=Accounts&action')]")).click();

		// Switch to child window based on url and stop the driver control
		wutil.switchWindowUsingUrl(driver, "module=Account&action");

		// Identify orgname and click on it where child window will close
		createcon.getOrgsearchTf(orgname);
		// driver.findElement(By.id("search_txt")).sendKeys(orgname);
		Thread.sleep(3000);
		createcon.getOrgsearchBtn();
		// driver.findElement(By.name("search")).click();
		Thread.sleep(3000);
		driver.findElement(By.linkText(orgname)).click();
		Thread.sleep(3000);

		// driver.switchTo().window(pwid);
		wutil.switchToParentWindows(driver, pwid);

		// Identify save button and click on it
		createcon.getSaveBtn();

		// Verify the created contact
		ContactInfoPomPage coninfo = new ContactInfoPomPage(driver);
		String verifylastname = coninfo.getVerifyLastnameTF();
		Assert.assertEquals(verifylastname, lastname);
		// if(verifylastname.contains(lastname)) {
		// System.out.println("contact created");
		// }
		// else {
		// System.out.println("contact is not created");
		// }

		// Click on contact tab
		home.getContacttab();

		// Identify delete button and click on it
		driver.findElement(By.xpath("//a[text()='" + lastname + "']/../../descendant::a[text()='del']")).click();

		// Handle the popup
		// driver.switchTo().alert().accept();
		Thread.sleep(3000);
		wutil.handleAlertPopupAndClick(driver);

		// click on organizations tab
		home.getOrganizationtab();

		// Identify delete button and click on it
		driver.findElement(By.xpath("//a[text()='" + orgname + "']/../../descendant::a[text()='del']")).click();
		Thread.sleep(3000);
		// Handle the popup
		wutil.handleAlertPopupAndClick(driver);

		// close the excel
		exl.closeTheExcel();
		soft.assertAll();

	}
}
