package com.pages;

import com.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    @FindBy(xpath = "//input[@placeholder='Username']")
    private WebElement usernameField;

    @FindBy(xpath = "//input[@placeholder='Password']")
    private WebElement passwordField;

    @FindBy(xpath = "//button[normalize-space()='Login']")
    private WebElement loginButton;

    @FindBy(xpath = "//p[@class='oxd-userdropdown-name']")
    private WebElement userDropdown;

    @FindBy(xpath = "//span[text()='Required']")
    private WebElement requiredMessage;

    public void enterUsername(String username) {
        click(usernameField);
        type(usernameField, username);
    }

    public void enterPassword(String password) {
        click(passwordField);
        type(passwordField, password);
    }

    public void clickLogin() {
        click(loginButton);
    }

    public void verifyDashboardIsVisible() {
        WebElement dashboardHeader = driver.findElement(By.xpath("//h6[text()='Dashboard']"));
        wait.waitForVisible(dashboardHeader);
    }

    public String getLoggedInUser() {
        return getText(userDropdown);
    }

    public void verifyRequiredMessageDisplayed() {
        wait.waitForVisible(requiredMessage);
        String msg = requiredMessage.getText().trim();
        if (!msg.equalsIgnoreCase("Required")) {
            throw new AssertionError("Expected 'Required' message not displayed.");
        }
    }
}
