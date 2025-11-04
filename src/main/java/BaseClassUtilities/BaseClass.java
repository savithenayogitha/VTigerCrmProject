package BaseClassUtilities;

import java.io.IOException;
import java.sql.SQLException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import com.aventstack.extentreports.Status;

import GenericUtilities.DataBaseUtility;
import GenericUtilities.PropertyFileUtility;
import GenericUtilities.WebDriverUtility;
import ListenersUtilities.UtilityObject;
import VTigerPomPages.HomePomPage;
import VTigerPomPages.Loginpage;

public class BaseClass {
	public WebDriver driver = null;
	public static WebDriver sdriver;
	public PropertyFileUtility p = new PropertyFileUtility();
	public WebDriverUtility wutil = new WebDriverUtility();
	public DataBaseUtility dbutil = new DataBaseUtility();

	@BeforeSuite
	public void ConnectToDB() throws SQLException {
		Reporter.log("Connected to database",true);
		//UtilityObject.getTest().log(Status.INFO, "Connected to Database");
		dbutil.connectToDatabase();
	}

	@BeforeTest
	public void conPrallelExe() {
		Reporter.log("Configuration of parallel exe");
		//UtilityObject.getTest().log(Status.INFO, "Configuration of parallel exe");
	}
	@Parameters("browser")
	@BeforeClass
	public void LaunchTheBrowser() throws IOException {
		Reporter.log("Launching the browser",true);
		//UtilityObject.getTest().log(Status.INFO, "Launching the browser");
		String browser = p.fetchDataFromPropertyFile("browser");
		// launch the browser
		if (browser.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (browser.equals("edge")) {
			driver = new EdgeDriver();
		} else if (browser.equals("firefox")) {
			driver = new FirefoxDriver();
		} else {
			driver = new ChromeDriver();
		}
		sdriver = driver;
		UtilityObject.setDriver(driver);
	}

	@BeforeMethod
	public void login() throws Exception {
		Reporter.log("Login to the application", true);
		//UtilityObject.getTest().log(Status.INFO, "Login to the application");
		
		String url = System.getProperty("url",p.fetchDataFromPropertyFile("url"));
		String username = System.getProperty("username",p.fetchDataFromPropertyFile("username"));
		String password = System.getProperty("password",p.fetchDataFromPropertyFile("password"));
		String timeouts = System.getProperty("timeouts",p.fetchDataFromPropertyFile("timeouts"));
		wutil.waitForAnElementToLoad(driver, timeouts);
		wutil.maximizeTheWindow(driver);
		wutil.NavigateAppUsingTo(driver, url);
		Loginpage l = new Loginpage(driver);
		l.login(username, password);
	}

	@AfterMethod
	public void logout() {
		Reporter.log("Logout from the application", true);
		UtilityObject.getTest().log(Status.INFO, "Logout from the application");
		HomePomPage home = new HomePomPage(driver);
		wutil.mouseOverUsingActons(driver, home.getAdmin());
		home.getSignoutbtn().click();
	}

	@AfterClass
	public void closeTheBrowser() {
		Reporter.log("Closing the browser", true);
		UtilityObject.getTest().log(Status.INFO, "Closing the browser");
		wutil.closeTheBrowser(driver);
	}

	@AfterTest
	public void closePrallelExecution() {
		Reporter.log("close parallel Execution");
		UtilityObject.getTest().log(Status.INFO, "Close parallel Execution");
	}

	@AfterSuite
	public void DisconnectWithTheDB() throws SQLException {
		Reporter.log("Closed DataBase Connection");
		UtilityObject.getTest().log(Status.INFO, "Closed DataBase Connection");
		dbutil.closeDBConnection();
	}

}
