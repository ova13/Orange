package com.pages;

import com.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class AdminPage extends BasePage {

    private By adminTab = By.xpath("//a[contains(@href,'viewAdminModule')]");
    private By usernameField = By.xpath("//label[text()='Username']/following::input[1]");
    private By employeeNameField = By.xpath("//label[text()='Employee Name']/following::input[1]");
    private By userRoleDropdown = By.xpath("//label[text()='User Role']/following::i[1]");
    private By statusDropdown = By.xpath("//label[text()='Status']/following::i[1]");
    private By searchButton = By.xpath("//button[normalize-space()='Search']");

    public void goToAdminPage() {
        wait.waitUntilVisible(By.xpath("//p[@class='oxd-userdropdown-name']"));
        click(driver.findElement(adminTab));
        wait.waitUntilVisible(By.xpath("//h5[text()='System Users']"));
    }

    public void searchUser(String username, String empName, String role, String status) {
        WebElement usernameInput = wait.waitUntilVisible(usernameField);
        click(usernameInput);
        type(usernameInput, username);

        WebElement empNameInput = wait.waitUntilVisible(employeeNameField);
        click(empNameInput);
        type(empNameInput, empName);

        click(driver.findElement(userRoleDropdown));
        WebElement roleOption = driver.findElement(By.xpath("//div[@role='listbox']//span[text()='" + role + "']"));
        click(roleOption);

        click(driver.findElement(statusDropdown));
        WebElement statusOption = driver.findElement(By.xpath("//div[@role='listbox']//span[text()='" + status + "']"));
        click(statusOption);

        click(driver.findElement(searchButton));
    }
}
