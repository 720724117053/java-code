
class ApplicationConfig {

    // Static variables
    static String appName;
    static String version;
    static int maxSessions;

    // Static block
    static {
        appName = "MyApplication";
        version = "2.5";
        maxSessions = 100;

        System.out.println("Configuration Initialized!");
    }

    // Static method to display configuration
    static void displayConfig() {
        System.out.println("Application Name: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Maximum Sessions: " + maxSessions);
    }

    // Static method to check version
    static void checkVersion(String requiredVersion) {

        if (version.equals(requiredVersion)) {
            System.out.println("Version " + requiredVersion + " is supported.");
        } else {
            System.out.println("Version " + requiredVersion + " is not supported.");
        }
    }
}

public class Main {
    public static void main(String[] args) {

        // Display configuration
        ApplicationConfig.displayConfig();

        System.out.println("----------------------");

        // Check version
        ApplicationConfig.checkVersion("2.5");
        ApplicationConfig.checkVersion("3.0");
    }
}
