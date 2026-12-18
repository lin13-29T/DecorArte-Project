package Conection;
import java.io.InputStream;
import java.util.Properties;

public class ConfigurationsPropieties{
    private static Properties props = new Properties();

    static {
        try (InputStream input = ConfigurationsPropieties.class.getClassLoader()
                .getResourceAsStream("Conection/configuration.properties")) {
            if (input == null) {
                throw new RuntimeException("No se encontró configuration.properties");
            }
            props.load(input);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String getDriverClass() { return props.getProperty("jdbc.driver.class"); }
    public static String getUrl() { return props.getProperty("jdbc.driver.url"); }
    public static String getUser() { return props.getProperty("jdbc.driver.user"); }
    public static String getPassword() { return props.getProperty("jdbc.driver.password"); }
}
