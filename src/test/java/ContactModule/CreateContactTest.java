package ContactModule;

import java.io.IOException;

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
import VTigerPomPages.HomePomPage;
import VTigerPomPages.Loginpage;

public class CreateContactTest extends BaseClass{
	@Test(groups = "smoke", retryAnalyzer = ListenersUtilities.RetryAnalyzer.class)
	public void CreateContact() throws InterruptedException, IOException {

		// fetch random date and concatenate with name
		JavaUtility jutil = new JavaUtility();
		int randomint = jutil.fetchRandomNumber();

		ExcelFileUtility exl = new ExcelFileUtility();
		String lastname = exl.fetchDataFromExcelFile("contact", 1, 2) + randomint;

		WebDriverUtility wutil = new WebDriverUtility();

		// click on contacts tab
		HomePomPage home = new HomePomPage(driver);
		SoftAssert soft = new SoftAssert();
		soft.assertEquals(home.getHome_header(), "Home");
		// Identify contact tab and click on it
		home.getContacttab();

		// Identify plus icon and click on it
		ContactPomPage con = new ContactPomPage(driver);
		con.getContactplusicon();
		Thread.sleep(3000);

		// Enter lastname and click on save
		CreateContactPomPage createcon = new CreateContactPomPage(driver);
		// Identify the lastname TF and pass value
		createcon.getLastnameTF(lastname);
		Thread.sleep(3000);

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
		Thread.sleep(3000);
		// Handle the popup
		wutil.handleAlertPopupAndClick(driver);

		// close the excel
		exl.closeTheExcel();
		soft.assertAll();

	}


	}


