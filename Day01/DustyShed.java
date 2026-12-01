import java.nio.file.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DustyShed {
    static long solve(List<String> lines, boolean leastCommon) {
        Map<String, Integer> idAmounts = new HashMap<>();
        
        for (String line: lines) {
            idAmounts.merge(line, 1, Integer::sum);
        }

        var comparator = Map.Entry.<String, Integer>comparingByValue();
        
        if (!leastCommon) comparator = comparator.reversed();

        var commonIds = idAmounts.entrySet().stream()
            .sorted(comparator)
            .limit(3)
            .toList();

        System.out.println((leastCommon ? "Least" : "Most") + " common IDs: " + commonIds);
        return commonIds.stream()
            .mapToLong(e -> Long.parseLong(e.getKey().trim()))
            .reduce(1, (a, b) -> a * b);
    }
    

    public static void main(String[] args) throws Exception {
        boolean leastCommon = true;

        long expected = 193050; // 186276 = most, 193050 = least
        long got = solve(Files.readAllLines(Path.of("example.txt")), leastCommon);
        
        if (got != expected) {
            System.out.println("Failed: expected " + expected + " but got " + got);
            return;
        }
        
        System.out.println("Correct!");
        System.out.println("Answer: " + solve(Files.readAllLines(Path.of("input.txt")), leastCommon));
    }
}