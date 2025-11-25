package qa16.chapter5.pages;

import com.codeborne.selenide.SelenideElement;
import java.io.File;
import java.io.FileNotFoundException;

import static com.codeborne.selenide.Selenide.*;

public class FilesPage {

    // --- Selectori ---
    // Identificăm link-ul de download.
    // În HTML: <a href="sample.txt" download="sample.txt" class="btn">Download Sample File</a>
    // Putem folosi textul sau atributul href.
    private SelenideElement downloadLink = $("a[href='sample.txt']");

    // --- Metode ---

    public void openPage() {
        // Presupunem URL-ul pe baza structurii Testaurant
        open("https://apps.qualiadept.eu/testaurant/files.html");
    }

    /**
     * Descarcă fișierul sample.txt
     * @return Obiectul File descărcat pe disk
     */
    public File downloadSampleFile() throws FileNotFoundException {
        // Metoda .download() din Selenide este foarte puternică:
        // 1. Interceptează request-ul HTTP sau așteaptă fișierul în folderul de download.
        // 2. Returnează un obiect java.io.File pe care îl poți verifica imediat.
        // 3. Aruncă FileNotFoundException dacă descărcarea eșuează după timeout (4s implicit).
        return downloadLink.download();
    }
}