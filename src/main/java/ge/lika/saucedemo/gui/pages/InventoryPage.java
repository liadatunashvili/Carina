package ge.lika.saucedemo.gui.pages;

import com.zebrunner.carina.webdriver.decorator.ExtendedWebElement;
import com.zebrunner.carina.webdriver.gui.AbstractPage;
import ge.lika.saucedemo.gui.components.Header;
import ge.lika.saucedemo.gui.components.InventoryItem;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class InventoryPage extends AbstractPage {

    @FindBy(xpath = "//span[@class='title']")
    private ExtendedWebElement pageTitle;

    @FindBy(xpath = "//select[@class='product_sort_container']")
    private ExtendedWebElement sortDropdown;

    @FindBy(xpath = "//div[@class='inventory_item']")
    private List<InventoryItem> items;

    @FindBy(xpath = "//div[@id='header_container']")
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

    public InventoryItem findItemByTitle(String productTitle) {
        return items.stream()
                .filter(item -> item.getTitle().equalsIgnoreCase(productTitle))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Product not found: " + productTitle));
    }

    public void sortByPriceLowToHigh() {
        sortDropdown.select("Price (low to high)");
    }

    public void sortByPriceHighToLow() {
        sortDropdown.select("Price (high to low)");
    }

    public void sortByNameAtoZ() {
        sortDropdown.select("Name (A to Z)");
    }
}
