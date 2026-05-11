package com.multibrowser.lab.tests;

import com.multibrowser.lab.base.BaseTest;
import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class SeleniumWaitTest extends BaseTest {
    // Controlar las esperas
    private WebDriverWait wait;

    // Prepara la configuracion carga driver
    @BeforeEach
    void init(){
        super.setUp();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


    @Test
    void testGoogleSearch() {
        //TODO: Realizar una busqueda en google.com
        driver.get(props.getProperty("url-1"));
        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("q"))
        );
        searchBox.sendKeys("Quien sera el proximo presidente del Peru");
        searchBox.sendKeys(Keys.ENTER);
        wait.until(ExpectedConditions.titleContains("Quien"));
        System.out.println("Título: " + driver.getTitle());
    }

    @Test
    void testElementClickable() {
        //TODO: Realizar un evento de clic sobre el site
        //https://the-internet.herokuapp.com/dynamic_controls
        driver.get(props.getProperty("url-2"));
        WebElement button = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Remove']"))
        );
        button.click();
        WebElement message = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("message"))
        );
        System.out.println("Mensaje: " + message.getText());
    }


    // Cierra la interaccion, driver
    @AfterEach
    void cleanup(){
        super.tearDown();
    }


}
