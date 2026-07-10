package ge.lika.saucedemo.gui.pages;

import com.zebrunner.carina.webdriver.decorator.ExtendedWebElement;
import com.zebrunner.carina.webdriver.gui.AbstractPage;
import ge.lika.saucedemo.gui.components.CartItem;
import ge.lika.saucedemo.gui.components.Header;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class CartPage extends AbstractPage {

    @FindBy(xpath = "//span[@class='title']")
    private ExtendedWebElement pageTitle;

    @FindBy(xpath = "//div[@class='cart_item']")
    private List<CartItem> cartItems;

    @FindBy(xpath = "//button[@id='checkout']")
    private ExtendedWebElement checkoutButton;

    @FindBy(xpath = "//button[@id='continue-shopping']")
    private ExtendedWebElement continueShoppingButton;

    @FindBy(xpath = "//div[@id='header_container']")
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
        return new CheckoutStepOnePage(driver);
    }

    public InventoryPage continueShopping() {
        continueShoppingButton.click();
        return new InventoryPage(driver);
    }

    public CartItem findItemByTitle(String productTitle) {
        return cartItems.stream()
                .filter(item -> item.getTitle().equalsIgnoreCase(productTitle))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Cart item not found: " + productTitle));
    }
}
