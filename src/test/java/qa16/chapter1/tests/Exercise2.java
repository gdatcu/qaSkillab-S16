package qa16.chapter1.tests;

import org.testng.annotations.Test;
import static com.codeborne.selenide.Selenide.*;

public class Exercise2 {
    @Test
    public void fillRegistrationForm() {
        open("https://test.hapifyme.com/login_register.php");
        // Click pe butonul de login

        $("#signup").click();
        // Completare câmpuri
        $("input[name='reg_fname']").setValue("QA");
        $("input[name='reg_lname']").setValue("Student");
        $("input[name='reg_email']").setValue("qa.student@example.com");
        $("input[name='reg_email2']").setValue("qa.student@example.com");
        $("input[name='reg_password']").setValue("SecurePass123");
        $("input[name='reg_password2']").setValue("SecurePass123");

        // Pauză scurtă doar pentru a vedea vizual (nu folosiți în prod!)
        sleep(3000);
    }
}