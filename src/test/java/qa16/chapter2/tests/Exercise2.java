package qa16.chapter2.tests;

import org.testng.annotations.Test;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class Exercise2 {

    @Test
    public void negativeValidation() {
        // ... pașii de login ...
        open("https://test.hapifyme.com/login_register.php");

        // Folosim selectori CSS simpli bazați pe atributul 'name'
        $("input[name='log_email']").setValue("george.datcu@hotmail.com");
        $("input[name='log_password']").setValue("qazXSW@13");

        // Click pe butonul de login
        $("input[name='login_button']").click();

        open("https://test.hapifyme.com/settings.php");

        // Verificăm că butonul "Close Account" este vizibil (sanity check)
        $("#close_account").shouldBe(visible);

        // Verificăm că un element fictiv nu există
        $("#admin_panel_super_secret").shouldNot(exist);
    }
}
