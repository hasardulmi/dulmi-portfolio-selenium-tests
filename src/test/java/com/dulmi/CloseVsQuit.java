package com.dulmi;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WindowType;

public class CloseVsQuit {
    public static void main(String[] args) throws InterruptedException{
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://dulmi-portfolio.vercel.app");
        System.out.println("Title: " + driver.getTitle());

        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://github.com/hasardulmi/dulmi-portfolio");
        System.out.println("GitHub Title: " + driver.getTitle());

        
        System.out.println("Title: " + driver.getTitle());

        Thread.sleep(3000);
        driver.close();


    }
    
}
