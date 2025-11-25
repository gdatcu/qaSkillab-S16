package qa16.chapter3.pages;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;

public class ProfilePage {

    // Selectori

    // 1. Numele nu e în stânga, îl luăm din bara de navigare pentru validare
    private SelenideElement profileNameNav = $("nav a[href*='george']");

    // 2. Butonul care deschide fereastra modală "Post Something"
    private SelenideElement openModalBtn = $("input[value='Post Something']");

    // 3. Textarea din modal (Name este corect)
    private SelenideElement postTextarea = $("textarea[name='post_body']");

    // 4. Butonul de POST (Este <button>, nu <input>! Folosim ID-ul unic)
    private SelenideElement submitPostBtn = $("#submit_profile_post");

    // Metode
    public String getProfileName() {
        return profileNameNav.text();
    }

    public void verifyProfileName(String expectedName) {
        // Verificare
        profileNameNav.shouldHave(text(expectedName));
    }

    public void goToProfile() {
        // Navigare către Profil
        profileNameNav.click();
    }

    public void createProfilePost(String message) {
        // 1. Deschidem modalul
        openModalBtn.click();

        // 2. Scriem mesajul (Selenide așteaptă automat ca modalul să fie vizibil)
        postTextarea.setValue(message);

        // 3. Trimitem
        submitPostBtn.click();
    }
}