import java.util.List;

public class EightPuzzle {
    public static void main(String[] args) {
        List<Integer> grid = GridCreator.createGrid();
        EightPuzzleSolver.solve(grid);
    }
}