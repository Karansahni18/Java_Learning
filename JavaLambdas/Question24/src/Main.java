import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        // Initializing data structures
        Map<String, List<String>> departments = new HashMap<>();
        departments.computeIfAbsent("IT", k -> new ArrayList<>()).addAll(List.of("Karan", "Rahul"));
        departments.computeIfAbsent("HR", k -> new ArrayList<>()).add("Priya");
        departments.computeIfAbsent("Sales", k -> new ArrayList<>()).add("Aman");

        Map<String, Integer> employeeScores = new HashMap<>();
        employeeScores.put("Karan", 80);
        employeeScores.put("Rahul", 70);
        employeeScores.put("Priya", 90);
        employeeScores.put("Aman", 75);

        // --- Part 1 — computeIfAbsent() ---
        // Neha -> IT (IT exists, adds to existing list)
        departments.computeIfAbsent("IT", k -> new ArrayList<>()).add("Neha");
        // Ravi -> Finance (Finance doesn't exist, creates list first)
        departments.computeIfAbsent("Finance", k -> new ArrayList<>()).add("Ravi");

        // --- Part 2 — computeIfPresent() ---
        // Increase Karan's score by 10 (Exists)
        employeeScores.computeIfPresent("Karan", (key, val) -> val + 10);
        // Attempt to increase "Unknown" (Does not exist -> ignored)
        employeeScores.computeIfPresent("Unknown", (key, val) -> val + 10);

        // --- Part 3 — merge() ---
        Map<String, Integer> newScores = Map.of(
                "Karan", 5,
                "Rahul", 8,
                "Neha", 95,
                "Ravi", 88
        );
        newScores.forEach((emp, score) ->
                employeeScores.merge(emp, score, (existingVal, newVal) -> existingVal + newVal)
        );

        // --- Part 4 — Map.replaceAll() ---
        // Apply 10% bonus and round to nearest integer
        employeeScores.replaceAll((emp, score) -> (int) Math.round(score * 1.10));

        // --- Part 5 — Map.forEach() ---
        System.out.println("--- Employee Scores ---");
        employeeScores.forEach((emp, score) ->
                System.out.println("Employee: " + emp + " | Score: " + score)
        );

        // --- Part 6 — Department processing ---
        System.out.println("\n--- Departments Before Filtering ---");
        departments.forEach((dept, list) ->
                System.out.println(dept + " -> " + list)
        );

        // --- Part 7 — Collection mutation ---
        // Remove names with fewer than 5 characters (e.g., "Aman")
        departments.forEach((dept, list) -> list.removeIf(name -> name.length() < 5));

        System.out.println("\n--- Departments After Filtering (< 5 Characters Removed) ---");
        departments.forEach((dept, list) ->
                System.out.println(dept + " -> " + list)
        );
    }
}