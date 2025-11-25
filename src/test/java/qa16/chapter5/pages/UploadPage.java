package qa16.chapter5.pages;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebElementCondition;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class UploadPage {
    WebElementCondition clickable = and("clickable", visible, enabled);

    // --- Pasul 1: Selectare Fișier ---
    private SelenideElement fileInput = $("input[type='file']");
    // Butonul 'Submit' din primul formular (înainte de crop)
    private SelenideElement startUploadBtn = $("input[type='submit'][value='Submit']");

    // --- Pasul 2: Decupare (Jcrop) ---
    // Containerul principal care apare doar când trebuie să decupăm
    private SelenideElement croppingContainer = $("#CroppingContainer");

    // Butonul "Save" din formularul de crop
    // Identificat unic prin valoare, deoarece este într-un div specific #CropImageForm
    private SelenideElement saveCropBtn = $("input[type='submit'][value='Save']");


    public void openPage() {
        open("https://test.hapifyme.com/upload.php");
    }

    /**
     * Flux complet: Upload -> Submit -> Save Crop
     */
    public void uploadProfilePicture(String fileName) {
        // 1. Încărcăm fișierul din classpath
        fileInput.uploadFromClasspath(fileName);

        // 2. Apăsăm Submit pentru a trimite poza la server
        startUploadBtn.click();

        // 3. Gestionăm Decuparea (Jcrop)
        // Așteptăm ca zona de decupare să devină vizibilă
        if (croppingContainer.shouldBe(visible).exists()) {

            // Jcrop selectează automat o zonă centrală de obicei.
            // Putem da click direct pe Save.
            saveCropBtn.shouldBe(clickable).click();
        }
    }

    /**
     * Verificăm dacă procesul s-a terminat.
     * De obicei, după Save, containerul de crop dispare sau suntem redirecționați.
     */
    public boolean isCropFinished() {
        return croppingContainer.should(disappear).is(hidden);
    }
}