package ge.lika.saucedemo;

import com.zebrunner.carina.core.IAbstractTest;
import ge.lika.saucedemo.gui.components.InventoryItem;
import ge.lika.saucedemo.gui.pages.CartPage;
import ge.lika.saucedemo.gui.pages.CheckoutCompletePage;
import ge.lika.saucedemo.gui.pages.CheckoutStepOnePage;
import ge.lika.saucedemo.gui.pages.CheckoutStepTwoPage;
import ge.lika.saucedemo.gui.pages.InventoryPage;
import ge.lika.saucedemo.gui.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SauceDemoE2ETest implements IAbstractTest {

    private static final String BACKPACK = "Sauce Labs Backpack";
    private static final String FLEECE = "Sauce Labs Fleece Jacket";
    private static final String ONESIE = "Sauce Labs Onesie";

    @Test
    public void addMultipleItemsAndVerifyCart() {
        InventoryPage inventory = openInventory();

        InventoryItem backpack = inventory.findItemByTitle(BACKPACK);
        InventoryItem fleece = inventory.findItemByTitle(FLEECE);
        String backpackPrice = backpack.getPrice();
        String fleecePrice = fleece.getPrice();

        backpack.addToCart();
        fleece.addToCart();
        Assert.assertEquals(inventory.getHeader().getCartCount(), 2, "Cart badge should show 2 items");

        CartPage cart = inventory.getHeader().openCart();
        Assert.assertTrue(cart.isPageOpened(), "Cart page did not open");

        SoftAssert soft = new SoftAssert();
        soft.assertEquals(cart.getCartItems().size(), 2, "Cart should contain 2 items");
        soft.assertEquals(cart.findItemByTitle(BACKPACK).getPrice(), backpackPrice);
        soft.assertEquals(cart.findItemByTitle(FLEECE).getPrice(), fleecePrice);
        soft.assertAll();
    }

    @Test
    public void sortProductsByPriceLowToHigh() {
        InventoryPage inventory = openInventory();
        inventory.sortByPriceLowToHigh();

        InventoryItem first = inventory.getItems().get(0);
        InventoryItem last = inventory.getItems().get(inventory.getItems().size() - 1);

        Assert.assertEquals(first.getTitle(), ONESIE);
        Assert.assertEquals(first.getPrice(), "$7.99");
        Assert.assertEquals(last.getTitle(), FLEECE);
        Assert.assertEquals(last.getPrice(), "$49.99");
    }

    @Test
    public void removeItemFromInventoryUpdatesCartBadge() {
        InventoryPage inventory = openInventory();

        inventory.findItemByTitle(BACKPACK).addToCart();
        inventory.findItemByTitle("Sauce Labs Bike Light").addToCart();
        Assert.assertEquals(inventory.getHeader().getCartCount(), 2);

        inventory.findItemByTitle(BACKPACK).removeFromCart();
        Assert.assertEquals(inventory.getHeader().getCartCount(), 1);
        Assert.assertFalse(inventory.findItemByTitle(BACKPACK).isInCart());
        Assert.assertTrue(inventory.findItemByTitle("Sauce Labs Bike Light").isInCart());
    }

    @Test
    public void fullCheckoutFlow() {
        InventoryPage inventory = openInventory();
        inventory.findItemByTitle(BACKPACK).addToCart();

        CartPage cart = inventory.getHeader().openCart();
        CheckoutStepOnePage stepOne = cart.proceedToCheckout();
        CheckoutStepTwoPage stepTwo = stepOne.fillShippingInfo("Lika", "Datunishvili", "0108");

        SoftAssert soft = new SoftAssert();
        soft.assertEquals(stepTwo.getSummaryItems().size(), 1);
        soft.assertEquals(stepTwo.getSummaryItems().get(0).getTitle(), BACKPACK);
        soft.assertTrue(stepTwo.getSubtotal().contains("$29.99"), "Unexpected subtotal: " + stepTwo.getSubtotal());
        soft.assertTrue(stepTwo.getTotal().contains("$"), "Total should be calculated");
        soft.assertAll();

        CheckoutCompletePage complete = stepTwo.finishOrder();
        Assert.assertTrue(complete.isPageOpened());
        Assert.assertEquals(complete.getCompleteMessage(), "Thank you for your order!");
    }

    @Test
    public void removeItemFromCartAndContinueShopping() {
        InventoryPage inventory = openInventory();
        inventory.findItemByTitle(BACKPACK).addToCart();

        CartPage cart = inventory.getHeader().openCart();
        cart.findItemByTitle(BACKPACK).remove();
        Assert.assertTrue(cart.getCartItems().isEmpty(), "Cart should be empty after removal");

        inventory = cart.continueShopping();
        Assert.assertEquals(inventory.getHeader().getCartCount(), 0);
        Assert.assertFalse(inventory.findItemByTitle(BACKPACK).isInCart());
    }

    @Test
    public void cancelCheckoutReturnsToInventory() {
        InventoryPage inventory = openInventory();
        inventory.findItemByTitle(BACKPACK).addToCart();

        CartPage cart = inventory.getHeader().openCart();
        CheckoutStepOnePage stepOne = cart.proceedToCheckout();
        inventory = stepOne.cancelCheckout();

        Assert.assertTrue(inventory.isPageOpened());
        Assert.assertEquals(inventory.getHeader().getCartCount(), 1);
    }

    @Test
    public void logoutReturnsToLoginPage() {
        InventoryPage inventory = openInventory();
        LoginPage loginPage = inventory.getHeader().logout();

        Assert.assertTrue(loginPage.isPageOpened(), "Login page should open after logout");
    }

    private InventoryPage openInventory() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.open();
        Assert.assertTrue(loginPage.isPageOpened(), "Login page is not opened");

        InventoryPage inventory = loginPage.loginAsStandardUser();
        Assert.assertTrue(inventory.isPageOpened(), "Inventory page is not opened");
        return inventory;
    }
}
