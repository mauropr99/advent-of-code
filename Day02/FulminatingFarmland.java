package Day02;

import java.nio.file.Files;
import java.nio.file.Path;

public class FulminatingFarmland {

    static final String TRACK = "roygbv";

    static long solve(String program) {
        long distance = 0;
        int position = 0;
        
        for (char instruction: program.toCharArray()) {
            do {
                position = (position + 1) % TRACK.length();
                distance++;
            } while (TRACK.charAt(position) != instruction);
        }
        
        return distance;
    }

    public static void main(String[] args) throws Exception {
        String[] programs = {"obbvb", "roygbv", "vbgyor", "vvvvvv"};
        long[] expected = {16, 11, 30, 35};
        
        for (int i = 0; i < programs.length; i++) {
            long got = solve(programs[i]);
            if (got != expected[i]) {
                System.out.println("Failed on " + programs[i] + ": expected " + expected[i] + " but got " + got);
                return;
            }
        }
        
        System.out.println("Correct!");
        System.out.println("Answer: " + solve(Files.readString(Path.of("input.txt"))));
    }
}