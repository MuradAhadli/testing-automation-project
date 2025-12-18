package com.muradahadli.automation.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class AutocompleteTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        driver.get("http://qaclickacademy.com/practice.php");
    }

    @Test
    public void testAutocompleteSelection() {
        WebElement autocompleteInput = driver.findElement(By.id("autocomplete"));
        autocompleteInput.sendKeys("pola");

        // Wait until the value is populated in the suggestions
        wait.until(ExpectedConditions.attributeToBeNotEmpty(autocompleteInput, "value"));

        // Navigate down in the autocomplete dropdown
        autocompleteInput.sendKeys(Keys.DOWN);

        // Print selected value
        System.out.println("Selected autocomplete value: " + autocompleteInput.getAttribute("value"));
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
