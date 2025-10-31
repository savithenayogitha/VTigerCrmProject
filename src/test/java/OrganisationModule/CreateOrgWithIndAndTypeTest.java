package OrganisationModule;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import BaseClassUtilities.BaseClass;
import GenericUtilities.ExcelFileUtility;
import GenericUtilities.JavaUtility;
import GenericUtilities.PropertyFileUtility;
import GenericUtilities.WebDriverUtility;
import VTigerPomPages.CreateOrganizationPomPage;
import VTigerPomPages.HomePomPage;
import VTigerPomPages.Loginpage;
import VTigerPomPages.OrganizationInfoPomPage;
import VTigerPomPages.OrganizationPomPage;

public class CreateOrgWithIndAndTypeTest extends BaseClass {
	@Test
	public void CreateOrgWithIndAndType() throws InterruptedException, IOException {
		//fetch the data from the property file
		//FileInputStream fis=new FileInputStream("./src/test/resources/VTigerCommonData.properties");	
		//create the obj for property file
		//Properties p=new Properties();
		//load the data 
		//p.load(fis);
		
	
		//Fetch data from excel
		//FileInputStream efis=new FileInputStream("./src/test/resources/VTigerTestData1.xlsx");
		//Workbook wb = WorkbookFactory.create(efis);
		//String orgname = wb.getSheet("organization").getRow(7).getCell(2).toString();
		//String industry= wb.getSheet("organization").getRow(7).getCell(3).toString();
		//String Type = wb.getSheet("organization").getRow(7).getCell(4).toString();
		
		//fetch random date and concatenate with name
		JavaUtility jutil=new JavaUtility();
		int randomint = jutil.fetchRandomNumber();
		
		ExcelFileUtility exl=new ExcelFileUtility();
		String orgname = exl.fetchDataFromExcelFile("organization",7,2) + randomint;
		String industry = exl.fetchDataFromExcelFile("organization",7,3).toString();
		String Type = exl.fetchDataFromExcelFile("organization",7,4).toString();
		
		//launch the browser
		
		WebDriverUtility wutil=new WebDriverUtility();
		
		
		//click on organization link
		HomePomPage home=new HomePomPage(driver);
		home.getOrganizationtab();
		
		//click on plus icon
		OrganizationPomPage org=new OrganizationPomPage(driver);
		org.getOrgplusicon();
		
		//Enter organization name and save it
		CreateOrganizationPomPage createorg=new CreateOrganizationPomPage(driver);
		createorg.getOrgnameTF(orgname);
		
		
		
		//Handle  Industry and Type DropDown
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
		String header =orginfo.getOrgInfo_header() ;
		if(header.contains(orgname)) {
			System.out.println("organization created");
		}
		else {
			System.out.println("organization is not created");
		}
		
		//verify ind name 
		String indus = orginfo.getVerifyIndustryDDTF();
		if(indus.contains(industry)) {
			System.out.println("organization with industry is created");
		}
		else {
			System.out.println("organization with indus is not created");
		}
		
		//verify org type
		String orgtype = orginfo.getVerifyTypeDDTF();
		if(orgtype.contains(Type)) {
			System.out.println("organization with type is created");
		}
		else {
			System.out.println("organization with type is not created");
		}
		
		//click on organizations tab
		home.getOrganizationtab();
		
		//Identify delete button and click on it
		driver.findElement(By.xpath("//a[text()='"+orgname+"']/../../descendant::a[text()='del']")).click();
		Thread.sleep(3000);
		//Handle the popup
		wutil.handleAlertPopupAndClick(driver);
		
		
		
		//close the excel
		exl.closeTheExcel();
		
		
	}

}
