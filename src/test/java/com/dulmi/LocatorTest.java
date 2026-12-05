package com.dulmi;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

//import org.openqa.selenium.WindowType;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;




public class LocatorTest{

    public static void main(String[] args) throws InterruptedException{
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://dulmi-portfolio.vercel.app");
        System.out.println("Title: " + driver.getTitle());

        // driver.switchTo().newWindow(WindowType.TAB);
        // driver.get("https://github.com/hasardulmi/dulmi-portfolio");
        // System.out.println("GitHub Title: " + driver.getTitle());

        WebElement name = driver.findElement(By.id("hero-title"));
        System.out.println("Name Element: " + name.getText());

        WebElement badge = driver.findElement(By.className("open"));
        System.out.println("Badge name: " + badge.getText());


        Thread.sleep(3000);
        driver.quit();


    }

}

