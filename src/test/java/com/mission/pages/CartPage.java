package com.mission.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {
    private WebDriver driver;

    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public int getItemQuantity(String itemName) {
        // Finds the row matching the product name and pulls its quantity text
        WebElement quantityElement = driver.findElement(By.xpath("//div[div[@class='inventory_item_name' and text()='" + itemName + "']]/preceding-sibling::div[@class='cart_quantity']"));
        return Integer.parseInt(quantityElement.getText());
    }

    public void clickCheckout() {
        checkoutButton.click();
    }
}