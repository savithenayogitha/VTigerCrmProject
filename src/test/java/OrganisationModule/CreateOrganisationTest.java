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

public class CreateOrganisationTest extends BaseClass {
	@Test
	public void CreateOrganization() throws InterruptedException, IOException {
		//fetch the data from the property file
		//FileInputStream fis=new FileInputStream("./src/test/resources/VTigerCommonData.properties");
		//create the obj for property file
		//Properties p=new Properties();	
		//load the data 
		//p.load(fis);
		
		
		
		//Fetch data from excel
		//FileInputStream efis=new FileInputStream("./src/test/resources/VTigerTestData1.xlsx");
		//Workbook wb = WorkbookFactory.create(efis);
		//String orgname = wb.getSheet("organization").getRow(1).getCell(2).toString();
		
		//fetch random date and concatenate with name
		JavaUtility jutil=new JavaUtility();
		int randomint = jutil.fetchRandomNumber();

		
		ExcelFileUtility exl=new ExcelFileUtility();
		String orgname = exl.fetchDataFromExcelFile("organization",1,2).toString();
		
		//launch the browser
		//WebDriver driver=null;
		//if(browser.equals("chrome")) {
		//	driver=new ChromeDriver();
		//}
		//else if(browser.equals("edge")) {
		//    driver=new EdgeDriver();
		//}
		//else if(browser.equals("firefox")) {
		//	driver=new FirefoxDriver();
		//}
		//else {
		//	driver=new ChromeDriver();
		//}
		
		WebDriverUtility wutil=new WebDriverUtility();
		//wutil.launchTheBrowser(browser);
		//WebDriver driver=wutil.driver;

		
		//maximize the window
		//wutil.maximizeTheWindow();
		//implicit wait
		//wutil.waitForAnElementToLoad(timeouts);
		//Navigate to an application
		//wutil.navigateToAppln(url);
		
		
		
		
		//click on organization link
		HomePomPage home=new HomePomPage(driver);
		home.getOrganizationtab();
		
		//click on plus icon
		OrganizationPomPage org=new OrganizationPomPage(driver);
		org.getOrgplusicon();
		
		//Enter organization name and save it
		CreateOrganizationPomPage createorg=new CreateOrganizationPomPage(driver);
		createorg.getOrgnameTF(orgname);
		createorg.getSaveBtn();
		
		//verify the created organization
		OrganizationInfoPomPage orginfo=new OrganizationInfoPomPage(driver);
		String header = orginfo.getOrgInfo_header();
		if(header.contains(orgname)) {
			System.out.println("organization created");
		}
		else {
			System.out.println("organization is not created");
		}
		
		//click on organizations tab
		home.getOrganizationtab();
		
		//Identify delete button and click on it
		driver.findElement(By.xpath("//a[text()='"+orgname+"']/../../descendant::a[text()='del']")).click();
		Thread.sleep(3000);
		//Handle the popup
		//driver.switchTo().alert().accept();
		wutil.handleAlertPopupAndClick(driver);
		
		
		
		//close the excel
		exl.closeTheExcel();
		
		
	}

}
