package qa16.chapter5.tests;

import com.codeborne.selenide.Configuration;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import qa16.chapter5.pages.FilesPage;

import java.io.File;
import java.io.FileNotFoundException;

public class FileDownloadTest {

    @BeforeClass
    public void setup() {
        Configuration.browser = "chrome";
        Configuration.timeout = 10000;
        // Pentru download, uneori este util să setăm folderul,
        // dar Selenide gestionează un folder temporar automat.
        Configuration.downloadsFolder = "build/downloads";
    }

    @Test(description = "Verifică funcționalitatea de download fișiere")
    public void testFileDownload() throws FileNotFoundException {
        // 1. Deschidem pagina
        FilesPage filesPage = new FilesPage();
        filesPage.openPage();

        // 2. Executăm acțiunea de download
        File downloadedFile = filesPage.downloadSampleFile();

        // 3. Verificări
        // Verificăm că fișierul există fizic pe disk
        Assert.assertTrue(downloadedFile.exists(), "Fișierul nu a fost găsit pe disk!");

        // Verificăm numele și extensia
        Assert.assertTrue(downloadedFile.getName().endsWith(".txt"), "Extensia fișierului nu este .txt");
        Assert.assertEquals(downloadedFile.getName(), "sample.txt", "Numele fișierului nu este corect");

        // Putem verifica și lungimea (să nu fie gol)
        Assert.assertTrue(downloadedFile.length() > 0, "Fișierul descărcat este gol!");

        System.out.println("Fișier descărcat cu succes la calea: " + downloadedFile.getAbsolutePath());
    }
}