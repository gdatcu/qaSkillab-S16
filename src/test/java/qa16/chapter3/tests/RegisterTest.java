package qa16.chapter3.tests;

import org.testng.annotations.Test;
import qa16.chapter3.models.User;
import qa16.chapter3.pages.RegisterPage;

public class RegisterTest {

    @Test
    public void registerTest() {
        // PAS 1: Construim obiectul User (Datele)
        User newUser = new User.Builder()
                .setFirstName("Alex")
                .setLastName("Popescu")
                .setEmail("alex.popescu@test.com")
                .setPassword("Parola123!")
                .build();

        // PAS 2: Inițializăm Pagina (Logica UI)
        RegisterPage registerPage = new RegisterPage();
        registerPage.openPage();
        registerPage.clickSignupBtn();

        // PAS 3: Apelăm metoda, pasând obiectul creat
        // Aici codul tău din RegisterPage preia "newUser" și îl introduce în browser
        registerPage.registerUser(newUser);
    }
}
