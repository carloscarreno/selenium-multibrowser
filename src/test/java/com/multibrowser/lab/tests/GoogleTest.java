package com.multibrowser.lab.tests;

import com.multibrowser.lab.base.BaseTest;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class GoogleTest extends BaseTest {

    @BeforeEach
    void init(){
        super.setUp();
    }

    //TODO: Aqui poner tus pruebas automaticas
    @Test
    void testTitlePage() throws InterruptedException {
        //TODO: En realidad falta implementar una comprobacion
        // TODO: Implementar la comprobacion de retorno de "Google" como titulo de la pagina
        //  sug: Usar Assertions de JUnit.
        driver.get(props.getProperty("url-1"));
        Thread.currentThread().sleep(3000);
        System.out.println(driver.getTitle());
        System.out.println("URL:"+props.getProperty("url-1"));
        // Comprobacion
        String valorEsperado ="Google";
        String valorActual = driver.getTitle();
        assertEquals(valorEsperado,valorActual);
    }

    @AfterEach
    void cleanup(){
        super.tearDown();
    }

}
