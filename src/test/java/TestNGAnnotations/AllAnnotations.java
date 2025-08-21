package TestNGAnnotations;

	import org.testng.annotations.*;

	public class AllAnnotations {

	    @BeforeSuite
	    public void setupSuite() {
	        System.out.println("Setup system properties for browser");
	    }

	    @BeforeTest
	    public void launchBrowser() {
	        System.out.println("Launching browser");
	    }

	    @BeforeClass
	    public void login() {
	        System.out.println("Login to application");
	    }

	    @BeforeMethod
	    public void enterURL() {
	        System.out.println("Entering URL");
	    }

	    @Test
	    public void googleTitleTest() {
	        System.out.println("Google Title Test");
	    }

	    @Test
	    public void searchTest() {
	        System.out.println("Search Test");
	    }

	    @AfterMethod
	    public void logout() {
	        System.out.println("Logout from app");
	    }

	    @AfterClass
	    public void closeBrowser() {
	        System.out.println("Close browser");
	    }

	    @AfterTest
	    public void deleteCookies() {
	        System.out.println("Delete all cookies");
	    }

	    @AfterSuite
	    public void generateReport() {
	        System.out.println("Generate test report");
	    }
	}


