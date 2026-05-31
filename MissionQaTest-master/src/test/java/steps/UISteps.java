package steps;


import org.testng.Assert;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import pages.LoginPage;
import pages.CartPage;
import pages.CheckoutPage;
import pages.HomePage;
import pages.InventoryPage;


public class UISteps {

  
    private HomePage homePage = new HomePage();
    private LoginPage loginPage = new LoginPage();
    private CartPage cartPage = new CartPage();
    private CheckoutPage checkoutPage = new CheckoutPage();
    private InventoryPage inventoryPage =
            new InventoryPage();
    
  

    @Given("I am on the home page")
    public void iAmOnTheHomePage() {
        homePage.openHomePage();
    }

    @And("I login in with the following details")
    public void iLoginInWithTheFollowingDetails(DataTable table) {

        String username =
                table.cell(1,0);

        String password =
                table.cell(1,1);

        loginPage.login(username,password);
    }

    @And("I add the following items to the basket")
    public void iAddTheFollowingItemsToTheBasket(DataTable table) {

        for(String item : table.asList()) {
            inventoryPage.addItemToCart(item);
        }
    }

    @And("I should see {int} items added to the shopping cart")
    public void iShouldSeeItemsAddedToTheShoppingCart(Integer count) {

        Assert.assertEquals(
                cartPage.getCartCount(),
                count.intValue(),
                "Cart count mismatch"
        );
    }

    @And("I click on the shopping cart")
    public void iClickOnTheShoppingCart() {

        cartPage.openCart();
    }

    @And("I verify that the QTY count for each item should be 1")
    public void iVerifyThatTheQtyCountForEachItemShouldBe1() {

        cartPage.getQtyElements()
                .forEach(element ->
                        Assert.assertEquals(
                                element.getText(),
                                "1"));
    }

    @And("I remove the following item:")
    public void iRemoveTheFollowingItem(DataTable table) {

        String itemName = table.cell(0,0);

        cartPage.removeItem(itemName);
    }

    @And("I click on the CHECKOUT button")
    public void iClickOnTheCheckoutButton1() throws InterruptedException {

        cartPage.clickCheckout();
    }

    @And("I type {string} for First Name")
    public void iTypeForFirstName(String firstName) {

        checkoutPage.enterFirstName(firstName);
    }

    @And("I type {string} for Last Name")
    public void iTypeForLastName(String lastName) {

        checkoutPage.enterLastName(lastName);
    }
    @And("I type {string} for ZIP\\/Postal Code")
    public void iTypeForZIPPostalCode(String zipCode) {
        checkoutPage.enterPostalCode(zipCode);
    }

    @When("I click on the CONTINUE button")
    public void iClickOnTheContinueButton1() {

        checkoutPage.clickContinue();
    }

    @Then("Item total will be equal to the total of items on the list")
    public void itemTotalWillBeEqualToTheTotalOfItemsOnTheList() {

        double expected =
                checkoutPage.calculateItemsTotal();

        double actual =
                checkoutPage.getDisplayedItemTotal();

        Assert.assertEquals(
                actual,
                expected,
                0.01,
                "Item total mismatch");
    }

    @And("a Tax rate of {int} % is applied to the total")
    public void aTaxRateOfIsAppliedToTheTotal(int taxRate) {

        double itemTotal =
                checkoutPage.getDisplayedItemTotal();

        double expectedTax =
                itemTotal * taxRate / 100.0;

        double actualTax =
                checkoutPage.getDisplayedTax();

        Assert.assertEquals(
                actualTax,
                expectedTax,
                0.01,
                "Tax mismatch");
    }
   
   

}