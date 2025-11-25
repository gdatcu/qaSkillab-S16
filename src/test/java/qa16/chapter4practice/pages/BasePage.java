package qa16.chapter4practice.pages;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class BasePage {

    // Selectori Header
    private SelenideElement searchInput = $("input[name='q']"); // Din header.php
    private SelenideElement searchDropdown = $(".search_results"); // Dropdown-ul care apare
    private SelenideElement searchResultsFooter = $(".search_results_footer"); // Link-ul "See all results"

    public void searchForUser(String username) {
        searchInput.setValue(username);

        // Așteptăm ca dropdown-ul să apară (Selenide face asta automat la interacțiune,
        // dar aici vrem doar să verificăm vizibilitatea)
        searchDropdown.shouldBe(visible);
    }

    public void selectFirstResult() {
        // Luăm primul rezultat din listă (ignorând footer-ul)
        // Structura poate varia, presupunem un link <a> în dropdown
        $$(".search_results a").first().click();
    }

    public String getCurrentProfileName() {
        // Pe pagina de profil, numele e afișat mare
        return $(".profile_left_col_info").getText();
    }
}