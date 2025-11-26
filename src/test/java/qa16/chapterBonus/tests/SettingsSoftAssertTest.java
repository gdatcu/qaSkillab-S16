package qa16.chapterBonus.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.AssertionMode;
import com.codeborne.selenide.testng.SoftAsserts;
import qa16.chapter4practice.config.AppConfig;
import qa16.chapter3.pages.LoginPage;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

// 1. Adăugăm Listener-ul obligatoriu pentru a colecta erorile la final
@Listeners({ SoftAsserts.class })
public class SettingsSoftAssertTest {

    @Test
    public void validateSettingsForm() {
        // Configurare locală pentru acest test: activăm modul SOFT
        Configuration.assertionMode = AssertionMode.SOFT;
        Configuration.timeout = 8000; // Un mic safety buffer

        // 2. Login folosind Singleton-ul AppConfig și Page Object-ul creat în Cap 4
        LoginPage loginPage = new LoginPage();
        AppConfig config = AppConfig.getInstance();

        loginPage.openPage();
        loginPage.login(config.getValidEmail(), config.getValidPassword());

        // 3. Navigare la Settings
        open(config.getBaseUrl() + "/settings.php");

        // 4. Verificări Multiple (Soft Assertions)

        // Nume -> Verificare Corectă (Trebuie să treacă)
        $("input[name='first_name']").shouldHave(value("George-cristian"));

        // Prenume -> INTRODUCEM O EROARE INTENȚIONATĂ
        // Valoarea reală este "Datcu", noi spunem că așteptăm "Batman"
        // Observați că testul NU se oprește aici!
        $("input[name='last_name']").shouldHave(value("Batman"));

        // Email -> Verificare Corectă (Se execută chiar dacă pasul anterior a eșuat virtual)
        $("input[name='email']").shouldHave(value("george.datcu@hotmail.com"));

        // Buton vizibil -> Verificare Corectă
        $("input[name='update_details']").shouldBe(visible);

        System.out.println("Testul a ajuns la finalul metodei. Listener-ul va raporta erorile acum.");
    }
}