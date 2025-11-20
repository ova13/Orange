package com.stepDefinitionTestNG;

import com.context.TestContext;
import com.pages.LoginPage;
import com.pages.PIMpage;
import com.pages.AdminPage;
import com.base.DriverManager;
import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import utils.ExcelReader;
import utils.WaitUtils;

import java.util.Arrays;

public class MainSteps {

    LoginPage loginPage = TestContext.login;
    AdminPage adminPage = TestContext.admin;
    PIMpage pimPage = TestContext.pim;
    WaitUtils wait = new WaitUtils(DriverManager.getDriver());

    String filePath = "src/test/resources/Exceldata/Logindata.xlsx";
    String sheetName = "Sheet1";

    @Given("the user is on the OrangeHRM login page")
    public void the_user_is_on_the_orange_hrm_login_page() {
        ExcelReader.loadSheet(filePath, sheetName);
        DriverManager.getDriver().get("https://opensource-demo.orangehrmlive.com/");
        System.out.println("Navigated to OrangeHRM login page");
    }

    @When("the user enters valid username and password")
    public void the_user_enters_valid_username_and_password() {
        String[] loginData = ExcelReader.getLoginData(1);
        loginPage.enterUsername(loginData[0]);
        loginPage.enterPassword(loginData[1]);
        System.out.println("Entered valid credentials");
    }

    @When("clicks the login button")
    public void clicks_the_login_button() {
        loginPage.clickLogin();
        System.out.println("Clicked login button");
    }

    @Then("the user should be redirected to the dashboard")
    public void the_user_should_be_redirected_to_the_dashboard() {
        String[] loginData = ExcelReader.getLoginData(1);
        loginPage.verifyDashboardIsVisible();
        String actualOutput = loginPage.getLoggedInUser();
        String expectedOutput = loginData[2];
        String result = actualOutput.equalsIgnoreCase(expectedOutput) ? "Test Passed" : "Test Failed";
        ExcelReader.writeResult(1, actualOutput, result);
        System.out.println("Dashboard check: " + result);
    }

    @And("navigates to the Admin tab")
    public void navigates_to_admin_tab() {
        adminPage.goToAdminPage();
        System.out.println("Navigated to Admin tab");
    }

    @Then("the user performs admin search for all Excel rows")
    public void the_user_performs_admin_search_for_all_excel_rows() {
        int totalRows = ExcelReader.getRowCount();
        for (int i = 1; i < totalRows; i++) {
            try {
                String[] searchData = ExcelReader.getSearchData(i);
                if (Arrays.stream(searchData).anyMatch(String::isEmpty)) {
                    System.out.println("Skipping row " + i + " due to missing data.");
                    continue;
                }
                System.out.println("Searching row " + i + ": " + Arrays.toString(searchData));
                adminPage.searchUser(searchData[0], searchData[1], searchData[2], searchData[3]);
                wait.waitUntilVisible(By.xpath("//div[@class='oxd-table-body']"));
            } catch (Exception e) {
                System.err.println("Error in admin search row " + i + ": " + e.getMessage());
                ExcelReader.writeResult(i, "Error", "Fail");
            }
        }
    }

    @When("the user leaves the username field empty and enters a valid password")
    public void the_user_leaves_the_username_field_empty_and_enters_a_valid_password() {
        String[] loginData = ExcelReader.getLoginData(3);
        loginPage.enterUsername("");
        loginPage.enterPassword(loginData[1]);
        System.out.println("Entered password only");
    }

    @Then("a username required message should be displayed")
    public void a_username_required_message_should_be_displayed() {
        loginPage.verifyRequiredMessageDisplayed();
        System.out.println("Username required message verified");
    }

    @When("the user enters a valid username and leaves the password field empty")
    public void the_user_enters_a_valid_username_and_leaves_the_password_field_empty() {
        String[] loginData = ExcelReader.getLoginData(4);
        loginPage.enterUsername(loginData[0]);
        loginPage.enterPassword("");
        System.out.println("Entered username only");
    }

    @Then("a password required message should be displayed")
    public void a_password_required_message_should_be_displayed() {
        loginPage.verifyRequiredMessageDisplayed();
        System.out.println("Password required message verified");
    }

    @When("navigates to the PIM tab")
    public void navigates_to_the_pim_tab() {
        pimPage.goToPIMpage();
        System.out.println("Navigated to PIM tab");
    }

    @When("clicks the Add button")
    public void clicks_the_add_button() {
        pimPage.clickAddButton();
        System.out.println("Clicked Add button");
    }

    @When("enters valid employee details and saves the record")
    public void enters_valid_employee_details_and_saves_the_record() {
        pimPage.addEmployee("ovi", "rajesh", "n", "EMP12345", "ovi@2306");
        System.out.println("Entered employee details and saved");
    }

    @Then("the user should be able to search and find the employee in the records")
    public void the_user_should_be_able_to_search_and_find_the_employee_in_the_records() {
        pimPage.searchEmployee("ovi n");
        System.out.println("Verified employee record in search results");
    }
    
}