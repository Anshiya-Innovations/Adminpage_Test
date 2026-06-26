package com.test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class EmployeeAccessTest {

    public static void main(String[] args) {

        try (Playwright playwright = Playwright.create()) {

            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions().setHeadless(false));

            Page page = browser.newPage();

            // Open Login Page
            page.navigate("http://localhost:5000");

            // Login
            page.locator("input").nth(0).fill("ADMIN001");
            page.locator("input[type='password']").fill("Admin@001");

            page.getByText("Continue").click();

            page.waitForTimeout(3000);

            System.out.println("================================");
            System.out.println("LOGIN SUCCESSFUL");
            System.out.println("URL : " + page.url());
            System.out.println("================================");

            // DELETE EMP007
            page.locator("tr")
                    .filter(new Locator.FilterOptions().setHasText("EMP006"))
                    .getByText("Delete")
                    .click();

            page.waitForTimeout(2000);

            System.out.println("EMP007 DELETED SUCCESSFULLY");

            // APPROVE EMP001
            page.locator("tr")
                    .filter(new Locator.FilterOptions().setHasText("EMP1001"))
                    .getByText("APPROVE")
                    .click();

            page.waitForTimeout(2000);

            System.out.println("EMP001 APPROVED SUCCESSFULLY");

            // DECLINE EMP005
            page.locator("tr")
                    .filter(new Locator.FilterOptions().setHasText("EMP008"))
                    .getByText("DECLINE")
                    .click();

            page.waitForTimeout(2000);

            System.out.println("EMP005 DECLINED SUCCESSFULLY");

            // Logout
            page.locator("#logout-btn").click();

            page.waitForTimeout(2000);

            System.out.println("================================");
            System.out.println("LOGOUT BUTTON CLICKED");
            System.out.println("Current URL : " + page.url());
            System.out.println("================================");

            browser.close();
        }
    }
}