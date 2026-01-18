package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class IndividualRequestsPage extends BasePage {
    private static final By RequestNumberText = By.cssSelector("dga-table-data#value_RequestsPage_RequestNumber");
    static String RequestNumber;

    public IndividualRequestsPage(WebDriver driver) {
        super(driver);
    }

    public static String getRequestNumber() {
        RequestNumber = mySel.getText(RequestNumberText);
        return RequestNumber;
    }
}
