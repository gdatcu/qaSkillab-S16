package qa16.chapter3.tests;

import com.codeborne.selenide.Configuration;
import org.testng.annotations.Test;
import qa16.chapter3.pages.LoginPage;
import qa16.chapter3.pages.ProfilePage;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class ProfilePageTest {

    @Test(priority = 1)
    public void testProfileNameIsCorrect() {
        // --- PARTEA 1: PREGĂTIRE (SETUP) ---
        // Configurare directă (Hardcodată)
        Configuration.baseUrl = "https://test.hapifyme.com";
        Configuration.timeout = 10000;

        // Login (Instanțiem și folosim LoginPage pentru fiecare test)
        LoginPage loginPage = new LoginPage();
        loginPage.openPage();

        // Folosim direct string-uri pentru email și parolă
        loginPage.login("george.datcu@hotmail.com", "qazXSW@13");

        // Navigare către Profil (click pe numele din bara de sus)
        $("nav a[href*='george']").click();


        // --- PARTEA 2: TESTUL PROPRIU-ZIS ---
        ProfilePage profilePage = new ProfilePage();

        // Verificăm că numele din bara de navigare este cel așteptat
        String expectedName = "George-cristian";

        profilePage.verifyProfileName(expectedName);

        System.out.println("Nume profil verificat cu succes: " + expectedName);
    }

    @Test(priority = 2)
    public void testCreateProfilePost() {
        // --- PARTEA 1: PREGĂTIRE (SETUP - REPETAT) ---
        // Fiind teste independente, trebuie să ne logăm din nou
        Configuration.baseUrl = "https://test.hapifyme.com";
        Configuration.timeout = 10000;

        LoginPage loginPage = new LoginPage();
        ProfilePage profilePage = new ProfilePage();

        loginPage.openPage();
        // Folosim direct string-uri pentru email și parolă
        loginPage.login("george.datcu@hotmail.com", "qazXSW@13");

        // Navigare către Profil
        profilePage.goToProfile();

        // --- PARTEA 2: TESTUL PROPRIU-ZIS ---

        // Generăm un mesaj unic
        String postMessage = "Hello Selenide " + System.currentTimeMillis();

        // Acțiune: Creăm postarea folosind metoda din pagina de profil
        profilePage.createProfilePost(postMessage);

        // Verificare: Căutăm mesajul în feed
        $(".posts_area").shouldHave(text(postMessage));

        System.out.println("Postarea a apărut în feed: " + postMessage);
    }
}