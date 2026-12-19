import java.util.*;
import java.util.stream.Collectors;

public class EightPuzzleSolver {
    private static final String goalState = "123456789";
    private static Deque<String> statesToExplore;
    private static Map<String, String> goalPathHierarchy;     // <state, parent> pairs
    private static Set<String> visitedStates;
    private static long startTime, endTime;

    private EightPuzzleSolver() {
    }

    public static void solve(List<Integer> grid) {
        String startingState = gridToString(grid);

        if (goalState.equals(startingState)) {
            System.out.println("the puzzle is already solved");
            return;
        }

        initializeClassFields();
        populateClassFieldsBeforeStartSolving(startingState);

        try {
            solveWithDFS();
        } catch (RuntimeException e) {
            whatWhenSolved();
        }
    }

    private static void initializeClassFields() {
        statesToExplore = new ArrayDeque<>();
        goalPathHierarchy = new HashMap<>();
        visitedStates = new HashSet<>();
    }

    private static void populateClassFieldsBeforeStartSolving(String startingState) {
        startTime = System.currentTimeMillis();
        visitedStates.add(startingState);
        statesToExplore.addLast(startingState);
        goalPathHierarchy.put(startingState, null);
    }

    private static String gridToString(List<Integer> grid) {
        return grid.stream()
                .map(String::valueOf)
                .collect(Collectors.joining());
    }

    private static void solveWithDFS() {
        while (!statesToExplore.isEmpty()) {        // exploring unvisited states
            String exploringState = statesToExplore.removeLast();
            int blankBoxIndex = getStateBlankBoxIndex(exploringState);

            // making valid moves
            if (blankBoxIndex > 2) move(exploringState, -3);           // move up
            if (blankBoxIndex % 3 != 2) move(exploringState, 1);       // move right
            if (blankBoxIndex < 6) move(exploringState, 3);            // move down
            if (blankBoxIndex % 3 != 0) move(exploringState, -1);      // move left
        }
    }

    private static void move(String currentState, int whereToMove) {
        int blankBoxIndex = getStateBlankBoxIndex(currentState);

        String stateBeforeMove = currentState;
        String stateAfterMove = swap(currentState, blankBoxIndex, blankBoxIndex + whereToMove);

        checkIfSolvedAfterMove(stateBeforeMove, stateAfterMove);

        if (!visitedStates.contains(stateAfterMove)) {
            visitedStates.add(stateAfterMove);
            statesToExplore.addLast(stateAfterMove);        // addFirst() would be BFS

            // if we comment line above and uncomment bottom one, algorithm will be informed.
            // addStateToQueueInformly(blankBoxIndex, stateAfterMove);

            goalPathHierarchy.put(stateAfterMove, stateBeforeMove);
        }
    }

    private static void checkIfSolvedAfterMove(String stateBeforeMove, String stateAfterMove) {
        if (goalState.equals(stateAfterMove)) {
            goalPathHierarchy.put(stateAfterMove, stateBeforeMove);
            endTime = System.currentTimeMillis();
            throw new RuntimeException();                   // if solved, stop DFS
        }
    }

    private static void addStateToQueueInformly(int index, String state) {
        int correctNumberOnIndex = index + 1;
        int actualNumberOnIndex = state.charAt(index) - '0';

        if (correctNumberOnIndex == actualNumberOnIndex) {
            statesToExplore.addLast(state);
        } else {
            statesToExplore.addFirst(state);
        }
    }

    private static int getStateBlankBoxIndex(String state) {
        return state.indexOf("9");
    }

    private static String swap(String str, int i, int j) {
        StringBuilder sb = new StringBuilder(str);
        sb.setCharAt(i, str.charAt(j));
        sb.setCharAt(j, str.charAt(i));
        return sb.toString();
    }

    private static void whatWhenSolved() {
        List<String> statesFromGoalToStart = new ArrayList<>();
        String state = goalState;
        statesFromGoalToStart.add(state);

        while (true) {
            state = goalPathHierarchy.get(state);
            if (state == null) break;                  // reached starting state
            statesFromGoalToStart.add(state);
        }

        Collections.reverse(statesFromGoalToStart);
        printPathFromStartToGoal(statesFromGoalToStart);    // already from start to goal

        System.out.println((endTime - startTime) + " miliseconds for DFS");
    }

    private static void printPathFromStartToGoal(List<String> statesFromStartToGoal) {
        System.out.println();
        for (String state : statesFromStartToGoal) {
            printStateAsGrid(state);
        }
        System.out.println("goalPathHierarchy map size is " + goalPathHierarchy.size());
        System.out.println(statesFromStartToGoal.size() + " moves in total");
    }

    private static void printStateAsGrid(String state) {
        int gridSize = state.length();
        for (int i = 0; i < gridSize; i++) {
            if (state.charAt(i) == '9') System.out.print("□ ");
            else System.out.print(state.charAt(i) + " ");
            if (i % 3 == 2) System.out.println();
        }
        System.out.println();
    }
}
