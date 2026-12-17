class ApplicationConfigurationManagement {
    static String appName;
    static String version;
    static int maxSessions;

    static {
        appName = "Student Management System";
        version = "2.0";
        maxSessions = 100;

        System.out.println("Application Configuration Loaded");
    }

    static void displayConfiguration() {
        System.out.println("Application Name: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Maximum Sessions: " + maxSessions);
    }

    static boolean supportsVersion(String v) {
        return version.equals(v);
    }

    public static void main(String[] args) {
        displayConfiguration();

        String checkVersion = "2.0";

        if (supportsVersion(checkVersion)) {
            System.out.println("Version " + checkVersion + " is supported");
        } else {
            System.out.println("Version " + checkVersion + " is not supported");
        }
    }
}