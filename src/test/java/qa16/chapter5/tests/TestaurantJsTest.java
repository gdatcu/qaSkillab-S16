package qa16.chapter5.tests;

import com.codeborne.selenide.Configuration;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import qa16.chapter5.pages.ModalsPage;
import static com.codeborne.selenide.Condition.visible;

public class TestaurantJsTest {

    @BeforeClass
    public void setup() {
        Configuration.browser = "chrome";
        Configuration.timeout = 5000;
        // Asigurăm o fereastră standard pentru ca scroll-ul să aibă sens
        Configuration.browserSize = "1366x768";
    }

    @Test(priority = 1, description = "Scenariul 1: JS Click (Forțat)")
    public void testJsClick() {
        ModalsPage page = new ModalsPage();
        page.openPage();

        // Executăm click-ul cu JS
        // Dacă metoda nu arunca excepție și trece de confirm(), înseamnă că a funcționat
        page.clickAlertWithJs();

        System.out.println("JS Click a funcționat și alerta a fost închisă.");
    }

    @Test(priority = 2, description = "Scenariul 2: JS Scroll")
    public void testJsScroll() {
        ModalsPage page = new ModalsPage();
        page.openPage();

        // Înainte de scroll, footer-ul ar putea să nu fie vizibil (depinde de rezoluție)
        // Executăm scroll până jos
        page.scrollToBottom();

        // Verificăm că footer-ul a devenit vizibil în viewport
        page.getFooter().shouldBe(visible);

        System.out.println("Scroll executat cu succes, footer-ul este vizibil.");
    }
}