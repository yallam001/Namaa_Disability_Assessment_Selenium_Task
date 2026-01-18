package Pages;

import org.openqa.selenium.WebDriver;

import java.time.Duration;
import java.util.ArrayList;

public class EntityLandingPage extends BasePage {
    private String DisabilityAssessmentRequestShadowRoot = "dga-box[tabindex='0']";
    private String DisabilityAssessmentRequestShadowRootHost = "dga-navigation-group-item:nth-child(2)[class='default light hydrated']";
    private ArrayList<String> DisabilityAssessmentRequestShadowRootList = new ArrayList<>();


    public EntityLandingPage(WebDriver driver) {
        super(driver);
    }

    public void navigateToDisabilityAssessmentRequestsPage() throws InterruptedException {
        mySel.implicitWait(Duration.ofSeconds(10));
        DisabilityAssessmentRequestShadowRootList.add(DisabilityAssessmentRequestShadowRootHost);
        DisabilityAssessmentRequestShadowRootList.add(DisabilityAssessmentRequestShadowRoot);
        locateElementsInShadowRoot(DisabilityAssessmentRequestShadowRootHost, DisabilityAssessmentRequestShadowRoot).click();
    }
}
