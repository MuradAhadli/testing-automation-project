package com.muradahadli.automation.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CheckboxDropdownAndAlertTest {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("http://qaclickacademy.com/practice.php");
    }

    @Test
    public void validateCheckboxSelectionInAlert() {

        driver.findElement(
                By.cssSelector("#checkbox-example fieldset label:nth-of-type(2) input")
        ).click();

        String selectedOption =
                driver.findElement(
                        By.cssSelector("#checkbox-example fieldset label:nth-of-type(2)")
                ).getText();

        WebElement dropdown =
                driver.findElement(By.id("dropdown-class-example"));
        Select select = new Select(dropdown);
        select.selectByVisibleText(selectedOption);

        driver.findElement(By.name("enter-name"))
                .sendKeys(selectedOption);
        driver.findElement(By.id("alertbtn")).click();

        String alertText = driver.switchTo().alert().getText();

        Assert.assertTrue(
                alertText.contains(selectedOption),
                "Alert text does not contain selected option"
        );

        driver.switchTo().alert().accept();
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
