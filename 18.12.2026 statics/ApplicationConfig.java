
class Configuration {

    static String appName;
    static String version;
    static int maxUsers;

    // Static block executes only once when class loads
    static {
        appName = "Student Management System";
        version = "2.0";
        maxUsers = 100;

        System.out.println("Configuration Loaded");
    }

    static void display() {
        System.out.println("Application: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Maximum Users: " + maxUsers);
    }

    static boolean checkVersion(String requiredVersion) {
        return version.equals(requiredVersion);
    }
}

public class ApplicationConfig {
    public static void main(String[] args) {

        Configuration.display();

        System.out.println("Supports version 2.0: " +
                Configuration.checkVersion("2.0"));

        System.out.println("Supports version 3.0: " +
                Configuration.checkVersion("3.0"));
    }
}
