package OrganisationModule;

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
import VTigerPomPages.CreateOrganizationPomPage;
import VTigerPomPages.HomePomPage;

import VTigerPomPages.OrganizationInfoPomPage;
import VTigerPomPages.OrganizationPomPage;

@Listeners(ListenersUtilities.Listeners.class)
public class OrganizationModuleTest extends BaseClass {
	@Test(groups="smoke",retryAnalyzer = ListenersUtilities.RetryAnalyzer.class)
	public void CreateOrganization() throws InterruptedException, IOException {
		
		
		//fetch random date and concatenate with name
		UtilityObject.getTest().log(Status.INFO, "fetch random date and concatenate with name");
		JavaUtility jutil=new JavaUtility();
		int randomint = jutil.fetchRandomNumber();

		//fetch data from excel
		UtilityObject.getTest().log(Status.INFO, "fetch data from excel");
		ExcelFileUtility exl=new ExcelFileUtility();
		String orgname = exl.fetchDataFromExcelFile("organization",1,2)+randomint;
			
		WebDriverUtility wutil=new WebDriverUtility();
				
		//click on organization tab Validate home page using soft Assert
		HomePomPage home=new HomePomPage(driver);
		SoftAssert soft = new SoftAssert();
		soft.assertEquals(home.getHome_header(), "Home");
		home.getOrganizationtab();
		UtilityObject.getTest().log(Status.PASS, "Validated Home Page using Soft Assert");
		
		//click on plus icon
		UtilityObject.getTest().log(Status.INFO, "click on organization plus icon");
		OrganizationPomPage org=new OrganizationPomPage(driver);
		org.getOrgplusicon();
		
		//Enter organization name and save it
		UtilityObject.getTest().log(Status.INFO, "Enter Org Name and save it");
		CreateOrganizationPomPage createorg=new CreateOrganizationPomPage(driver);
		createorg.getOrgnameTF(orgname);
		createorg.getSaveBtn();
		
		//verify the created organization
		OrganizationInfoPomPage orginfo=new OrganizationInfoPomPage(driver);
		String header = orginfo.getVerifyOrgnameTF();
		Assert.assertEquals(header, orgname);
		UtilityObject.getTest().log(Status.PASS, "Validated Organization name using Hard Assert");
		
		
		//Click on Organization Tab
		UtilityObject.getTest().log(Status.INFO, "click on organization tab");
		home.getOrganizationtab();
		
		//Identify delete button and click on it
		UtilityObject.getTest().log(Status.INFO, "Delete Organization name");
		driver.findElement(By.xpath("//a[text()='"+orgname+"']/../../descendant::a[text()='del']")).click();
		Thread.sleep(3000);
		
		//Handle the popup
		UtilityObject.getTest().log(Status.INFO, "Handle Alert Popup ");
		wutil.handleAlertPopupAndClick(driver);
		
		
		//close the excel
		UtilityObject.getTest().log(Status.INFO, "Close The Excel");
		exl.closeTheExcel();
		soft.assertAll();
	}
	
	@Test(groups="regression")
	public void CreateOrgWithIndAndType() throws InterruptedException, IOException {
		
		
		//fetch random date and concatenate with name
		UtilityObject.getTest().log(Status.INFO, "fetch random date and concatenate with name");
		JavaUtility jutil=new JavaUtility();
		int randomint = jutil.fetchRandomNumber();
		
		//fetch data from excel
		UtilityObject.getTest().log(Status.INFO, "fetch data from excel");
		ExcelFileUtility exl=new ExcelFileUtility();
		String orgname = exl.fetchDataFromExcelFile("organization",7,2)+randomint;
		String industry = exl.fetchDataFromExcelFile("organization",7,3).toString();
		String Type = exl.fetchDataFromExcelFile("organization",7,4).toString();
		
		//launch the browser
		WebDriverUtility wutil=new WebDriverUtility();
		
		//click on organization tab Validate Homepage Using Soft Assert
		HomePomPage home=new HomePomPage(driver);
		SoftAssert soft = new SoftAssert();
		soft.assertEquals(home.getHome_header(), "Home");
		home.getOrganizationtab();
		UtilityObject.getTest().log(Status.PASS, "Validated Homepage using Soft Assert");
		
		//click on plus icon
		UtilityObject.getTest().log(Status.INFO, "click on organization Plus Icon");
		OrganizationPomPage org=new OrganizationPomPage(driver);
		org.getOrgplusicon();
		
		//Enter organization name and save it
		UtilityObject.getTest().log(Status.INFO, "Enter Organization name and save it");
		CreateOrganizationPomPage createorg=new CreateOrganizationPomPage(driver);
		createorg.getOrgnameTF(orgname);
		
		//Handle  Industry and Type DropDown
		UtilityObject.getTest().log(Status.INFO, "Handle Industry and Type Dropdown");
		WebElement ind = createorg.getIndustrydropdown();
		wutil.selectDropdownByValue(ind, industry);
		//Select s=new Select(ind);
		//s.selectByValue(industry);
		WebElement type = createorg.getTypedropdown();
		wutil.selectDropdownByValue(type, Type);
		//Select ts=new Select(type);
		//ts.selectByValue(Type);
		
		createorg.getSaveBtn();
		
		//verify the created organization
		OrganizationInfoPomPage orginfo=new OrganizationInfoPomPage(driver);
		String header =orginfo.getVerifyOrgnameTF();
		Assert.assertEquals(header, orgname);
		UtilityObject.getTest().log(Status.PASS, "Validate org name using Hard Assert");
		
		
		//verify ind name 
		String indus = orginfo.getVerifyIndustryDDTF();
		Assert.assertEquals(indus, industry);
		UtilityObject.getTest().log(Status.PASS, "Validate Industry Dropdown using Hard Assert");
		
		//verify org type
		String orgtype = orginfo.getVerifyTypeDDTF();
		Assert.assertEquals(orgtype, Type);
		UtilityObject.getTest().log(Status.PASS, "Validate Type Dropdown using Hard Assert");
		
		//click on organizations tab
		UtilityObject.getTest().log(Status.INFO, "click on organization tab");
		home.getOrganizationtab();
		
		//Identify delete button and click on it
		UtilityObject.getTest().log(Status.INFO, "Delete organization name");
		driver.findElement(By.xpath("//a[text()='"+orgname+"']/../../descendant::a[text()='del']")).click();
		Thread.sleep(3000);
		
		//Handle the popup
		UtilityObject.getTest().log(Status.INFO, "Handle Alert Popup");
		wutil.handleAlertPopupAndClick(driver);
		
		//close the excel
		UtilityObject.getTest().log(Status.INFO, "Close Excel");
		exl.closeTheExcel();
		soft.assertAll();
	}
	@Test(groups="regression",retryAnalyzer = ListenersUtilities.RetryAnalyzer.class)
	public void CreateOrgWithPhNo() throws InterruptedException, IOException {
	
		
		//fetch random date and concatenate with name
		UtilityObject.getTest().log(Status.INFO, "fetch random date and concatenate with name");
		JavaUtility jutil=new JavaUtility();
		int randomint = jutil.fetchRandomNumber();
		
		//Fetch data from excel
		UtilityObject.getTest().log(Status.INFO, "fetch data from excel");
		ExcelFileUtility exl=new ExcelFileUtility();
		String orgname = exl.fetchDataFromExcelFile("organization",4,2).toString();
		String phn = exl.fetchDataFromExcelFile("organization",4,3).toString();
		
		//launch the browser
		WebDriverUtility wutil=new WebDriverUtility();

		//Click on Organization tab Validate home page using Soft Assert
		HomePomPage home=new HomePomPage(driver);
		SoftAssert soft = new SoftAssert();
		soft.assertEquals(home.getHome_header(), "Home");
		home.getOrganizationtab();
		UtilityObject.getTest().log(Status.PASS, "Validated Homepage using Soft Assert");	
		
		//click on plus icon
		UtilityObject.getTest().log(Status.INFO, "click on organization plus icon");
		OrganizationPomPage org=new OrganizationPomPage(driver);
		org.getOrgplusicon();
		
		//Enter organization name and save it
		UtilityObject.getTest().log(Status.INFO, "Enter Organization name and save it");
		CreateOrganizationPomPage createorg=new CreateOrganizationPomPage(driver);
		createorg.getOrgnameTF(orgname);
		createorg.getPhnoTF(phn);
		createorg.getSaveBtn();
		
		
		//verify the created organization
		OrganizationInfoPomPage orginfo=new OrganizationInfoPomPage(driver);
		String header = orginfo.getVerifyOrgnameTF();
		Assert.assertEquals(header, orgname);
		UtilityObject.getTest().log(Status.PASS, "Validated Organization name using Hard Assert");
		
		//verify the created organization with phno
		String phnotf = orginfo.getVerifyphnoTF();
		Assert.assertEquals(phnotf, phn);
		UtilityObject.getTest().log(Status.PASS, "Validated phone number using Hard Assert");
		
		
		//click on organizations tab
		UtilityObject.getTest().log(Status.INFO, "click on organization tab");
		home.getOrganizationtab();
		
		//Identify delete button and click on it
		UtilityObject.getTest().log(Status.INFO, "Delete Organization Name");
		driver.findElement(By.xpath("//a[text()='"+orgname+"']/../../descendant::a[text()='del']")).click();
		Thread.sleep(3000);
		
		//Handle the popup
		UtilityObject.getTest().log(Status.INFO, "Handle Alert Popup");
		wutil.handleAlertPopupAndClick(driver);
		
		//close the excel
		UtilityObject.getTest().log(Status.INFO, "close Excel");
		exl.closeTheExcel();
		soft.assertAll();
		
	}


}
