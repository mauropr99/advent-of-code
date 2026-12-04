package Day04;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class PerilousPier {

    record Barcode(String code, long expectedInstructions) {}

    static final List<Barcode> EXAMPLES = List.of(
        new Barcode("rgbrgbrgbr", 3),
        new Barcode("?rv", 2),
        new Barcode("o??v???y", 5),
        new Barcode("??bg?v??", 4),
        new Barcode("??b?????", 1),
        new Barcode("???", 1)
    );

    static long instructions(String barcode) {
        for (int length = 1; length < barcode.length(); length++) {
            if (repeats(barcode, length)) return length;
        }

        return barcode.length();
    }

    static boolean repeats(String barcode, int length) {
        for (int start = 0; start < length; start++) {
            char color = '?';

            for (int i = start; i < barcode.length(); i += length) {
                char current = barcode.charAt(i);
                if (current == '?') continue;

                if (color == '?') color = current;
                else if (color != current) return false;
            }
        }
        
        return true;
    }

    static long solve(List<String> barcodes) {
        return barcodes.stream()
            .map(String::strip)
            .filter(line -> !line.isEmpty())
            .mapToLong(PerilousPier::instructions)
            .sum();
    }

    static boolean allExamplesPass() {
        for (Barcode barcode : EXAMPLES) {
            long got = instructions(barcode.code());

            if (got != barcode.expectedInstructions()) {
                System.out.println(barcode.code() + ": FAIL (expected " + barcode.expectedInstructions() + ", got " + got + ")");
                return false;
            }
        }

        long total = solve(EXAMPLES.stream().map(Barcode::code).toList());
        
        if (total != 16) {
            System.out.println("Total: FAIL (expected 16, got " + total + ")");
            return false;
        }
        
        return true;
    }

    public static void main(String[] args) throws Exception {
        if (!allExamplesPass()) return;

        System.out.println("Correct!");
        System.out.println("Answer: " + solve(Files.readAllLines(Path.of("input.txt"))));
    }
}