package ge.lika.saucedemo.gui.pages;

import com.zebrunner.carina.webdriver.decorator.ExtendedWebElement;
import com.zebrunner.carina.webdriver.gui.AbstractPage;
import ge.lika.saucedemo.gui.components.CartItem;
import ge.lika.saucedemo.gui.components.Header;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class CartPage extends AbstractPage {

    @FindBy(className = "title")
    private ExtendedWebElement pageTitle;

    @FindBy(className = "cart_item")
    private List<CartItem> cartItems;

    @FindBy(id = "checkout")
    private ExtendedWebElement checkoutButton;

    @FindBy(id = "continue-shopping")
    private ExtendedWebElement continueShoppingButton;

    @FindBy(id = "header_container")
    private Header header;

    public CartPage(WebDriver driver) {
        super(driver);
        setUiLoadedMarker(pageTitle);
    }

    public Header getHeader() {
        return header;
    }

    public List<CartItem> getCartItems() {
        return cartItems;
    }

    public CheckoutStepOnePage proceedToCheckout() {
        checkoutButton.click();
        return initPage(driver, CheckoutStepOnePage.class);
    }

    public InventoryPage continueShopping() {
        continueShoppingButton.click();
        return initPage(driver, InventoryPage.class);
    }

    public CartItem findItemByName(String productName) {
        return cartItems.stream()
                .filter(item -> item.getName().equalsIgnoreCase(productName))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Cart item not found: " + productName));
    }
}
