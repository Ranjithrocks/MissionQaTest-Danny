package com.mission.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductsPage {
    private WebDriver driver;

    @FindBy(className = "shopping_cart_badge")
    private WebElement cartBadge;

    @FindBy(className = "shopping_cart_link")
    private WebElement cartButton;

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void addItemToCart(String itemName) {
        String formatId = itemName.toLowerCase().replace(" ", "-");
        WebElement addToCartButton = driver.findElement(By.id("add-to-cart-" + formatId));
        addToCartButton.click();
    }

    public void removeItem(String itemName) {
        String formatId = itemName.toLowerCase().replace(" ", "-");
        WebElement removeButton = driver.findElement(By.id("remove-" + formatId));
        removeButton.click();
    }

    public int getCartCount() {
        try {
            return Integer.parseInt(cartBadge.getText());
        } catch (Exception e) {
            return 0;
        }
    }

    public void clickCart() {
        cartButton.click();
    }
}