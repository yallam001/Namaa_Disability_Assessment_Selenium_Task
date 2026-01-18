package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.time.Duration;
import java.util.ArrayList;

public class IndividualSocialRecordPage extends BasePage {
    private String baseURL = "http://portal.individual.namaa.sumerge.com/social-record/beneficiary-services";
    private final By BeneficiaryServicesTitle = By.cssSelector("dga-text[variant=\"dga_header_xl_bold\"]");
    private final By SocialRecordSubmitText = By.cssSelector("dga-text[variant=\"dga_caption_s_normal\"]");
    private final By NewRequestButton = By.cssSelector("app-landing-page-card[text=\"DISABILITY_ASSESSMENT_LANDING.SERVICE_CARD_TITLE\"] > dga-box.main-card");
    private final By DisabilityAssessmentTitle = By.cssSelector("div.hero__content > dga-text.hero__title");
    private final By StartServiceButton = By.cssSelector("dga-button[variant=\"primary\"]");
    private final By RedirectToRequestPage = By.cssSelector("dga-button[variant=\"dark\"]");
    private final By ResumeServiceButton = By.id("check_btn");


    private String selectBeneficiaryShadowRoot = "#beneficiary";
    private String selectBeneficiaryShadowRootHost = "dga-select[id='beneficiary']";
    private final ArrayList<String> selectBeneficiaryShadowRootList = new ArrayList<>();

    private String selectBeneficiaryIDShadowRoot = "dga-box[tabindex='-1']";
    private String selectBeneficiaryIDShadowRootHost = "dga-select-item[id='1000000008']";
    private final ArrayList<String> selectBeneficiaryIDShadowRootList = new ArrayList<>();

    public IndividualSocialRecordPage(WebDriver driver) {
        super(driver);
    }

    public boolean navigateToBeneficiaryServicesPage() {
        mySel.navigateToURL(baseURL);
        mySel.implicitWait(Duration.ofSeconds(10));
        return mySel.getText(BeneficiaryServicesTitle).contains("الخدمات");
    }

    public boolean clickNewRequestButton() {
        mySel.click(NewRequestButton);
        mySel.implicitWait(Duration.ofSeconds(5));
        return mySel.getText(DisabilityAssessmentTitle).contains("تقييم الإعاقة");
    }

    public boolean clickStartService() throws InterruptedException {
        mySel.click(StartServiceButton);
        mySel.implicitWait(Duration.ofSeconds(10));
        selectBeneficiaryShadowRootList.add(selectBeneficiaryShadowRoot);
        selectBeneficiaryShadowRootList.add(selectBeneficiaryShadowRootHost);
        locateElementsInShadowRoot(selectBeneficiaryShadowRootHost, selectBeneficiaryShadowRoot).click();
        selectBeneficiaryIDShadowRootList.add(selectBeneficiaryShadowRoot);
        selectBeneficiaryIDShadowRootList.add(selectBeneficiaryShadowRootHost);
        locateElementsInShadowRoot(selectBeneficiaryIDShadowRootHost, selectBeneficiaryIDShadowRoot).click();
        mySel.explicitWait(ResumeServiceButton);
        mySel.click(ResumeServiceButton);
        mySel.explicitWait(SocialRecordSubmitText);
        return mySel.getText(SocialRecordSubmitText).contains("لديك");
    }

    public void ClickRedirectToRequestPage() {
        mySel.click(RedirectToRequestPage);
    }
}
