package qa16.chapter4.tests;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;
import org.testng.annotations.Test;

public class RefactoredRegisterTest {

    @Test
    public void newRegisterTest() {
        open("https://test.hapifyme.com/login_register.php");
        // Click pe butonul de login
        $("#signup").click();

        // Interacțiuni directe și curate
        $("input[name='reg_fname']").setValue("New");
        $("input[name='reg_lname']").setValue("User");
        $("input[name='reg_email']").setValue("new@test.com");
        $("input[name='reg_email2']").setValue("new@test.com");
        $("input[name='reg_password']").setValue("Pass123");
        $("input[name='reg_password2']").setValue("Pass123");

        // Click inteligent (așteaptă să fie clickable)
        $("input[name='register_button']").click();

        // Aserțiune fluentă (așteaptă apariția elementului)
        // Verificăm un scenariu pozitiv - mesaj de succes (dacă există în DOM)
        // Sau unul negativ dacă datele sunt invalide
        $("#second").shouldBe(visible); // Rămânem pe formularul de register
    }
}

