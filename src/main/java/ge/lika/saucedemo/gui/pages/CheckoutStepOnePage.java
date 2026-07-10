package ge.lika.saucedemo.gui.pages;

import com.zebrunner.carina.webdriver.decorator.ExtendedWebElement;
import com.zebrunner.carina.webdriver.gui.AbstractPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;

public class CheckoutStepOnePage extends AbstractPage {

    @FindBy(xpath = "//input[@id='first-name']")
    private ExtendedWebElement firstNameField;

    @FindBy(xpath = "//input[@id='last-name']")
    private ExtendedWebElement lastNameField;

    @FindBy(xpath = "//input[@id='postal-code']")
    private ExtendedWebElement postalCodeField;

    @FindBy(xpath = "//input[@id='continue']")
    private ExtendedWebElement continueButton;

    @FindBy(xpath = "//button[@id='cancel']")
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
        return new CheckoutStepTwoPage(driver);
    }

    public InventoryPage cancelCheckout() {
        cancelButton.click();
        return new InventoryPage(driver);
    }
}
