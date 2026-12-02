package com.dulmi;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UrlTest {
    public static void main(String[] args){
        WebDriver driver = new ChromeDriver();
        driver.get("https://dulmi-portfolio.vercel.app/");
        System.out.println("Title: " + driver.getTitle());
        System.out.println("URL: " +driver.getCurrentUrl());
        driver.quit();
    }
    
}
