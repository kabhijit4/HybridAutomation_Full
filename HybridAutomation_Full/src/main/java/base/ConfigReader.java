package base;

import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private Properties prop;
    public ConfigReader() {
        try (InputStream input = getClass().getClassLoader().getResourceAsStream("config/config.properties")) {
            prop = new Properties();
            prop.load(input);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public String getBrowser() { return prop.getProperty("browser"); }
    public String getUiBaseUrl() { return prop.getProperty("ui.baseUrl"); }
    public String getApiBaseUrl() { return prop.getProperty("api.baseUrl"); }
    public boolean isHeadless() { return Boolean.parseBoolean(prop.getProperty("headless","false")); }
}
