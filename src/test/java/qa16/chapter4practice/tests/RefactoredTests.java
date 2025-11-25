package qa16.chapter4practice.tests;

import com.codeborne.selenide.Configuration;
import qa16.chapter4practice.config.AppConfig;
import qa16.chapter4practice.pages.BasePage;
import qa16.chapter4practice.pages.LoginPage;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class RefactoredTests {

    @BeforeClass
    public void setupGlobal() {
        // Configurare Selenide
        Configuration.browser = "chrome";
        Configuration.timeout = 10000; // 10 secunde
        Configuration.headless = false; // Vedem browserul

        // Setăm URL-ul de bază o dată
        Configuration.baseUrl = AppConfig.getInstance().getBaseUrl();
    }

    @Test(priority = 1)
    public void testValidLogin() {
        LoginPage loginPage = new LoginPage();
        AppConfig config = AppConfig.getInstance();

        loginPage.open();
        loginPage.login(config.getValidEmail(), config.getValidPassword());

        // Verificare
        // După login, ar trebui să fim pe index.php și să vedem bara de navigare
        $("#search_text_input").shouldBe(visible);

        System.out.println("Login cu succes!");
    }

    @Test(priority = 2, dependsOnMethods = "testValidLogin")
    public void testSearchUser() {
        // Suntem deja logați din testul anterior (Selenide păstrează sesiunea implicit)
        // Dacă nu, am putea re-apela login.

        BasePage commonPage = new BasePage();
        String searchTarget = "George"; // Sau un nume care există în baza de date

        // Acțiune: Căutare
        commonPage.searchForUser(searchTarget);

        // Verificare: Rezultatele conțin textul căutat
        $$(".search_results a").shouldHave(sizeGreaterThan(0));

        // Acțiune: Click pe primul rezultat
        commonPage.selectFirstResult();

        // Verificare: Am ajuns pe pagina de profil
        // URL-ul ar trebui să conțină numele sau pagina să aibă elemente de profil
        $("div .profile_info").shouldBe(visible);

        System.out.println("Căutare și navigare profil cu succes!");
    }
}