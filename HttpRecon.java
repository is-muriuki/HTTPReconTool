import java.util.Scanner;
import java.util.Map;
import java.util.List;
import java.net.HttpURLConnection;
import java.net.URL;
import java.io.FileWriter;
import java.io.IOException;

public class HttpRecon {

    public static void main(String[] args) {

        FileWriter writer = null;

        try {

            Scanner input = new Scanner(System.in);

            System.out.println("================================");
            System.out.println("        HTTP Recon Tool        ");
            System.out.println("================================");

            System.out.print("Enter target website: ");
            String target = input.nextLine();

            System.out.println("\nTarget: " + target);
            System.out.println("Starting recon...\n");

            URL url = new URL(target);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            int responseCode = connection.getResponseCode();
            System.out.println("Response Code: " + responseCode);

            writer = new FileWriter("recon_report.txt");
            writer.write("HTTP Recon Report\n");
            writer.write("Target: " + target + "\n");
            writer.write("Response Code: " + responseCode + "\n");
            writer.write("----------------------------\n");

            Map<String, List<String>> headers = connection.getHeaderFields();

            System.out.println("\n--- Headers Found ---\n");
            writer.write("\n--- Headers Found ---\n");

            for (Map.Entry<String, List<String>> header : headers.entrySet()) {
                System.out.println(header.getKey() + ": " + header.getValue());
                writer.write(header.getKey() + ": " + header.getValue() + "\n");
            }

            System.out.println("\n--- Security Header Check ---\n");
            writer.write("\n--- Security Header Check ---\n");

            String[] securityHeaders = {
                "X-Frame-Options",
                "X-XSS-Protection",
                "Strict-Transport-Security",
                "Content-Security-Policy",
                "X-Content-Type-Options"
            };

            for (String secHeader : securityHeaders) {
                if (headers.containsKey(secHeader)) {
                    System.out.println("[PRESENT]  " + secHeader);
                    writer.write("[PRESENT]  " + secHeader + "\n");
                } else {
                    System.out.println("[MISSING]  " + secHeader + " --> VULNERABLE");
                    writer.write("[MISSING]  " + secHeader + " --> VULNERABLE\n");
                }
            }

            connection.disconnect();

            System.out.println("\n================================");
            System.out.println("Recon complete!");
            System.out.println("Report saved to recon_report.txt");
            System.out.println("================================");

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

        } finally {

            try {
                if (writer != null) {
                    writer.close();
                }
            } catch (IOException e) {
                System.out.println("Could not close report file.");
            }

        }

    }

}
