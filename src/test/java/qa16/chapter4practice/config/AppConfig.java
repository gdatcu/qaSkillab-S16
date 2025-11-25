package qa16.chapter4practice.config;

public class AppConfig {

    // Instanța unică
    private static AppConfig instance;

    // Datele de configurare hardcodate pentru simplitate (sau citite din fișier)
    private final String baseUrl = "https://test.hapifyme.com";
    private final String validEmail = "george.datcu@hotmail.com";
    private final String validPassword = "qazXSW@13"; // Înlocuiește cu parola reală

    // Constructor privat
    private AppConfig() {}

    // Metoda de acces publică (Lazy Initialization)
    public static AppConfig getInstance() {
        if (instance == null) {
            instance = new AppConfig();
        }
        return instance;
    }

    // Getteri
    public String getBaseUrl() {
        return baseUrl;
    }

    public String getValidEmail() {
        return validEmail;
    }

    public String getValidPassword() {
        return validPassword;
    }
}

