package qa16.chapter2.tests;

import org.testng.annotations.Test;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class HapifyPostTest {

    @Test
    public void createPostTest() {
        // Login (presupunem că avem această parte sau folosim cookie-uri)
        open("https://test.hapifyme.com/login_register.php");
        $("input[name='log_email']").setValue("george.datcu@hotmail.com");
        $("input[name='log_password']").setValue("qazXSW@13");
        $("input[name='login_button']").click();

        // Verificăm că am ajuns pe Home
        $(".main_column").shouldBe(visible);

        String uniquePostText = "Hello Selenide " + System.currentTimeMillis();

        // Scriem postarea
        $("textarea[name='post_text']").setValue(uniquePostText);

        // Click pe Post
        $("#post_button").click();

        // PARTEA MAGICĂ:
        // Selenide va aștepta automat până când o postare care conține textul nostru apare.
        // Nu avem nevoie de Thread.sleep sau WebDriverWait complex.

        // Căutăm în zona de postări, primul element care conține textul nostru
        $(".posts_area").shouldHave(text(uniquePostText));

        // Alternativ, verificăm că elementul specific a apărut în DOM
        // $$ returnează o colecție, luăm primul element vizibil cu textul respectiv
        $$(".status_post").findBy(text(uniquePostText)).shouldBe(visible);
    }
}
