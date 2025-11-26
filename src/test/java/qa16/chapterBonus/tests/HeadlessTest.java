package qa16.chapterBonus.tests;

import qa16.chapter4practice.config.AppConfig;
import qa16.chapter3.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import qa16.chapterBonus.pages.HeadlessPage;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

// Moștenim din BaseTest pentru a prelua configurarea Headless (rezoluția 1920x1080)
public class HeadlessTest extends BaseTest {

    @Test(description = "Verifică structura layout-ului Desktop în mod Headless")
    public void testDesktopStructureInHeadless() {
        // 1. Login (Precondiție)
        AppConfig config = AppConfig.getInstance();
        LoginPage loginPage = new LoginPage();

        loginPage.openPage(); // Metoda open() din LoginPage
        loginPage.login(config.getValidEmail(), config.getValidPassword());

        // Așteptăm încărcarea paginii principale
        // ".user_details" este panoul din stânga care apare doar după login
        $(".user_details").shouldBe(visible);

        // 2. Verificări de Layout cu noul Page Object
        HeadlessPage headlessPage = new HeadlessPage();

        // Verificăm că panoul lateral (User Details) este vizibil
        // Acesta confirmă că avem suficientă lățime de ecran pentru a afișa coloanele laterale
        Assert.assertTrue(headlessPage.isUserPanelVisible(),
                "Eroare: Panoul de detalii utilizator (stânga) nu este vizibil!");

        // Verificăm că feed-ul principal este vizibil
        Assert.assertTrue(headlessPage.isNewsFeedVisible(),
                "Eroare: Feed-ul de știri nu este vizibil!");

        System.out.println("Test Headless reușit: Layout-ul cu coloane (User Panel + Feed) este afișat corect.");
    }
}