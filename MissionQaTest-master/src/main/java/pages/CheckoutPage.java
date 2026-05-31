package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BasePage;

public class CheckoutPage extends BasePage {

	@FindBy(id = "first-name")
	private WebElement firstName;

	@FindBy(id = "last-name")
	private WebElement lastName;

	@FindBy(id = "postal-code")
	private WebElement postalCode;
	
	@FindBy(id = "continue")
	private WebElement continueButton;
	
	@FindBy(className = "inventory_item_price")
	List<WebElement> itemPrices;

	@FindBy(className = "summary_subtotal_label")
	WebElement itemTotalLabel;

	@FindBy(className = "summary_tax_label")
	WebElement taxLabel;

	public CheckoutPage() {
		PageFactory.initElements(driver, this);
	}

	public void enterFirstName(String name) {

		new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.visibilityOf(firstName));

		firstName.clear();
		firstName.sendKeys(name);
	}

	public void enterLastName(String name) {
		type(lastName, name);
	}

	public void enterPostalCode(String code) {
		type(postalCode, code);
	}

	public void clickContinue() {
		click(continueButton);
	}

	public double calculateItemsTotal() {

		double total = 0;

		for (WebElement price : itemPrices) {

			String text = price.getText().replace("$", "");

			total += Double.parseDouble(text);
		}

		return total;
	}

	public double getDisplayedItemTotal() {

		String text = itemTotalLabel.getText().replace("Item total: $", "");

		return Double.parseDouble(text);
	}

	public double getDisplayedTax() {

		String text = taxLabel.getText().replace("Tax: $", "");

		return Double.parseDouble(text);
	}
}