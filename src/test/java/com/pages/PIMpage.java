package com.pages;

import com.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class PIMpage extends BasePage {

    // 🔹 Locators
    private By PIMtab = By.xpath("//span[text()='PIM']");
    private By addButton = By.xpath("//button[normalize-space()='Add']");
    private By EmpFullName = By.xpath("//input[@name='firstName']");
    private By EmpMiddleName = By.xpath("//input[@name='middleName']");
    private By EmpLastName = By.xpath("//input[@name='lastName']");
    private By EmpId = By.xpath("//label[text()='Employee Id']/following::input[1]");
    private By toggleSwitch = By.xpath("//span[contains(@class,'oxd-switch-input')]");
    private By username = By.xpath("//label[text()='Username']/following::input[1]");
    private By DisabledButton = By.xpath("//label[normalize-space()='Disabled']/input[@type='radio']");
    private By EnabledButton = By.xpath("//label[normalize-space()='Enabled']/input[@type='radio']");
    private By Password = By.xpath("//label[text()='Password']/following::input[@type='password'][1]");
    private By CPassword = By.xpath("//label[text()='Confirm Password']/following::input[@type='password'][1]");
    private By Save = By.xpath("//button[normalize-space()='Save']");
    private By searchInput = By.xpath("//input[@placeholder='Search']");
    private By searchButton = By.xpath("//button[@type='submit']");

    //  Navigation
    public void goToPIMpage() {
        wait.waitUntilVisible(By.xpath("//p[@class='oxd-userdropdown-name']"));
        click(driver.findElement(PIMtab));
        wait.waitUntilVisible(By.xpath("//h5[text()='Employee Information']"));
    }

    public void clickAddButton() {
        click(driver.findElement(addButton));
    }

    //  Add Employee
    public void addEmployee(String first, String middle, String last, String empId, String usernameVal) {
        type(wait.waitUntilVisible(EmpFullName), first);
        type(wait.waitUntilVisible(EmpMiddleName), middle);
        type(wait.waitUntilVisible(EmpLastName), last);

        WebElement empIdInput = wait.waitUntilVisible(EmpId);
        Actions clearAndType = new Actions(driver);
        clearAndType
            .click(empIdInput)
            .keyDown(Keys.CONTROL)
            .sendKeys("a")
            .keyUp(Keys.CONTROL)
            .sendKeys(Keys.DELETE)
            .perform();
        empIdInput.sendKeys(empId);

        //  Toggle login details section
        click(wait.waitUntilVisible(toggleSwitch));

        //  Wait for username field and enter value
        WebElement usernameInput = wait.waitUntilVisible(username);
        click(usernameInput);
        usernameInput.sendKeys(usernameVal);

        //  Optional wait buffer for dynamic rendering
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        //  Select Disabled radio button if visible
        if (driver.findElements(DisabledButton).size() > 0) {
            WebElement disabledRadio = driver.findElement(DisabledButton);
            if (disabledRadio.isDisplayed() && disabledRadio.isEnabled()) {
                click(disabledRadio);
                System.out.println("Disabled radio button selected");
            } else {
                System.out.println("Disabled radio button found but not interactable.");
            }
        } else {
            System.out.println("Disabled radio button not present in DOM.");
        }

        // 🔹 Select Enabled radio button if visible
        if (driver.findElements(EnabledButton).size() > 0) {
            WebElement enabledRadio = driver.findElement(EnabledButton);
            if (enabledRadio.isDisplayed() && enabledRadio.isEnabled()) {
                click(enabledRadio);
                System.out.println("Enabled radio button selected");
            } else {
                System.out.println("Enabled radio button found but not interactable.");
            }
        } else {
            System.out.println("Enabled radio button not present in DOM.");
        }

        type(wait.waitUntilVisible(Password), "SimranMehta@123");
        type(wait.waitUntilVisible(CPassword), "SimranMehta@123");
        click(wait.waitUntilVisible(Save));
    }


    public void searchEmployee(String fullName) {
        type(wait.waitUntilVisible(searchInput), fullName);
        click(wait.waitUntilVisible(searchButton));
        wait.waitUntilVisible(By.xpath("//div[@class='oxd-table-body']"));
    }
}
