package ge.lika.saucedemo.gui.components;

import com.zebrunner.carina.webdriver.decorator.ExtendedWebElement;
import com.zebrunner.carina.webdriver.gui.AbstractUIObject;
import ge.lika.saucedemo.gui.pages.CartPage;
import ge.lika.saucedemo.gui.pages.LoginPage;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;

public class Header extends AbstractUIObject {

    @FindBy(xpath = ".//a[@class='shopping_cart_link']")
    private ExtendedWebElement cartLink;

    @FindBy(xpath = ".//span[@class='shopping_cart_badge']")
    private ExtendedWebElement cartBadge;

    @FindBy(xpath = ".//*[@id='react-burger-menu-btn']")
    private ExtendedWebElement menuButton;

    @FindBy(xpath = "//*[@id='logout_sidebar_link']")
    private ExtendedWebElement logoutLink;

    public Header(WebDriver driver, SearchContext searchContext) {
        super(driver, searchContext);
    }

    public CartPage openCart() {
        cartLink.click();
        return new CartPage(driver);
    }

    public int getCartCount() {
        return cartBadge.isElementPresent(1) ? Integer.parseInt(cartBadge.getText()) : 0;
    }

    public LoginPage logout() {
        menuButton.click();
        logoutLink.click();
        return new LoginPage(driver);
    }
}
