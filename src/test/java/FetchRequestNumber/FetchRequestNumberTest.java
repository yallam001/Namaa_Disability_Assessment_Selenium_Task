package FetchRequestNumber;

import Pages.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import static Pages.IndividualRequestsPage.getRequestNumber;

public class FetchRequestNumberTest {
    private WebDriver browser;
    private IndividualLoginPage individualLoginPage;
    private IndividualLandingPage individualLandingPage;
    private IndividualSocialRecordPage individualSocialRecordPage;
    private IndividualRequestsPage individualRequestsPage;
    private EntityLoginPage entityLoginPage;
    private EntityLandingPage entityLandingPage;
    private EntityRequestPage entityRequestPage;
    static String RequestNumber;


    @BeforeClass
    public void beforeClass() {

    }

    @AfterClass
    public void afterClass() {

    }

    @BeforeMethod
    public void setUp() {
        browser = new ChromeDriver();
        individualLoginPage = new IndividualLoginPage(browser);
        individualLandingPage = new IndividualLandingPage(browser);
        individualSocialRecordPage = new IndividualSocialRecordPage(browser);
        individualRequestsPage = new IndividualRequestsPage(browser);
        entityLoginPage = new EntityLoginPage(browser);
        entityLandingPage = new EntityLandingPage(browser);
        entityRequestPage = new EntityRequestPage(browser);
    }

    @AfterMethod
    public void tearDown() {
        browser.quit();
    }

    @Test(alwaysRun = true)
    public void testFetchRequestNumber() throws InterruptedException {
        Assert.assertTrue(individualLoginPage.initializeBrowser());
        individualLoginPage.LoginAsIndividual("1000000008");
        Assert.assertTrue(individualLandingPage.GetLandingPageText());
        Assert.assertTrue(individualSocialRecordPage.navigateToBeneficiaryServicesPage());
        Assert.assertTrue(individualSocialRecordPage.clickNewRequestButton());
        Assert.assertTrue(individualSocialRecordPage.clickStartService());
        individualSocialRecordPage.ClickRedirectToRequestPage();
        RequestNumber = getRequestNumber();
        System.out.println("Fetched Request Number: " + RequestNumber);
    }

    @Test(dependsOnMethods = "testFetchRequestNumber")
    public void testAssertRequestNumber() throws InterruptedException {
        entityLoginPage.LoginAsEntity("1999988879");
        entityLandingPage.navigateToDisabilityAssessmentRequestsPage();
        Assert.assertEquals(entityRequestPage.SearchForFetchedRequestNumber(RequestNumber), RequestNumber);
    }
}
