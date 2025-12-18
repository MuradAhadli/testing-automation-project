package com.muradahadli.automation.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class WebTableTest {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("http://qaclickacademy.com/practice.php");
    }

    @Test
    public void readTableData() {
        // Locate the table
        WebElement table = driver.findElement(By.id("product"));

        // Get all rows
        List<WebElement> rows = table.findElements(By.tagName("tr"));
        System.out.println("Total rows in the table: " + rows.size());

        // Get number of columns (from header row)
        List<WebElement> headers = rows.get(0).findElements(By.tagName("th"));
        System.out.println("Total columns in the table: " + headers.size());

        // Get data from the second row (index 2, as first row is header)
        List<WebElement> secondRowData = rows.get(2).findElements(By.tagName("td"));
        System.out.println("Second row data:");
        System.out.println("Course: " + secondRowData.get(0).getText());
        System.out.println("Price: " + secondRowData.get(1).getText());
        System.out.println("Other Info: " + secondRowData.get(2).getText());
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
