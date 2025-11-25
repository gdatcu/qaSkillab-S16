package qa16.chapter3.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import qa16.chapter3.models.User; // Importăm modelul User

import static com.codeborne.selenide.CollectionCondition.texts;
import static com.codeborne.selenide.Selenide.*;

public class RegisterPage {

    // Definim selectorii (opțional, pot fi puși și direct în metodă, dar e mai curat așa)
    private SelenideElement firstNameInput = $("input[name='reg_fname']");
    private SelenideElement lastNameInput = $("input[name='reg_lname']");
    // Definim colecția de span-uri din interiorul mesajului de succes
    private ElementsCollection successMessages = $$(".success-message span");
    // ... restul selectorilor

    public void openPage() {
        open("https://test.hapifyme.com/login_register.php");
    }

    public void clickSignupBtn(){
        // Click pe butonul de login
        $("#signup")
                .click();
    }

    // AICI ESTE METODA TA:
    public void registerUser(User user) {
        // Folosim datele din obiectul 'user' pentru a completa formularul
        firstNameInput.setValue(user.getFirstName());
        lastNameInput.setValue(user.getLastName());
        $("input[name='reg_email']").setValue(user.getEmail());
        $("input[name='reg_email2']").setValue(user.getEmail()); // Confirmare automată
        $("input[name='reg_password']").setValue(user.getPassword());
        $("input[name='reg_password2']").setValue(user.getPassword());

        $("input[name='register_button']").click();
    }

    public void verifyRegistrationSuccess() {
        // Această linie face 3 verificări într-una singură:
        // 1. Că elementele sunt vizibile
        // 2. Că sunt exact 2 elemente
        // 3. Că textele corespund exact (case-sensitive)
        successMessages.shouldHave(texts(
                "You're all set! Go ahead and login!",
                "Please check your email to activate your account."
        ));
    }}