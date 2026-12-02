package com.dulmi;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigateTitle {
    public static void main(String[] args) throws InterruptedException{
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://dulmi-portfolio.vercel.app");
        System.out.println("Portfolio Title: " + driver.getTitle() );

        driver.get("https://github.com/hasardulmi/dulmi-portfolio");
        System.out.println("GitHub Title: " + driver.getTitle() );

        driver.navigate().back();
        System.out.println("Back Title: " + driver.getTitle());
        
        

        Thread.sleep(3000);
        driver.quit();
        


    }
    
}
