package qa16.chapter5.pages;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ClickOptions;
import static com.codeborne.selenide.Selenide.*;

public class ModalsPage {

    // --- Selectori ---
    // Butonul care deschide alerta (pentru exemplul de Click JS)
    private SelenideElement alertButton = $("#alert-btn");

    // Footer-ul paginii (pentru exemplul de Scroll JS)
    private SelenideElement footer = $(".site-footer");


    // --- Metode de Acțiune ---

    public void openPage() {
        open("https://apps.qualiadept.eu/testaurant/modals.html");
    }

    /**
     * Scenariul 1: Click folosind JavaScript
     * Util când elementul este acoperit sau Selenium standard nu răspunde.
     */
    public void clickAlertWithJs() {
        // Opțiunea 1: Metoda nativă Selenide pentru click JS (Recomandată)
        alertButton.click(ClickOptions.usingJavaScript());

        // Opțiunea 2 (Manuală - pentru demonstrație):
        // executeJavaScript("arguments[0].click();", alertButton);

        // Gestionăm alerta nativă a browserului care apare imediat după click
        confirm();
    }

    /**
     * Scenariul 2: Scroll folosind JavaScript
     * Util pentru a ajunge rapid la baza paginii.
     */
    public void scrollToBottom() {
        // Executăm script JS pur pe obiectul 'window'
        executeJavaScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    // Getter pentru footer pentru a face aserțiuni în test
    public SelenideElement getFooter() {
        return footer;
    }
}