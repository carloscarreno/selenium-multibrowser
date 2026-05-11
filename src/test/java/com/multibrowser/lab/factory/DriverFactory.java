package com.multibrowser.lab.factory;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;


public class DriverFactory {

    public static WebDriver createDriver(String browser, boolean headless) {
        switch (browser.toLowerCase()) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                if(headless){
                    chromeOptions.addArguments("--headless=new");
                }
                chromeOptions.addArguments("--start-maximized");
                return new ChromeDriver(chromeOptions);

            case "edge":
               // WebDriverManager.edgedriver().setup(); MS Cambio el dominio de descarga
                System.setProperty("webdriver.edge.driver",
                                   "/home/student/Selenium/driver/msedgedriver");
                // Descarga el driver desde, https://developer.microsoft.com/en-us/microsoft-edge/tools/webdriver/
                EdgeOptions edgeOptions = new EdgeOptions();
                if(headless){
                    edgeOptions.addArguments("--headless=new");
                }
                edgeOptions.addArguments("--start-maximized");
                return new EdgeDriver(edgeOptions);
                //TODO: Hacer la implementacion para soportar firefox
                // sug: import org.openqa.selenium.firefox.FirefoxDriver;
                //      WebDriver driver = new FirefoxDriver();
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                if(headless){
                    firefoxOptions.addArguments("--headless=new");
                }
                firefoxOptions.addArguments("--start-maximized");
                return new FirefoxDriver(firefoxOptions);

            default:
                throw new RuntimeException("Navegador no soportado: " + browser);

        }
    }

}
