package ge.lika.saucedemo.gui.components;

import com.zebrunner.carina.webdriver.decorator.ExtendedWebElement;
import com.zebrunner.carina.webdriver.gui.AbstractUIObject;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;

public class InventoryItem extends AbstractUIObject {

    @FindBy(xpath = ".//div[@class='inventory_item_name ']")
    private ExtendedWebElement title;

    @FindBy(xpath = ".//div[@class='inventory_item_price']")
    private ExtendedWebElement price;

    @FindBy(xpath = ".//button[contains(@class,'btn_inventory')]")
    private ExtendedWebElement actionButton;

    public InventoryItem(WebDriver driver, SearchContext searchContext) {
        super(driver, searchContext);
    }

    public String getTitle() {
        return title.getText();
    }

    public String getPrice() {
        return price.getText();
    }

    public void addToCart() {
        actionButton.click();
    }

    public void removeFromCart() {
        actionButton.click();
    }

    public boolean isInCart() {
        return actionButton.getText().equalsIgnoreCase("Remove");
    }
}
