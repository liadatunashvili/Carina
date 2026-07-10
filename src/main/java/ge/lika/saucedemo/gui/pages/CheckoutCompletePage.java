package ge.lika.saucedemo.gui.pages;

import com.zebrunner.carina.webdriver.decorator.ExtendedWebElement;
import com.zebrunner.carina.webdriver.gui.AbstractPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;

public class CheckoutCompletePage extends AbstractPage {

    @FindBy(xpath = "//h2[@class='complete-header']")
    private ExtendedWebElement completeHeader;

    @FindBy(xpath = "//button[@id='back-to-products']")
    private ExtendedWebElement backToProductsButton;

    public CheckoutCompletePage(WebDriver driver) {
        super(driver);
        setUiLoadedMarker(completeHeader);
    }

    public String getCompleteMessage() {
        return completeHeader.getText();
    }

    public InventoryPage backToProducts() {
        backToProductsButton.click();
        return new InventoryPage(driver);
    }
}
