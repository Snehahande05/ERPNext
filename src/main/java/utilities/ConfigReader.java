package utilities;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Reads configuration settings from config.properties and environment variables.
 * Never stores or hardcodes sensitive credentials.
 */
public class ConfigReader {
    private static final Properties properties = new Properties();

    static {
        try (InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new RuntimeException("Unable to find config.properties in classpath");
            }
            properties.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    public static String get(String key) {
        String sysProp = System.getProperty(key);
        if (sysProp != null && !sysProp.isBlank()) {
            return sysProp.trim();
        }
        return properties.getProperty(key, "").trim();
    }

    public static String getBaseUrl() {
        String envUrl = System.getenv("ERPNEXT_BASE_URL");
        if (envUrl != null && !envUrl.isBlank()) {
            return envUrl.trim();
        }
        return get("base.url");
    }

    public static String getDemoEmail() {
        String envEmail = System.getenv("ERPNEXT_EMAIL");
        return envEmail != null ? envEmail.trim() : "";
    }

    public static String getDemoPassword() {
        String envPassword = System.getenv("ERPNEXT_PASSWORD");
        return envPassword != null ? envPassword.trim() : "";
    }

    public static boolean isHeadless() {
        return Boolean.parseBoolean(get("headless"));
    }

    public static int getExplicitWaitSeconds() {
        return Integer.parseInt(get("explicit.wait.seconds"));
    }

    public static int getPageLoadTimeoutSeconds() {
        return Integer.parseInt(get("page.load.timeout.seconds"));
    }
}
