package qa16.chapter4.tests;

import com.codeborne.selenide.Configuration;
import qa16.chapter4.utils.ConfigLoader; // Importăm clasa utilitară
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import qa16.chapter3.pages.LoginPage;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class ProfilePageWithConfigTest {

    @BeforeClass
    public void setupGlobal() {
        // 1. Inițializăm ConfigLoader o singură dată
        ConfigLoader config = ConfigLoader.getInstance();

        // 2. Setăm URL-ul de bază citit din fișierul config.properties
        // Astfel, dacă URL-ul se schimbă, modificăm doar în fișier, nu în toate testele.
        String urlDinFisier = config.getProperty("baseUrl");

        Configuration.baseUrl = urlDinFisier;
        Configuration.timeout = 10000;

        System.out.println("Rulăm testele pe mediul: " + urlDinFisier);
    }

    @Test(priority = 1)
    public void testProfileNameWithConfig() {
        ConfigLoader config = ConfigLoader.getInstance();

        // 3. Login folosind credențialele din fișier
        LoginPage loginPage = new LoginPage();
        loginPage.openPage();

        // Aici este marea schimbare: nu mai scriem email-ul în cod!
        loginPage.login(
                config.getProperty("validEmail"),
                config.getProperty("validPassword")
        );

        // Navigare către Profil
        $("nav a[href*='george']").click();

        // 4. Verificare
        // Putem lua chiar și numele așteptat din config, dacă vrem
        String expectedName = config.getProperty("username");

        $(".top_bar nav a[href*='george']").shouldHave(text(expectedName));

        System.out.println("Profil verificat pentru utilizatorul: " + expectedName);
    }
}