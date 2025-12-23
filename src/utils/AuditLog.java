package utils;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

/**
 * Logs system events (order placement, stock updates, errors).
 *
 * WARNING:
 * - Log file may grow large over time.
 * TODO:
 * - Add log rotation or date-based files for scalability.
 */
public class AuditLog {

    private static final String FILE_NAME = "audit.log";

    public static void write(String message) {
        try (FileWriter writer = new FileWriter(FILE_NAME, true)) {
            writer.write(LocalDateTime.now() + " | " + message + "\n");
        } catch (IOException e) {
            System.out.println("Logging failed: " + e.getMessage());
        }
    }
}
