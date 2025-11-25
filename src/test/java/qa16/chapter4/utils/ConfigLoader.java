package qa16.chapter4.utils;

import java.util.Properties;
import java.io.InputStream;

public class ConfigLoader {

    // 1. Instanța statică unică (privată)
    private static ConfigLoader instance;
    private Properties properties;

    // 2. Constructor privat (nimeni nu poate face new ConfigLoader())
    private ConfigLoader() {
        properties = new Properties();
        try (InputStream input = getClass().getClassLoader().getResourceAsStream("config.properties")) {
            if (input == null) {
                System.out.println("Sorry, unable to find config.properties");
                return;
            }
            properties.load(input);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    // 3. Metoda publică statică de acces
    public static ConfigLoader getInstance() {
        if (instance == null) {
            instance = new ConfigLoader();
        }
        return instance;
    }

    public String getProperty(String key) {
        return properties.getProperty(key);
    }
}

