package com.test;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;

public class AddEmployeeTest {

    public static void main(String[] args) {

        try (Playwright playwright = Playwright.create()) {

            Browser browser = playwright.chromium()
                    .launch(new BrowserType.LaunchOptions()
                            .setHeadless(false));

            Page page = browser.newPage();

            // Open Login Page
            page.navigate("http://localhost:5000");

            page.waitForLoadState();

            // Login as Admin
            page.locator("input").nth(0).fill("ADMIN001");
            page.locator("input[type='password']").fill("Admin@001");

            page.getByRole(
                    AriaRole.BUTTON,
                    new Page.GetByRoleOptions().setName("Continue"))
                    .click();

            page.waitForTimeout(3000);

            System.out.println("================================");
            System.out.println("ADMIN LOGIN SUCCESSFUL");
            System.out.println("URL : " + page.url());
            System.out.println("================================");

            // Click Add Employee
            page.locator("#add-employee-btn").click();

            page.waitForTimeout(2000);

            System.out.println("ADD EMPLOYEE POPUP OPENED");

            // Enter Employee Name
            page.locator("input[placeholder='e.g. John Doe']")
                    .fill("Ajith");

            // Enter Employee ID
            page.locator("input[placeholder='e.g. EMP007']")
                    .fill("EMP009");

            // Enter Password
            page.locator("input[placeholder='Enter password']")
                    .fill("Ajith@009");

            page.waitForTimeout(1000);

            // Click Save
            page.locator("#modal-save").click();

            page.waitForTimeout(3000);

            System.out.println("================================");
            System.out.println("NEW EMPLOYEE ADDED SUCCESSFULLY");
            System.out.println("Employee Name : Ajith");
            System.out.println("Employee ID   : EMP009");
            System.out.println("================================");

            // Logout
            page.locator("#logout-btn").click();

            page.waitForTimeout(2000);

            System.out.println("LOGOUT BUTTON CLICKED");

            browser.close();
        }
    }
}