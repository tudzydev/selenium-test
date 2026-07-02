package com.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class TestDriver {
    public static void main(String[] args){

        WebDriver driver = null;
        ChromeOptions options = new ChromeOptions();

        String os = System.getProperty("os.name").toLowerCase();
        String bravePath = "";
        if (os.contains("win")) {
            bravePath = "C:\\Program Files\\BraveSoftware\\Brave-Browser\\Application\\brave.exe";
        } else if (os.contains("mac")) {
            bravePath = "/Applications/Brave Browser.app/Contents/MacOS/Brave Browser";
        } else {
            bravePath = "/usr/bin/brave-browser";
        }

        options.setBinary(bravePath);
        System.setProperty("wdm.chromeBinary", bravePath);

        String braveVersion = getBrowserVersion(bravePath);
        if (braveVersion != null && !braveVersion.isEmpty()) {
            WebDriverManager.chromedriver().browserVersion(braveVersion).setup();
        } else {
            WebDriverManager.chromedriver().setup();
        }

        driver = new ChromeDriver(options);
        driver.get("https://www.yahoo.com");
        
        WebElement search_box = driver.findElement(By.id("ybar-sbq"));
        search_box.sendKeys("NPRU");
        
        WebElement btn_search = driver.findElement(By.id("ybar-search"));
        btn_search.click();    
        
        driver.close();

    }

    private static String getBrowserVersion(String bravePath) {
        try {
            Process process = new ProcessBuilder(bravePath, "--version").start();
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line = reader.readLine();
            if (line != null) {
                String version = line.replaceAll("[^0-9.]", "").trim();
                if (version.contains(".")) {
                    return version.split("\\.")[0];
                }
            }
        } catch (Exception e) {
            // Fallback
        }
        return null;
    }
}
