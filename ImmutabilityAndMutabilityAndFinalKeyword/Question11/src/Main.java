import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

final class TransactionRecord {

    private final String transactionId;
    private final Map<String, StringBuilder> metadata;

    public TransactionRecord(String transactionId, Map<String, StringBuilder> metadata) {
        // 1. Validation checks
        if (transactionId == null || transactionId.isBlank()) {
            throw new IllegalArgumentException("Transaction ID cannot be null or blank.");
        }
        if (metadata == null) {
            throw new IllegalArgumentException("Metadata map cannot be null.");
        }

        this.transactionId = transactionId;

        // 2. Deep copy the map and its mutable StringBuilder values
        this.metadata = new HashMap<>();
        for (Map.Entry<String, StringBuilder> entry : metadata.entrySet()) {
            String key = entry.getKey();
            StringBuilder value = entry.getValue();

            // Protect against null values inside the map, otherwise deep-copy the StringBuilder
            StringBuilder copiedValue = (value == null) ? null : new StringBuilder(value.toString());
            this.metadata.put(key, copiedValue);
        }
    }

    public String getTransactionId() {
        return transactionId;
    }

    public Map<String, StringBuilder> getMetadata() {
        // Return an unmodifiable map containing deep-copied StringBuilder values.
        // This prevents both structural map mutation and internal StringBuilder mutation.
        Map<String, StringBuilder> defensiveCopy = new HashMap<>();
        for (Map.Entry<String, StringBuilder> entry : metadata.entrySet()) {
            StringBuilder value = entry.getValue();
            defensiveCopy.put(entry.getKey(), value == null ? null : new StringBuilder(value.toString()));
        }
        return Collections.unmodifiableMap(defensiveCopy);
    }

    /**
     * Functional update pattern: Returns a brand-new TransactionRecord 
     * with the updated metadata value, leaving the current record completely unchanged.
     */
    public TransactionRecord withMetadataValue(String key, String value) {
        Map<String, StringBuilder> updatedMetadata = new HashMap<>();

        // Copy current state
        for (Map.Entry<String, StringBuilder> entry : this.metadata.entrySet()) {
            StringBuilder val = entry.getValue();
            updatedMetadata.put(entry.getKey(), val == null ? null : new StringBuilder(val.toString()));
        }

        // Add or update the specified key
        updatedMetadata.put(key, value == null ? null : new StringBuilder(value));

        return new TransactionRecord(this.transactionId, updatedMetadata);
    }

    public static void main(String[] args) {
        // --- Setup Initial Mutable Objects ---
        Map<String, StringBuilder> initialMap = new HashMap<>();
        initialMap.put("channel", new StringBuilder("WEB"));
        initialMap.put("status", new StringBuilder("PENDING"));

        TransactionRecord record = new TransactionRecord("TXN-90210", initialMap);

        System.out.println("=== Initial Record ===");
        printRecord(record);

        // --- Test 1: Constructor Defensive Copying ---
        // Mutate the original map structure and its nested StringBuilders *after* construction
        initialMap.put("channel", new StringBuilder("HACKED_CHANNEL"));
        initialMap.get("status").append("_TAMPERED");

        System.out.println("\n=== After Modifying Original Map & StringBuilders ===");
        printRecord(record); // Record state must remain unaffected

        // --- Test 2: Getter Defensive Copying (Structural & Value Mutation) ---
        Map<String, StringBuilder> retrievedMap = record.getMetadata();

        // Attempt structural modification (should throw UnsupportedOperationException)
        try {
            retrievedMap.put("maliciousKey", new StringBuilder("bad"));
        } catch (UnsupportedOperationException e) {
            System.out.println("\n[Caught Expected Error] Cannot modify unmodifiable metadata map structure.");
        }

        // Attempt value mutation via retrieved StringBuilder
        StringBuilder statusBuilder = retrievedMap.get("status");
        if (statusBuilder != null) {
            statusBuilder.append("_MUTATED");
        }

        System.out.println("\n=== After Attempting to Mutate Retrieved StringBuilder ===");
        printRecord(record); // Internal status must still be safely "PENDING"

        // --- Test 3: Functional Update ---
        TransactionRecord updatedRecord = record.withMetadataValue("status", "COMPLETED");
        updatedRecord = updatedRecord.withMetadataValue("region", "US-EAST");

        System.out.println("\n=== Original Record (Still Unchanged) ===");
        printRecord(record);

        System.out.println("\n=== New Updated Record ===");
        printRecord(updatedRecord);
    }

    private static void printRecord(TransactionRecord r) {
        System.out.println("Transaction ID: " + r.getTransactionId());
        System.out.print("Metadata: {");
        r.getMetadata().forEach((k, v) -> System.out.print(k + "=" + v + "  "));
        System.out.println("}");
    }
}