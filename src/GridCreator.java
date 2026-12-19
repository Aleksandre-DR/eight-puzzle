import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class GridCreator {
    private static final int BLANK_BOX = 9;      // number 9 represents blank box in grid
    private static final int gridSize = 9;
    private static List<Integer> grid;

    private GridCreator() {
    }

    public static List<Integer> createGrid() {
        grid = new ArrayList<>();
        fillGridFirstly();

        while (!isGridSolvable()) {
            grid.clear();
            refillGrid();
        }
        return grid;
    }

    // parity is the number of number switches needed to solve the puzzle.
    // grid is solvable if blank box's odd-evenness is the same as parity's odd-evenness.
    private static boolean isGridSolvable() {
        boolean isBlankEven = grid.indexOf(BLANK_BOX) % 2 == 0;
        int parity = countParity();
        boolean isParityEven = parity % 2 == 0;

        return isBlankEven == isParityEven;            // solvable if even-even or odd-odd
    }

    private static int countParity() {
        int parity = 0;
        List<Integer> tempGrid = new ArrayList<>(grid);

        for (int i = 0; i < gridSize; i++) {
            if (tempGrid.get(i) != i + 1) {             // i-th box should have number i+1
                Collections.swap(tempGrid, i, tempGrid.indexOf(i + 1));
                parity++;
            }
        }
        return parity;
    }

    private static void fillGridFirstly() {
        System.out.println("enter 9 numbers from 1 to 9:");
        fillGrid();
    }

    private static void refillGrid() {
        System.out.println("that kind of puzzle is unsolvable, try again!");
        fillGrid();
    }

    private static void fillGrid() {
        Scanner scanner = new Scanner(System.in);
        for (int i = 0; i < gridSize; i++) {
            grid.add(scanner.nextInt());
        }
    }
}