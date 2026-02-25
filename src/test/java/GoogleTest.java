import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class GoogleTest {
    WebDriver driver;

    @BeforeMethod
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
    }

    @Test
    public void validarTituloGoogle() {
        driver.get("https://www.google.com");

        // Buscamos el cuadro de búsqueda
        WebElement searchBox = driver.findElement(By.name("q"));

        // Escribimos y enviamos
        searchBox.sendKeys("Selenium automation");
        searchBox.submit();

        // Imprimimos el título final para ver que cambió
        System.out.println("El título final es: " + driver.getTitle());
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}