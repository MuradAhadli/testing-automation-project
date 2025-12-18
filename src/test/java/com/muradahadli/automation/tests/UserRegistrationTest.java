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

public class UserRegistrationTest {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/angularpractice/");
    }

    @Test
    public void submitFormSuccessfully() {

        driver.findElement(By.name("name")).sendKeys("Murad");
        driver.findElement(By.name("email")).sendKeys("test@test.com");
        driver.findElement(By.id("exampleInputPassword1")).sendKeys("password");
        driver.findElement(By.id("exampleCheck1")).click();

        WebElement dropdown = driver.findElement(By.id("exampleFormControlSelect1"));
        Select select = new Select(dropdown);
        select.selectByVisibleText("Male");

        driver.findElement(By.id("inlineRadio1")).click();
        driver.findElement(By.name("bday")).sendKeys("25/09/2001");
        driver.findElement(By.cssSelector(".btn-success")).click();

        String successMessage =
                driver.findElement(By.cssSelector(".alert-success")).getText();

        Assert.assertTrue(successMessage.contains("Success"),
                "Form submission failed!");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
