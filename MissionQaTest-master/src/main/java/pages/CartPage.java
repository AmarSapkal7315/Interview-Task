package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BasePage;

public class CartPage extends BasePage {

	@FindBy(className = "shopping_cart_link")
	WebElement cartIcon;
	
	@FindBy(id = "checkout")
	WebElement checkoutButton;

	public void clickCheckout() throws InterruptedException {

		checkoutButton.click();

		new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.urlContains("checkout-step-one"));

	}

	public CartPage() {
		PageFactory.initElements(driver, this);
	}

	public void openCart() {
		cartIcon.click();
	}

	public int getCartCount() {

		String count = driver.findElement(By.className("shopping_cart_badge")).getText();

		return Integer.parseInt(count);
	}

	public void removeItem(String itemName) {

		WebElement removeButton = driver.findElement(By.xpath("//div[@class='inventory_item_name' and text()='"
				+ itemName + "']/ancestor::div[@class='cart_item']//button"));

		removeButton.click();

		new WebDriverWait(driver, Duration.ofSeconds(5))
				.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//div[text()='" + itemName + "']")));
	}

	public List<WebElement> getQtyElements() {

		return driver.findElements(By.className("cart_quantity"));
	}

}