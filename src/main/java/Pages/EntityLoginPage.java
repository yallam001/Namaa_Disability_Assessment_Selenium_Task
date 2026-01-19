package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.ArrayList;

public class EntityLoginPage extends BasePage {
    private final String EntityNationalIDFieldShadowRoot = "#national_id_val";
    private final String EntityNationalIDFieldShadowRootHost = "dga-numeric-field#national_id";
    ArrayList<String> EntityNationalIDFieldShadowRootList = new ArrayList<>();

    private final By LoginButton = By.cssSelector("dga-button#ad_login_btn[variant=\"ghost\"]");


    public EntityLoginPage(WebDriver driver) {
        super(driver);
    }

    public void LoginAsEntity(String entityNationalID) throws InterruptedException {
        mySel.maximizeWindow();
        mySel.navigateToURL("http://portal.entities.namaa.sumerge.com/login");
        EntityNationalIDFieldShadowRootList.add(EntityNationalIDFieldShadowRootHost);
        EntityNationalIDFieldShadowRootList.add(EntityNationalIDFieldShadowRoot);
        locateElementsInShadowRoot(EntityNationalIDFieldShadowRootHost, EntityNationalIDFieldShadowRoot).sendKeys(entityNationalID);
        mySel.click(LoginButton);
    }
}
