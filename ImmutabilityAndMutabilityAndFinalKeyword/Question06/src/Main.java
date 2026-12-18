import java.util.ArrayList;
import java.util.List;

class Report {

    private final int reportId;
    private final List<String> entries;

    Report(int reportId, List<String> entries) {
        this.reportId = reportId;
        this.entries = entries;
    }

    void addEntry(String entry) {
        entries.add(entry);
    }

    void print() {
        System.out.println(reportId);
        System.out.println(entries);
    }
}

public class Main {
    public static void main(String[] args) {
        List<String> data = new ArrayList<>(List.of("A", "B"));

        Report report = new Report(101, data);

        data.add("C");
        report.addEntry("D");

        report.print();

        // Analyze these statements:
        // report.reportId = 202;
        // report.entries = new ArrayList<>();
    }
}