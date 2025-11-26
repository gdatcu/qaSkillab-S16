package qa16.chapterBonus.pages;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.*;

public class HeadlessPage {

    // --- Selectori Noi ---

    // Panoul din stânga cu detaliile utilizatorului (Poza, Nume, Statistici)
    // Pe Desktop (1920x1080) acesta este o coloană vizibilă în stânga.
    private SelenideElement userDetailsPanel = $(".user_details");

    // Coloana principală cu feed-ul de postări
    // Aceasta ar trebui să fie mereu vizibilă, dar verificăm că nu este acoperită
    private SelenideElement mainNewsFeed = $(".main_column");

    // --- Metode ---

    /**
     * Verifică dacă panoul lateral cu detalii utilizator este vizibil.
     * Acesta este un element cheie al layout-ului Desktop.
     */
    public boolean isUserPanelVisible() {
        return userDetailsPanel.isDisplayed();
    }

    /**
     * Verifică dacă fluxul de știri este vizibil.
     */
    public boolean isNewsFeedVisible() {
        return mainNewsFeed.isDisplayed();
    }
}