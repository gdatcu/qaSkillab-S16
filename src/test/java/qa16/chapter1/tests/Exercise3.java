package qa16.chapter1.tests;

import org.testng.annotations.Test;
import static com.codeborne.selenide.Selenide.*;

public class Exercise3 {
    @Test
    public void countInputs() {
        open("https://test.hapifyme.com/login_register.php");

        // $$ returnează o ElementsCollection
        int inputCount = $$("input").size();

        System.out.println("Numărul total de input-uri pe pagină: " + inputCount);
    }
}