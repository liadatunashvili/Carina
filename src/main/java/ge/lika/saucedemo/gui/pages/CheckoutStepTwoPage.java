package ge.lika.saucedemo.gui.pages;

import com.zebrunner.carina.webdriver.decorator.ExtendedWebElement;
import com.zebrunner.carina.webdriver.gui.AbstractPage;
import ge.lika.saucedemo.gui.components.CartItem;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class CheckoutStepTwoPage extends AbstractPage {

    @FindBy(xpath = "//div[@class='cart_item']")
    private List<CartItem> summaryItems;

    @FindBy(xpath = "//div[@class='summary_subtotal_label']")
    private ExtendedWebElement subtotalLabel;

    @FindBy(xpath = "//div[@class='summary_tax_label']")
    private ExtendedWebElement taxLabel;

    @FindBy(xpath = "//div[@class='summary_total_label']")
    private ExtendedWebElement totalLabel;

    @FindBy(xpath = "//button[@id='finish']")
    private ExtendedWebElement finishButton;

    public CheckoutStepTwoPage(WebDriver driver) {
        super(driver);
        setUiLoadedMarker(finishButton);
    }

    public List<CartItem> getSummaryItems() {
        return summaryItems;
    }

    public String getSubtotal() {
        return subtotalLabel.getText();
    }

    public String getTax() {
        return taxLabel.getText();
    }

    public String getTotal() {
        return totalLabel.getText();
    }

    public CheckoutCompletePage finishOrder() {
        finishButton.click();
        return new CheckoutCompletePage(driver);
    }
}
