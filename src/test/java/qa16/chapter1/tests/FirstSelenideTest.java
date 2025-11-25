package qa16.chapter1.tests;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import static com.codeborne.selenide.Selenide.*;

public class FirstSelenideTest {

    @Test
    public void openHapifyMe() {
        // Configurarea browserului (opțional, implicit e Chrome)
        // Configuration.browser = "firefox";
        // Configuration.headless = false;

        // Navigare - Driverul este lansat automat aici!
        open("https://test.hapifyme.com/login_register.php");

        // Găsirea unui element (fără a interacționa încă)
        // Folosind selector CSS (String)
        $("#emailId");

        // Folosind selector By (Selenium style)
        $(By.name("log_email"));
    }
}


