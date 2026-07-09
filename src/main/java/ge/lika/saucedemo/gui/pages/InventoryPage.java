package ge.lika.saucedemo.gui.pages;

import com.zebrunner.carina.webdriver.decorator.ExtendedWebElement;
import com.zebrunner.carina.webdriver.gui.AbstractPage;
import ge.lika.saucedemo.gui.components.Header;
import ge.lika.saucedemo.gui.components.InventoryItem;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class InventoryPage extends AbstractPage {

    @FindBy(className = "title")
    private ExtendedWebElement pageTitle;

    @FindBy(className = "product_sort_container")
    private ExtendedWebElement sortDropdown;

    @FindBy(className = "inventory_item")
    private List<InventoryItem> items;

    @FindBy(id = "header_container")
    private Header header;

    public InventoryPage(WebDriver driver) {
        super(driver);
        setUiLoadedMarker(pageTitle);
    }

    public Header getHeader() {
        return header;
    }

    public List<InventoryItem> getItems() {
        return items;
    }

    public InventoryItem findItemByName(String productName) {
        return items.stream()
                .filter(item -> item.getName().equalsIgnoreCase(productName))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Product not found: " + productName));
    }

    public void sortByPriceLowToHigh() {
        sortDropdown.selectByValue("lohi");
    }

    public void sortByPriceHighToLow() {
        sortDropdown.selectByValue("hilo");
    }

    public void sortByNameAtoZ() {
        sortDropdown.selectByValue("az");
    }
}
