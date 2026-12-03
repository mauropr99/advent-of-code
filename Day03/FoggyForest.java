package Day03;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class FoggyForest {

    record Forest(String name, String grid, long expectedSquares) {}

    // yes, I have used AI for this constant :)
    static final List<Forest> EXAMPLES = List.of(
        new Forest("one-a", """
            #...#
            .....
            .....
            .....
            #...#
            """, 1),
        new Forest("one-b", """
            .#..#
            .....
            .....
            .#..#
            .....
            """, 1),
        new Forest("one-c", """
            .....
            .....
            .##..
            .##..
            .....
            """, 1),
        new Forest("one-d", """
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
            """, 1),
        new Forest("two-a", """
            #..#
            .##.
            .##.
            #..#
            """, 2),
        new Forest("two-b", """
            #...#
            .....
            ..#.#
            .....
            #.#.#
            """, 2),
        new Forest("two-c", """
            #...#..
            .......
            ..#...#
            .......
            #...#..
            .......
            ..#...#
            """, 2),
        new Forest("two-d", """
            .##..
            .##.#
            .....
            #.##.
            ..##.
            """, 2),
        new Forest("five", """
            #.#.#
            .....
            #.#.#
            .....
            #.#.#
            """, 5),
        new Forest("thirty", """
            #####
            #####
            #####
            #####
            #####
            """, 30)
    );

    static long solve(char[][] grid) {
        long squares = 0;

        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[row].length; col++) {
                if (grid[row][col] != '#') continue;

                for (int size = 1; row + size < grid.length && col + size < grid[row].length; size++) {
                    boolean topRight = grid[row][col + size] == '#';
                    boolean bottomLeft = grid[row + size][col] == '#';
                    boolean bottomRight = grid[row + size][col + size] == '#';

                    if (topRight && bottomLeft && bottomRight) {
                        squares++;
                    }
                }
            }
        }

        return squares;
    }

    static char[][] parse(String text) {
        return text.strip()
            .lines()
            .map(String::toCharArray)
            .toArray(char[][]::new);
    }

    static boolean allExamplesPass() {
        for (Forest forest : EXAMPLES) {
            long got = solve(parse(forest.grid()));

            if (got != forest.expectedSquares()) {
                System.out.println(forest.name() + ": FAIL (expected " + forest.expectedSquares() + ", got " + got + ")");
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) throws Exception {
        if (!allExamplesPass()) return;

        System.out.println("Correct!");
        System.out.println("Answer: " + solve(parse(Files.readString(Path.of("input.txt")))));
    }
}