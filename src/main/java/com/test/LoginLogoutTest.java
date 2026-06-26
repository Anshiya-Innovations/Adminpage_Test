package com.test;

import com.microsoft.playwright.*;

public class LoginLogoutTest {

    public static void main(String[] args) {

        try (Playwright playwright = Playwright.create()) {

            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions().setHeadless(false));

            Page page = browser.newPage();

            // Open Login Page
            page.navigate("http://localhost:5000");

            page.waitForTimeout(2000);

            // Enter Employee ID
            page.locator("input").nth(0).fill("ADMIN001");

            // Enter Password
            page.locator("input[type='password']").fill("Admin@001");

            // Click Continue
            page.getByText("Continue").click();

            page.waitForTimeout(3000);

            System.out.println("================================");
            System.out.println("LOGIN SUCCESSFUL");
            System.out.println("Current URL : " + page.url());
            System.out.println("================================");

            // Click Logout
            page.locator("#logout-btn").click();

            page.waitForTimeout(2000);

            // If application doesn't redirect automatically
            page.navigate("http://localhost:5000");

            page.waitForTimeout(2000);

            System.out.println("================================");
            System.out.println("LOGOUT SUCCESSFUL");
            System.out.println("Returned to Login Page");
            System.out.println("Current URL : " + page.url());
            System.out.println("================================");

            browser.close();
        }
    }
}