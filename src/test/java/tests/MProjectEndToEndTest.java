package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import pages.ProductListPage;
import pages.RegisterPage;
import utils.TestData;

import java.util.List;

public class MProjectEndToEndTest extends BaseTest {
    //Verifikon qe perdoruesi mund te krijoje nje account dhe te marre mesazhin e konfirmimit
    @Test
    public void test1_createAccount() {
        TestData.firstName = "Ildi";
        TestData.lastName = "Ranxha";
        TestData.fullName = TestData.firstName + " " + TestData.lastName;
        TestData.email = "ildi+" + System.currentTimeMillis() + "@testmail.com";
        TestData.password = "testimtestim";

        HomePage home = new HomePage(driver, wait).open();
        RegisterPage registerPage = home.goToRegister();

        String title = registerPage.getTitle().toLowerCase();
        Assert.assertTrue(title.contains("create") && title.contains("account"),
                "Register page title unexpected: " + registerPage.getTitle());

        registerPage.register(TestData.firstName, TestData.lastName, TestData.email, TestData.password, TestData.password);

        String msg = registerPage.getSuccessMessage().toLowerCase();
        Assert.assertTrue(msg.contains("thank you"), "Success msg missing/unexpected: " + msg);

        new HomePage(driver, wait).logout();
    }
    //Verifikon qe perdoruesi i regjistruar mund te bej log in dhe te shoh usernamen e tij
    @Test(dependsOnMethods = "test1_createAccount")
    public void test2_signIn() {
        HomePage home = new HomePage(driver, wait).open();
        LoginPage loginPage = home.goToSignIn();

        home = loginPage.login(TestData.email, TestData.password);

        Assert.assertTrue(home.isUsernameDisplayed(TestData.fullName),
                "Username not displayed. Expected: " + TestData.fullName);

        home.logout();
    }

    private void loginQuick() {
        HomePage home = new HomePage(driver, wait).open();
        home.goToSignIn().login(TestData.email, TestData.password);
    }
    //Ky test kontrollon qe pas navigimit ne kategorine Women, produktet reagojne vizualisht kur perdoruesi kalon mouse-in mbi to
    @Test(dependsOnMethods = "test2_signIn")
    public void test3_hoverStyle() {
        loginQuick();
        HomePage home = new HomePage(driver, wait);

        home.hoverMenu("Women");
        ProductListPage list = home.clickViewAll("Women");

        Assert.assertTrue(list.getProducts().size() > 0, "No products found on Women page");

        boolean styleChanged = list.hoverChangesSomething(0);
        Assert.assertTrue(styleChanged, "The product card did not show a hover effect (style/class/buttons).");
    }
    //Ky test kontrollon që produktet në ofertë shfaqen korrektësisht: çmimi i vjetër është i kaluar me vijë,
    // çmimi final ka ngjyrë të ndryshme dhe theksohet vizualisht për përdoruesin
    @Test(dependsOnMethods = "test3_hoverStyle")
    public void test4_saleProductsStyle() {
        loginQuick();

        driver.get("https://ecommerce.tealiumdemo.com/sale.html");
        ProductListPage list = new ProductListPage(driver, wait);

        List<org.openqa.selenium.WebElement> saleCards = list.getSaleProductCards();
        Assert.assertTrue(saleCards.size() > 0, "No sale items found (old+special price) on Sale page");

        for (org.openqa.selenium.WebElement card : saleCards) {
            String oldDeco = list.getOldPriceTextDecoration(card).toLowerCase();
            String newDeco = list.getFinalPriceTextDecoration(card).toLowerCase();

            Assert.assertTrue(oldDeco.contains("line-through"),
                    "Old price not strikethrough. text-decoration=" + oldDeco);

            Assert.assertTrue(!newDeco.contains("line-through"),
                    "Final price should NOT be strikethrough. text-decoration=" + newDeco);

            String oldColor = list.getOldPriceColor(card);
            String newColor = list.getFinalPriceColor(card);

            Assert.assertNotEquals(oldColor, newColor,
                    "Old and final price colors should differ. old=" + oldColor + " new=" + newColor);

            Assert.assertTrue(list.isBlueish(newColor),
                    "Final price not blue-ish. color=" + newColor);
        }
    }
    //Ky test kontrollon funksionimin e filtrave duke aplikuar filtrin e ngjyrës dhe të çmimit
    // dhe duke verifikuar që produktet e shfaqura përputhen me kriteret e zgjedhura.
    @Test(dependsOnMethods = "test4_saleProductsStyle")
    public void test5_filters() {
        loginQuick();

        driver.get("https://ecommerce.tealiumdemo.com/men.html");
        ProductListPage list = new ProductListPage(driver, wait);

        list.applyBlackColorFilter();

        Assert.assertTrue(list.isColorFilterApplied(),
                "Black filter not shown as applied. URL=" + driver.getCurrentUrl());

        int count = list.getProducts().size();
        Assert.assertTrue(count > 0, "No products after applying black filter. URL=" + driver.getCurrentUrl());

        for (org.openqa.selenium.WebElement card : list.getProducts()) {
            Assert.assertTrue(list.cardHasBlackSwatch(card),
                    "A product does not show any black swatch option on the listing.");
        }

        list.selectPriceFilterFirstOption();

        List<Double> prices = list.getDisplayedPrices();
        Assert.assertTrue(prices.size() > 0, "No prices found after price filter.");
        for (Double p : prices) {
            Assert.assertNotNull(p, "Could not parse a displayed product price");
            Assert.assertTrue(p >= 0.0 && p <= 99.99, "Price out of range (expected 0..99.99): " + p);
        }

        Assert.assertEquals(list.getProducts().size(), 3, "Expected exactly 3 products after filters on Men.");
    }
    //Ky test kontrollon që produktet mund të renditen sipas çmimit dhe që përdoruesi
    // mund të shtojë produkte në wishlist, duke verifikuar numrin e artikujve të shtuar
    @Test(dependsOnMethods = "test5_filters")
    public void test6_sortingAndWishlist() {
        loginQuick();

        driver.get("https://ecommerce.tealiumdemo.com/women.html");
        ProductListPage list = new ProductListPage(driver, wait);

        list.selectSortByContains("Price");

        List<Double> prices = list.getDisplayedPrices();
        Assert.assertTrue(prices.size() > 1, "Not enough prices to validate sorting");

        for (int i = 1; i < prices.size(); i++) {
            Assert.assertTrue(prices.get(i) >= prices.get(i - 1),
                    "Prices not sorted ascending at index " + i + ": " + prices);
        }

        list.addFirstNToWishlistViaPdp(2);

        list.goToWishlist();
        Assert.assertEquals(list.getWishlistItemCount(), 2, "Wishlist should have exactly 2 items.");
    }
}
