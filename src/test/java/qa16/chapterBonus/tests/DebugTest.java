package qa16.chapterBonus.tests;

import com.codeborne.selenide.logevents.SelenideLogger;
import com.codeborne.selenide.testng.TextReport; // Importul corect pentru TestNG
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import qa16.chapterBonus.pages.DebugTestPage;

// Această linie activează raportarea automată în consolă pentru toate testele din clasă
@Listeners({TextReport.class})
public class DebugTest {

    @BeforeClass
    public void setupConfig() {
        // Opțional: Configurăm raportul să apară și pentru testele care TREC (implicit e doar pentru cele care PICĂ)
        // Această proprietate globală forțează afișarea raportului mereu.
        System.setProperty("selenide.reportOnSuccess", "true");
    }

    @Test(description = "Execută un login complet și generează un raport text în consolă")
    public void testLoginFlowWithReport() {
        // 1. Inițializare
        DebugTestPage page = new DebugTestPage();

        // 2. Execuție Pași
        // Fiecare metodă de aici apelează comenzi Selenide care vor apărea în raport
        page.openLoginPage();

        // Folosim date hardcodate
        page.fillCredentials("george.datcu@hotmail.com", "qazXSW@13");

        page.submitLogin();

        // 3. Verificare
        page.verifyLoginSuccess();

        System.out.println("Test finalizat. Uită-te mai jos în consolă pentru tabelul generat de TextReport:");
    }
}