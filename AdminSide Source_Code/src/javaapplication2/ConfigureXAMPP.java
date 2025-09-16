package javaapplication2;
import java.io.IOException;

public class ConfigureXAMPP {

    public static void main(String[] args) {
        try {
            // Change XAMPP port
            changeXAMPPPort("3309");

            // Allow remote access in Apache configuration
            allowRemoteAccess();

            // Restart Apache
            restartApache();

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }

    private static void changeXAMPPPort(String newPort) throws IOException, InterruptedException {
        String xamppPath = "C:\\xampp";  // Replace with your XAMPP installation path
        String httpdConfPath = xamppPath + "\\apache\\conf\\httpd.conf";

        // Update Listen directive to change the port
        String listenConfig = "\nListen " + newPort + "\n";
        executeCommand("powershell", "Add-Content", httpdConfPath, listenConfig);
        System.out.println("XAMPP port changed to " + newPort);
    }

    private static void allowRemoteAccess() throws IOException, InterruptedException {
        String xamppPath = "C:\\xampp";  // Replace with your XAMPP installation path
        String httpdConfPath = xamppPath + "\\apache\\conf\\httpd.conf";

        // Allow remote access configuration
        String remoteAccessConfig = "\n<Directory \"" + xamppPath + "/htdocs\">\n" +
                                    "    AllowOverride All\n" +
                                    "    Require all granted\n" +
                                    "</Directory>\n";
        executeCommand("powershell", "Add-Content", httpdConfPath, remoteAccessConfig);
        System.out.println("Remote access configuration added to Apache.");
    }

    private static void restartApache() throws IOException, InterruptedException {
        // Restart Apache
        executeCommand("net", "stop", "Apache2.4");
        executeCommand("net", "start", "Apache2.4");
        System.out.println("Apache restarted.");
    }

    private static void executeCommand(String... command) throws IOException, InterruptedException {
        ProcessBuilder processBuilder = new ProcessBuilder(command);
        Process process = processBuilder.start();
        int exitCode = process.waitFor();

        if (exitCode == 0) {
            System.out.println("Command executed successfully.");
        } else {
            System.out.println("Failed to execute command. Exit code: " + exitCode);
        }
    }
}
