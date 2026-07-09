package ge.lika.saucedemo.gui.pages;

import com.zebrunner.carina.webdriver.decorator.ExtendedWebElement;
import com.zebrunner.carina.webdriver.gui.AbstractPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;

public class CheckoutStepOnePage extends AbstractPage {

    @FindBy(id = "first-name")
    private ExtendedWebElement firstNameField;

    @FindBy(id = "last-name")
    private ExtendedWebElement lastNameField;

    @FindBy(id = "postal-code")
    private ExtendedWebElement postalCodeField;

    @FindBy(id = "continue")
    private ExtendedWebElement continueButton;

    @FindBy(id = "cancel")
    private ExtendedWebElement cancelButton;

    public CheckoutStepOnePage(WebDriver driver) {
        super(driver);
        setUiLoadedMarker(continueButton);
    }

    public CheckoutStepTwoPage fillShippingInfo(String firstName, String lastName, String postalCode) {
        firstNameField.type(firstName);
        lastNameField.type(lastName);
        postalCodeField.type(postalCode);
        continueButton.click();
        return initPage(driver, CheckoutStepTwoPage.class);
    }

    public InventoryPage cancelCheckout() {
        cancelButton.click();
        return initPage(driver, InventoryPage.class);
    }
}
