package com.muradahadli.automation.tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RoleBasedLoginAndCheckoutTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        driver.get("https://rahulshettyacademy.com/loginpagePractise/");
    }

    @Test
    public void loginAsConsultantAndCheckoutProducts() {

        driver.findElement(By.name("username"))
                .sendKeys("rahulshettyacademy");
        driver.findElement(By.id("password"))
                .sendKeys("learning");

        driver.findElement(By.cssSelector(".customradio:nth-child(2)")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("okayBtn")));
        driver.findElement(By.id("okayBtn")).click();

        WebElement roleDropdown =
                driver.findElement(By.cssSelector("select.form-control"));
        Select select = new Select(roleDropdown);
        select.selectByValue("consult");

        driver.findElement(By.id("terms")).click();
        driver.findElement(By.id("signInBtn")).click();

        wait.until(ExpectedConditions
                .visibilityOfElementLocated(By.partialLinkText("Checkout")));

        List<WebElement> addToCartButtons =
                driver.findElements(By.cssSelector(".card-footer .btn-info"));

        for (WebElement button : addToCartButtons) {
            button.click();
        }

        driver.findElement(By.partialLinkText("Checkout")).click();

    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
