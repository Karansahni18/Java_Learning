public class Main {

    public static void main(String[] args) {

        String description = "           cash deposit          ";
        String normalized = normalize(description);
        StringBuilder builder = new StringBuilder("START");
        appendAuditEntry(builder, "DEPOSIT");

        System.out.println("original: " + description);
        System.out.println("Normalized: " + normalized);
        System.out.println("Audit log: " + builder);
    }

    public static String normalize(String text) {

        if(text == null) return null;
        return text.trim().toUpperCase();
    }

    public static void appendAuditEntry(StringBuilder log, String entry) {
        if(log != null && entry != null) {
            log.append(" | ").append(entry);
        }
    }
}
