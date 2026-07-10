package ge.lika.saucedemo.gui.components;

import com.zebrunner.carina.webdriver.decorator.ExtendedWebElement;
import com.zebrunner.carina.webdriver.gui.AbstractUIObject;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;

public class CartItem extends AbstractUIObject {

    @FindBy(xpath = ".//div[@class='inventory_item_name']")
    private ExtendedWebElement title;

    @FindBy(xpath = ".//div[@class='inventory_item_price']")
    private ExtendedWebElement price;

    @FindBy(xpath = ".//button[contains(@class,'cart_button')]")
    private ExtendedWebElement removeButton;

    public CartItem(WebDriver driver, SearchContext searchContext) {
        super(driver, searchContext);
    }

    public String getTitle() {
        return title.getText();
    }

    public String getPrice() {
        return price.getText();
    }

    public void remove() {
        removeButton.click();
    }
}
