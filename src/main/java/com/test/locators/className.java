package com.test.locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class className {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.myntra.com/");

        Thread.sleep(3000);

        
        driver.findElement(By.cssSelector("input.desktop-searchBar"))
                .sendKeys("Tshirt");

        driver.findElement(By.cssSelector("a.desktop-submit"))
                .click();
    }

}

