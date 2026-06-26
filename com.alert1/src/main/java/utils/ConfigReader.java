package utils;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

    private static Properties prop;

    public static void loadConfig() {
        try {
            String path = System.getProperty("user.dir") +
                    "/src/test/resources/config.properties";

            FileInputStream fis = new FileInputStream(path);

            prop = new Properties();
            prop.load(fis);

        } catch (Exception e) {
            System.out.println("Config file not loaded");
        }
    }

    public static String getProperty(String key) {
        return prop.getProperty(key);
    }
}