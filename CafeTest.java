package com.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class CafeTest {

    @Test
    public void cafeManagementTest() {

        WebDriver driver = new ChromeDriver();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.manage().window().maximize();

        try {

            driver.get("C:\\Users\\dell\\eclipse-workspace\\SeleniumTestNG\\src\\main\\java\\Cafe.html");
            
            // Login
            driver.findElement(By.id("username")).sendKeys("admin");
            driver.findElement(By.id("password")).sendKeys("1234");
            driver.findElement(By.xpath("//button[text()='Login']")).click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("menu")));

            Assert.assertTrue(driver.findElement(By.id("menu")).isDisplayed());

            System.out.println("Login Successful");

            // Add Coffee
            driver.findElement(By.xpath("//div[@class='food'][.//h3[text()='Coffee']]//button")).click();
            wait.until(ExpectedConditions.alertIsPresent()).accept();

            // Add Pizza
            driver.findElement(By.xpath("//div[@class='food'][.//h3[text()='Pizza']]//button")).click();
            wait.until(ExpectedConditions.alertIsPresent()).accept();

            // Add Burger
            driver.findElement(By.xpath("//div[@class='food'][.//h3[text()='Burger']]//button")).click();
            wait.until(ExpectedConditions.alertIsPresent()).accept();

            System.out.println("Items Added to Cart");

            // View Cart
            driver.findElement(By.xpath("//button[text()='View Cart']")).click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("cart")));

            Assert.assertTrue(driver.findElement(By.id("cart")).isDisplayed());

            System.out.println("Cart Opened");

            // Apply Coupon
            driver.findElement(By.id("coupon")).sendKeys("CAFE10");

            driver.findElement(By.xpath("//button[text()='Apply Coupon']")).click();

            System.out.println("Coupon Applied");

            // Verify Total
            String total = driver.findElement(By.id("total")).getText();

            System.out.println(total);

            // Proceed to Payment
            driver.findElement(By.xpath("//button[text()='Proceed to Payment']")).click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("payment")));

            // Select GPay
            Select payment = new Select(driver.findElement(By.id("method")));

            payment.selectByValue("GPay");

            // Simulate Payment
            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[text()='Simulate Payment Success']")
            )).click();

            // Verify Bill
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("bill")));

            Assert.assertTrue(driver.findElement(By.id("bill")).isDisplayed());

            String billTotal = driver.findElement(By.id("billTotal")).getText();

            Assert.assertTrue(billTotal.contains("Grand Total"));

            System.out.println("Digital Bill Generated");
            System.out.println(billTotal);

            // Verify Payment Method
            String paymentMethod = driver.findElement(By.id("billPayment")).getText();

            Assert.assertTrue(paymentMethod.contains("GPay"));

            System.out.println("Payment Successful");

            // Loyalty Points
            String points = driver.findElement(By.id("billPoints")).getText();

            System.out.println(points);

            // Track Order
            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@id='bill']//button[text()='Track Order']")
            )).click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("tracking")));

            // Preparing
            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@id='tracking']//button[text()='Update Order Status']")
            )).click();

            Assert.assertEquals(
                driver.findElement(By.id("orderStatus")).getText(),
                "Preparing"
            );

            System.out.println("Order Preparing");

            // Ready for Pickup
            driver.findElement(By.xpath(
                "//div[@id='tracking']//button[text()='Update Order Status']"
            )).click();

            Assert.assertEquals(
                driver.findElement(By.id("orderStatus")).getText(),
                "Ready for Pickup"
            );

            System.out.println("Order Ready for Pickup");

            // Completed
            driver.findElement(By.xpath(
                "//div[@id='tracking']//button[text()='Update Order Status']"
            )).click();

            Assert.assertEquals(
                driver.findElement(By.id("orderStatus")).getText(),
                "Order Completed"
            );

            System.out.println("Order Completed");

            // Logout - visible tracking button
            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@id='tracking']//button[text()='Logout']")
            )).click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login")));

            Assert.assertTrue(driver.findElement(By.id("login")).isDisplayed());

            System.out.println("Logout Successful");

        }
        finally {
            driver.quit();
        }
    }
}