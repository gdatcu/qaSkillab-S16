package qa16.chapter1.tests;

import org.testng.annotations.Test;
import static com.codeborne.selenide.Selenide.*;

public class Exercise1 {
    @Test
    public void checkTitle() {
        // Deschidem pagina
        open("https://test.hapifyme.com/login_register.php");

        // Obținem titlul
        String pageTitle = title();
        System.out.println("Titlul paginii este: " + pageTitle);

        // Verificare vizuală în cod (fără assert încă)
        if(pageTitle.equals("Welcome to hapifyMe!")) {
            System.out.println("Titlu corect!");
        }
    }
}