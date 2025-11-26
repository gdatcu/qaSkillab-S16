package qa16.chapter5.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import qa16.chapter5.pages.LoginPage;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class AllureReportTest {

    @BeforeClass
    public void globalSetup() {
        Configuration.baseUrl = "https://test.hapifyme.com";
        Configuration.timeout = 5000; // 5 secunde
        // Opțional: Setăm folderul unde se salvează screenshot-urile
        Configuration.reportsFolder = "build/reports/tests";
    }

    @BeforeMethod
    public void setupListener() {
        // --- CONCEPTUL CHEIE ---
        // Atașăm listener-ul Allure la Selenide.
        // "screenshots(true)" -> Face screenshot automat la fiecare pas care eșuează
        // "savePageSource(true)" -> Salvează HTML-ul paginii la eroare
        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide().screenshots(true).savePageSource(true));
    }

    @Test(priority = 1, description = "Test Login Pozitiv - Generează pași în raport")
    public void testLoginSuccess() {
        LoginPage page = new LoginPage();

        // Toate aceste acțiuni vor apărea frumos în raportul Allure
        page.openPage();
        page.login("george.datcu@hotmail.com", "qazXSW@13");
        page.checkLoginSuccess();
    }

    @Test(priority = 2, description = "Test Login Eșuat Intenționat - Generează Screenshot")
    public void testLoginFailureDemo() {
        LoginPage page = new LoginPage();
        page.openPage();

        // Introducem date greșite
        page.login("email_gresit@test.com", "ParolaGresita");

        // Încercăm să verificăm un element care NU va apărea (pentru că login-ul a eșuat)
        // Această linie va cauza eșecul testului după 5 secunde.
        // REZULTAT AȘTEPTAT:
        // 1. Testul pică.
        // 2. În consolă vezi link-ul către screenshot: "Screenshot: file:/.../build/reports/tests/..."
        // 3. În raportul Allure, pasul este marcat cu roșu și are screenshot atașat.
        $(".main_column").shouldBe(visible);
    }
}