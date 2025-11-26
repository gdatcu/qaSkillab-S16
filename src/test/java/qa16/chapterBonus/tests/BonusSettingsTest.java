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

// Activăm Listener-ul SoftAsserts pentru colectarea erorilor soft assertion în TestNG
@Listeners({ SoftAsserts.class })
public class BonusSettingsTest {

    @Test
    public void checkSettingsForm() {
        // Activăm modul soft assertions în Selenide
        Configuration.assertionMode = AssertionMode.SOFT;

        // Configurare URL de bază
        AppConfig config = AppConfig.getInstance();
        Configuration.baseUrl = config.getBaseUrl();

        // Login (precondiție)
        LoginPage loginPage = new LoginPage();
        loginPage.openPage();
        loginPage.login(config.getValidEmail(), config.getValidPassword());

        // Accesare pagina de setări după login
        open("/settings.php");

        // Verificări soft assertion - testul nu se oprește la prima eroare
        $("input[name='first_name']").shouldHave(value("George-cristian"));
        $("input[name='last_name']").shouldHave(value("Datcu"));
        $("input[name='email']").shouldHave(value("george.datcu@hotmail.com"));
        $("input[name='update_details']").shouldBe(visible);

        System.out.println("Toate verificările au fost executate. Erorile vor fi raportate la final de SoftAsserts.");
    }
}