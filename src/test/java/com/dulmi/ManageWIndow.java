package com.dulmi;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ManageWIndow {
    public static void main(String[] args) throws InterruptedException{
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize(); //to_get_maximize_screen
        driver.get("https://dulmi-portfolio.vercel.app");
        System.out.println("Title: " + driver.getTitle());


        Thread.sleep(3000);
        driver.quit();

    }
    
}
