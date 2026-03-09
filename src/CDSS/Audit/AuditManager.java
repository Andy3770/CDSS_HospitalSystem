package CDSS.Audit;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
/**
 * The AuditManager class handles the creation, storage, and persistence of audit logs.
 * It generates unique audit IDs, logs actions performed by users, and saves these logs to a file.
 */
public class AuditManager {
    // Define the audit log file name using the current date in yyyyMMdd format
    private static final String AUDIT_LOG_FILE = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd")) + ".txt";

    // List to hold audit log entries in memory
    private final List<Audit> auditLogs;

    // Formatter to generate unique IDs with timestamp up to milliseconds
    private static final DateTimeFormatter ID_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS");

    // Atomic counter to ensure unique IDs even within the same millisecond
    private static final AtomicInteger counter = new AtomicInteger(0);

    // Constructor initializes the list of audit logs
    public AuditManager() {
        this.auditLogs = new ArrayList<>();
    }

    // Generate a unique audit ID based on the current timestamp and an incrementing counter
    private String generateAuditId() {
        String timestamp = LocalDateTime.now().format(ID_FORMATTER);  // Get current timestamp in specified format
        int uniqueNumber = counter.incrementAndGet();  // Increment counter to ensure uniqueness
        return timestamp + String.format("%03d", uniqueNumber);  // Combine timestamp with counter, padded to 3 digits
    }

    // Method to log an audit entry with specified details
    public void logAction(String userId, String action, String targetEntity, String outcome) {
        String auditId = generateAuditId();  // Generate a unique ID for the audit
        Audit auditEntry = new Audit(auditId, userId, action, targetEntity, LocalDateTime.now(), outcome);  // Create new audit entry
        auditLogs.add(auditEntry);  // Add the audit entry to the in-memory list
        saveToFile(auditEntry);  // Save the audit entry to the file
    }

    // Save a single audit entry to the file
    private void saveToFile(Audit auditEntry) {
        try (FileWriter writer = new FileWriter(AUDIT_LOG_FILE, true)) {  // Open file in append mode
            writer.write(auditEntry.toString() + "\n");  // Write audit entry to the file followed by a newline
        } catch (IOException e) {
            System.err.println("Failed to write audit log: " + e.getMessage());  // Print error message if writing fails
        }
    }

    // Retrieve all audit logs stored in memory
    public List<Audit> getAuditLogs() {
        return auditLogs;
    }
}