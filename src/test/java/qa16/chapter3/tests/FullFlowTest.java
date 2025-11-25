package qa16.chapter3.tests;

import qa16.chapter3.pages.RegisterPage;
import qa16.chapter3.models.User;
import org.testng.annotations.Test;

public class FullFlowTest {

    @Test
    public void registrationTest() {
        // 1. Pregătire Date (Builder Pattern)
        User newUser = new User.Builder()
                .setFirstName("Test")
                .setLastName("Automated")
                .setEmail("test." + System.currentTimeMillis() + "@hapifyme.com")
                .setPassword("Secret123!")
                .build();

        // 2. Interacțiune (Page Object)
        RegisterPage registerPage = new RegisterPage();

        registerPage.openPage();
        registerPage.clickSignupBtn();
        registerPage.registerUser(newUser);

        // 3. Verificare
        // Putem verifica un mesaj de succes sau redirecționare
        // Selenide va aștepta automat apariția mesajelor!
        registerPage.verifyRegistrationSuccess();
    }
}