package com.dulmi;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;

import java.util.List;


public class TabsTest {
    public static void main(String[] args) throws InterruptedException{
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://dulmi-portfolio.vercel.app");
        System.out.println("Title: " + driver.getTitle());

        WebElement name = driver.findElement(By.id("hero-title"));
        System.out.println("Name is: " + name.getText());

        WebElement badge = driver.findElement(By.className("open"));
        System.out.println("Badge Name is: " + badge.getText());

        List<WebElement> tabs = driver.findElements(By.cssSelector(".links a"));
        System.out.println ("Tabs count is: " + tabs.size());

        for(WebElement tab : tabs){
            System.out.println(tab.getText());
        }

        Thread.sleep(3000);
        driver.quit();

    }
}
