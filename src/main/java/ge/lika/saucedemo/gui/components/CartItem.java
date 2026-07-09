package ge.lika.saucedemo.gui.components;

import com.zebrunner.carina.webdriver.decorator.ExtendedWebElement;
import com.zebrunner.carina.webdriver.gui.AbstractUIObject;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;

public class CartItem extends AbstractUIObject {

    @FindBy(className = "inventory_item_name")
    private ExtendedWebElement name;

    @FindBy(className = "inventory_item_price")
    private ExtendedWebElement price;

    @FindBy(css = "button.cart_button")
    private ExtendedWebElement removeButton;

    public CartItem(WebDriver driver, SearchContext searchContext) {
        super(driver, searchContext);
    }

    public String getName() {
        return name.getText();
    }

    public String getPrice() {
        return price.getText();
    }

    public void remove() {
        removeButton.click();
    }
}
