package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class IndividualLandingPage extends BasePage {
    private final By LandingPageText = By.cssSelector("dga-text[variant=\"dga_header_xl_bold\"]");

    public IndividualLandingPage(WebDriver driver) {
        super(driver);
    }

    public boolean GetLandingPageText() {
        mySel.implicitWait(Duration.ofSeconds(1000));
        waitForVisibility(driver.findElement(LandingPageText));
        return mySel.getText(LandingPageText).contains("السجل");
    }

}
