package qa16.chapterBonus.tests;

import com.codeborne.selenide.Configuration;
import org.testng.annotations.BeforeClass;

public class BaseTest {
    @BeforeClass
    public void setupHeadless() {
        // Configurăm browserul Chrome
        Configuration.browser = "chrome";

        // 1. Activăm modul fără interfață grafică (Headless)
        // Acest mod este esențial pentru CI/CD unde nu există monitor
        Configuration.headless = true;

        // 2. CRITIC: Setăm rezoluția pentru a evita layout-ul de mobil
        // Fără această setare, elementele ar putea fi ascunse sub meniul "hamburger"
        Configuration.browserSize = "1920x1080";
    }
}