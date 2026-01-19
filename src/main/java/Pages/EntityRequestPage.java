package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.ArrayList;

public class EntityRequestPage extends IndividualRequestsPage {
    private String SearchBarShadowRoot = "#input_Uuid";
    private String SearchBarShadowRootHost = "dga-field#input_Uuid";
    private final ArrayList<String> SearchBarShadowRootList = new ArrayList<>();

    private final By SearchedRequestNumber = By.cssSelector("dga-table-row:nth-child(1).hydrated dga-table-data#value_RequestsPage_RequestNumber");
    private final By SearchButton = By.cssSelector("dga-button#button_RequestsPage_Search");

    public EntityRequestPage(WebDriver driver) {
        super(driver);
    }

    public String SearchForFetchedRequestNumber(String RequestNumber) throws InterruptedException {
        //mySel.implicitWait(Duration.ofSeconds(1000));
        mySel.refreshPage();
        SearchBarShadowRootList.add(SearchBarShadowRootHost);
        SearchBarShadowRootList.add(SearchBarShadowRoot);
        locateElementsInShadowRoot(SearchBarShadowRootHost, SearchBarShadowRoot).sendKeys(RequestNumber);
        mySel.click(SearchButton);
        return mySel.getText(SearchedRequestNumber);
    }
}
