package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.time.Duration;
import java.util.ArrayList;

public class IndividualLoginPage extends BasePage {
    private final String IndividualNationalIDFieldShadowRoot = "#national_id_val";
    private final String IndividualNationalIDFieldShadowRootHost = "dga-numeric-field#national_id";
    ArrayList<String> IndividualNationalIDFieldShadowRootList = new ArrayList<>();

    private By LoginButton = By.cssSelector("dga-button#ad_login_btn[variant=\"ghost\"]");
    private By LoginText = By.cssSelector("dga-text#login_title");

    public IndividualLoginPage(WebDriver driver) {
        super(driver);
    }

    public boolean initializeBrowser() {
        mySel.initializeBrowser("http://portal.individual.namaa.sumerge.com/login");
        return mySel.getText(LoginText).contains("تسجيل الدخول");
    }

    public void LoginAsIndividual(String nationalID) throws InterruptedException {
        mySel.implicitWait(Duration.ofSeconds(10));
        IndividualNationalIDFieldShadowRootList.add(IndividualNationalIDFieldShadowRoot);
        IndividualNationalIDFieldShadowRootList.add(IndividualNationalIDFieldShadowRootHost);
        locateElementsInShadowRoot(IndividualNationalIDFieldShadowRootHost, IndividualNationalIDFieldShadowRoot).sendKeys(nationalID);
        mySel.click(LoginButton);
    }
}
