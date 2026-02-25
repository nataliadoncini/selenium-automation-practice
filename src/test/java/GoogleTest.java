import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.GoogleHomePage;

public class GoogleTest {
    WebDriver driver;

    @BeforeMethod
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
    }


    @Test
    public void validarBusquedaProfesional() {
        // 1. Navegar a Google
        driver.get("https://www.google.com");

        // 2. CREAR EL OBJETO DE LA PÁGINA (Aquí es donde conectamos todo)
        GoogleHomePage google = new GoogleHomePage(driver);

        // 3. USAR LOS MÉTODOS QUE CREASTE (¡Mucho más limpio!)
        google.escribirBusqueda("Page Object Model con Selenium");
        google.enviarBusqueda();

        System.out.println("Test ejecutado con arquitectura POM exitosamente.");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}