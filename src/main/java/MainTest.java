import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MainTest {
    public static void main(String[] args) {
        // 1. Configura el driver de Chrome automáticamente
        WebDriverManager.chromedriver().setup();

        // 2. Crea la instancia del navegador (abre la ventana)
        WebDriver driver = new ChromeDriver();

        // 3. Le dice al navegador que vaya a Google
        driver.get("https://www.google.com");

        // 4. Imprime el título en la consola para confirmar que entró
        System.out.println("El título es: " + driver.getTitle());

        // 5. Espera 5 segundos (para que te dé tiempo de verlo)
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // 6. Cierra todo
        driver.quit();
    }
}