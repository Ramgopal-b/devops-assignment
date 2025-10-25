package com.assignment2;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class assignment2 {

    WebDriver driver;

    @Parameters({"bname"})
    @Test
    public void browserTest(String bname) throws MalformedURLException, InterruptedException {

        if(bname.equalsIgnoreCase("chrome")) {
            ChromeOptions options = new ChromeOptions();
            driver = new RemoteWebDriver(new URL("http://localhost:4444"), options);
            System.out.println("Connection Established with Chrome Browser");
        } else if(bname.equalsIgnoreCase("firefox")) {
            FirefoxOptions options = new FirefoxOptions();
            driver = new RemoteWebDriver(new URL("http://localhost:4444"), options);
            System.out.println("Connection Established with Firefox Browser");
        } else if(bname.equalsIgnoreCase("edge")) { 
            EdgeOptions options = new EdgeOptions();
            driver = new RemoteWebDriver(new URL("http://localhost:4444"), options);
            System.out.println("Connection Established with Edge Browser");
        } else {
            // Optional: Add a default action or throw an exception for unknown browser names
            throw new IllegalArgumentException("Browser name '" + bname + "' is not supported.");
        }

        Thread.sleep(5000);
        driver.get("https://www.youtube.com");
        Thread.sleep(2000);
        System.out.println("Application Executing Parallelly on " + bname + "!");
        driver.quit();
    }
}