package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class GoogleHomePage {
    WebDriver driver;

    // Localizadores: Aquí definimos dónde están los elementos
    By searchBox = By.name("q");

    // Constructor: Conecta esta página con el navegador del test
    public GoogleHomePage(WebDriver driver) {
        this.driver = driver;
    }

    // Acciones: Lo que el robot "sabe hacer" en esta página
    public void escribirBusqueda(String texto) {
        driver.findElement(searchBox).sendKeys(texto);
    }

    public void enviarBusqueda() {
        driver.findElement(searchBox).submit();
    }
}
