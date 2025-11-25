package qa16.chapter5.tests;

import com.codeborne.selenide.Configuration;
import org.testng.Assert;
import org.testng.annotations.Test;
import qa16.chapter3.pages.LoginPage;
import qa16.chapter5.pages.UploadPage;

public class UploadTest {

    @Test(priority = 1, description = "Verifică upload-ul și decuparea unei poze de profil")
    public void testProfilePictureUpload() {
        // 1. SETUP
        Configuration.baseUrl = "https://test.hapifyme.com";
        Configuration.timeout = 10000;

        LoginPage loginPage = new LoginPage();
        loginPage.openPage();
        loginPage.login("george.datcu@hotmail.com", "qazXSW@13");

        // 2. TEST
        UploadPage uploadPage = new UploadPage();
        uploadPage.openPage();

        // Asigură-te că 'avatar.jpg' există în src/test/resources!
        String fileName = "avatar.jpg";

        // Execută fluxul complet (Upload + Crop)
        uploadPage.uploadProfilePicture(fileName);

        // 3. VERIFICARE
        // Verificăm că fereastra de crop a dispărut (semn că Save a funcționat)
        boolean finished = uploadPage.isCropFinished();
        Assert.assertTrue(finished, "Fereastra de crop nu a dispărut după salvare!");

        System.out.println("Imaginea a fost decupată și salvată cu succes.");
    }
}