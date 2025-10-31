package ContactModule;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.Status;

import BaseClassUtilities.BaseClass;
import GenericUtilities.ExcelFileUtility;
import GenericUtilities.JavaUtility;
import GenericUtilities.WebDriverUtility;
import ListenersUtilities.UtilityObject;
import VTigerPomPages.ContactInfoPomPage;
import VTigerPomPages.ContactPomPage;
import VTigerPomPages.CreateContactPomPage;
import VTigerPomPages.CreateOrganizationPomPage;
import VTigerPomPages.HomePomPage;
import VTigerPomPages.OrganizationInfoPomPage;
import VTigerPomPages.OrganizationPomPage;

@Listeners(ListenersUtilities.Listeners.class)
public class ContactModuleTest extends BaseClass {
	@Test(groups = "smoke", retryAnalyzer = ListenersUtilities.RetryAnalyzer.class)
	public void CreateContact() throws InterruptedException, IOException {

		// fetch random date and concatenate with name
		UtilityObject.getTest().log(Status.INFO, "fetch random date and concatenate with name");
		JavaUtility jutil = new JavaUtility();
		int randomint = jutil.fetchRandomNumber();
		//Fetch data from excel
		UtilityObject.getTest().log(Status.INFO, "Fetch data from excel");
		ExcelFileUtility exl = new ExcelFileUtility();
		String lastname = exl.fetchDataFromExcelFile("contact", 1, 2) + randomint;

		WebDriverUtility wutil = new WebDriverUtility();

		
		//click on contacts tab Validate Homepage using softAssert
		HomePomPage home = new HomePomPage(driver);
		SoftAssert soft = new SoftAssert();
		soft.assertEquals(home.getHome_header(), "Home");
		UtilityObject.getTest().log(Status.PASS, "Validate homepage using softassert");
		home.getContacttab();

		// Identify plus icon and click on it
		UtilityObject.getTest().log(Status.INFO, "Click on plus Icon");
		ContactPomPage con = new ContactPomPage(driver);
		con.getContactplusicon();
		Thread.sleep(3000);

		// Enter lastname and click on save
		UtilityObject.getTest().log(Status.INFO, "Enter lastname and save it");
		CreateContactPomPage createcon = new CreateContactPomPage(driver);
		createcon.getLastnameTF(lastname);
		Thread.sleep(3000);
		createcon.getSaveBtn();
		
		// Verify the created contact using HardAssert
		ContactInfoPomPage coninfo = new ContactInfoPomPage(driver);
		String verifylastname = coninfo.getVerifyLastnameTF();
		Assert.assertEquals(verifylastname, lastname,"Contact name verification failed");
		UtilityObject.getTest().log(Status.PASS, "Validated contact name using HardAssert");
		
		// Click on contact tab
		UtilityObject.getTest().log(Status.INFO, "Click on contact tab");
		home.getContacttab();

		// Identify delete button and click on it
		UtilityObject.getTest().log(Status.INFO, "Delete the contact");
		driver.findElement(By.xpath("//a[text()='" + lastname + "']/../../descendant::a[text()='del']")).click();
		Thread.sleep(3000);
		
		// Handle the popup
		UtilityObject.getTest().log(Status.INFO, "Handle Alert popup");
		wutil.handleAlertPopupAndClick(driver);

		// close the excel
		UtilityObject.getTest().log(Status.INFO, "Closed Excel");
		exl.closeTheExcel();
		soft.assertAll();

	}

	@Test(groups = "regression")
	public void CreateContactWithOrg() throws InterruptedException, IOException {

		// fetch random date and concatenate with name
		UtilityObject.getTest().log(Status.INFO, "fetch random date and concatenate with name");
		JavaUtility jutil = new JavaUtility();
		int randomint = jutil.fetchRandomNumber();

		//Fetch data from excel
		UtilityObject.getTest().log(Status.INFO, "fetch data from excel");
		ExcelFileUtility exl = new ExcelFileUtility();
		String lastname = exl.fetchDataFromExcelFile("contact", 7, 3) + randomint;
		String orgname = exl.fetchDataFromExcelFile("contact", 7, 2) + randomint;

		WebDriverUtility wutil = new WebDriverUtility();
		
		//click on organization link validate Homepage by using SoftAssert
		HomePomPage home = new HomePomPage(driver);
		SoftAssert soft = new SoftAssert();
		soft.assertEquals(home.getHome_header(), "Home");
		home.getOrganizationtab();
		UtilityObject.getTest().log(Status.PASS, "Validate homepage using softassert");
		
		// click on plus icon
		UtilityObject.getTest().log(Status.INFO, "Click on plus Icon");
		OrganizationPomPage org = new OrganizationPomPage(driver);
		org.getOrgplusicon();

		// Enter organization name and save it
		UtilityObject.getTest().log(Status.INFO, "Enter org name and save it");
		CreateOrganizationPomPage createorg = new CreateOrganizationPomPage(driver);
		createorg.getOrgnameTF(orgname);
		createorg.getSaveBtn();

		// verify the created organization by using Hard Assert
		OrganizationInfoPomPage orginfo = new OrganizationInfoPomPage(driver);
		String header = orginfo.getVerifyOrgnameTF();
		Assert.assertEquals(header, orgname);
		UtilityObject.getTest().log(Status.PASS, "validated Organization name using Hard Assert");
		
		// Identify contact tab and click on it
		UtilityObject.getTest().log(Status.INFO, "Click on contact tab");
		home.getContacttab();

		// Identify plus icon and click on it
		UtilityObject.getTest().log(Status.INFO, "Click on plus Icon");
		ContactPomPage con = new ContactPomPage(driver);
		con.getContactplusicon();

		// Enter lastname and click on save
		UtilityObject.getTest().log(Status.INFO, "Enter lastname and click on save");
		CreateContactPomPage createcon = new CreateContactPomPage(driver);
		createcon.getLastnameTF(lastname);
		Thread.sleep(3000);

		//Fetching to parent window
		UtilityObject.getTest().log(Status.INFO, "Fetch parent window");
		String pwid = wutil.fetchParentWindowId(driver);
		
		//Click on org plus icon
		UtilityObject.getTest().log(Status.INFO, "Click on plus Icon");
		//createcon.getOrgplusicon();
		driver.findElement(By.xpath("//img[contains(@onclick,'module=Accounts&action')]")).click();

		// Switch to child window based on url and stop the driver control
		UtilityObject.getTest().log(Status.INFO, "Switch to child window");
		wutil.switchWindowUsingUrl(driver, "module=Account&action");

		// Identify orgname and click on it where child window will close
		createcon.getOrgsearchTf(orgname);
		// driver.findElement(By.id("search_txt")).sendKeys(orgname);
		Thread.sleep(3000);
		createcon.getOrgsearchBtn();
		// driver.findElement(By.name("search")).click();
		driver.findElement(By.linkText(orgname)).click();
		Thread.sleep(3000);

		// driver.switchTo().window(pwid);
		UtilityObject.getTest().log(Status.INFO, "Switching back to parent window");
		wutil.switchToParentWindows(driver, pwid);

		// Identify save button and click on it
		UtilityObject.getTest().log(Status.INFO, "Click save btn");
		createcon.getSaveBtn();

		// Verify the created contact using Hard Assert
		ContactInfoPomPage coninfo = new ContactInfoPomPage(driver);
		String verifylastname = coninfo.getVerifyLastnameTF();
		Assert.assertEquals(verifylastname, lastname);
		UtilityObject.getTest().log(Status.PASS, "validated contact name using Hard Assert");
		

		// Click on contact tab
		UtilityObject.getTest().log(Status.INFO, "Click on contact tab");
		home.getContacttab();

		// Identify delete button and click on it
		UtilityObject.getTest().log(Status.INFO, "Delete contact");
		driver.findElement(By.xpath("//a[text()='" + lastname + "']/../../descendant::a[text()='del']")).click();

		// Handle the popup
		// driver.switchTo().alert().accept();
		Thread.sleep(3000);
		UtilityObject.getTest().log(Status.INFO, "Handle Alert popup");
		wutil.handleAlertPopupAndClick(driver);

		// click on organizations tab
		UtilityObject.getTest().log(Status.INFO, "Click on org tab");
		home.getOrganizationtab();

		// Identify delete button and click on it
		UtilityObject.getTest().log(Status.INFO, "Delete organization");
		driver.findElement(By.xpath("//a[text()='" + orgname + "']/../../descendant::a[text()='del']")).click();
		Thread.sleep(3000);
		
		// Handle the popup
		UtilityObject.getTest().log(Status.INFO, "Handle Alert popup");
		wutil.handleAlertPopupAndClick(driver);

		// close the excel
		UtilityObject.getTest().log(Status.INFO, "close excel");
		exl.closeTheExcel();
		soft.assertAll();

	}

	@Test(groups = "regression")
	public void ContactWithSupportDate() throws InterruptedException, IOException {

		// fetch random date and concatenate with name
		UtilityObject.getTest().log(Status.INFO, "fetch random date and concatenate with name");
		JavaUtility jutil = new JavaUtility();
		int randomint = jutil.fetchRandomNumber();
		
		//Fetch data from excel
		UtilityObject.getTest().log(Status.INFO, "fetch data from excel");
		ExcelFileUtility exl = new ExcelFileUtility();
		String lastname = exl.fetchDataFromExcelFile("contact", 4, 2) + randomint;

		WebDriverUtility wutil = new WebDriverUtility();

		
		
		//click on contacts tab Validate homepage using SoftAssert
		HomePomPage home = new HomePomPage(driver);
		SoftAssert soft = new SoftAssert();
		soft.assertEquals(home.getHome_header(), "Home");
		UtilityObject.getTest().log(Status.PASS, "Validate homepage using softassert");
		
		// Identify contact tab and click on it
		UtilityObject.getTest().log(Status.INFO, "Click on contact tab");
		home.getContacttab();

		// Identify plus icon and click on it
		UtilityObject.getTest().log(Status.INFO, "Click on contact plus icon");
		ContactPomPage con = new ContactPomPage(driver);
		con.getContactplusicon();

		// Enter lastname and click on save
		UtilityObject.getTest().log(Status.INFO, "Enter Lastname and click on save");
		CreateContactPomPage createcon = new CreateContactPomPage(driver);
		createcon.getLastnameTF(lastname);
		Thread.sleep(3000);

		String startdate = jutil.fetchCurrentDate();
		System.out.println(startdate);

		// identify support start date
		UtilityObject.getTest().log(Status.INFO, "Enter Support Start Date");

		WebElement startdatetf = createcon.getStartdateTF();
		startdatetf.clear();
		startdatetf.sendKeys(startdate);
		// System.out.println(startdate);

		String enddate = jutil.fetchDateAfterGivenDays(30);
		System.out.println(enddate);

		// identify support end date
		UtilityObject.getTest().log(Status.INFO, "Enter Support End Date");

		WebElement enddatetf = createcon.getEnddateTF();
		enddatetf.clear();
		enddatetf.sendKeys(enddate);

		// identify save button and click on it
		UtilityObject.getTest().log(Status.INFO, "Click on Save btn");
		createcon.getSaveBtn();

		// verify the create contact by using Hard Assert
		ContactInfoPomPage coninfo = new ContactInfoPomPage(driver);
		String Verifylastname = coninfo.getVerifyLastnameTF();
		Assert.assertEquals(Verifylastname, lastname);
		UtilityObject.getTest().log(Status.PASS, "Validate contact name using Hard Assert");


		Thread.sleep(3000);

		// verify support start date using Hard assert
		String verstdate = coninfo.getVerifyStartDateTF();
		Assert.assertEquals(verstdate, startdate);
		UtilityObject.getTest().log(Status.PASS, "Validate Support start Date using Hard Assert");

		// verify support end date using Hard Assert
		String verenddate = coninfo.getVerifyEndDateTF();
		Assert.assertEquals(verenddate, enddate);
		UtilityObject.getTest().log(Status.PASS, "Validate Support end date using Hard Assert");

		// Click on contact tab
		UtilityObject.getTest().log(Status.INFO, "click on contact tab");
		home.getContacttab();
		// Identify delete button and click on it
		UtilityObject.getTest().log(Status.INFO, "Delete contact");
		driver.findElement(By.xpath("//a[text()='" + lastname + "']/../../descendant::a[text()='del']")).click();
		Thread.sleep(3000);
		// handle the popup
		UtilityObject.getTest().log(Status.INFO, "Handle Alert Popup");
		wutil.handleAlertPopupAndClick(driver);
		
		// close the excel
		UtilityObject.getTest().log(Status.INFO, "Close Excel");
		exl.closeTheExcel();
		soft.assertAll();

	}
}
