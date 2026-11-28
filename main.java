import java.util.Scanner;

/** Main application: accepts the maze and menu choices from the user. */
public class Main {
    private static int readInt(Scanner sc, String prompt) {
        System.out.print(prompt);
        while (!sc.hasNextInt()) {
            System.out.print("Please enter an integer: ");
            sc.next();
        }
        return sc.nextInt();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("===== MAZE NAVIGATION SETUP =====");
        int rows = readInt(sc, "Enter number of rows: ");
        int cols = readInt(sc, "Enter number of columns: ");
        if (rows <= 0 || cols <= 0 || (long) rows * cols > 10000) {
            System.out.println("Invalid dimensions. Use positive dimensions with at most 10000 cells.");
            sc.close();
            return;
        }

        int[] cells = new int[rows * cols];
        System.out.println("Enter maze cells row by row (0 = open path, 1 = wall):");
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                int value;
                do {
                    value = readInt(sc, "Cell [" + r + "][" + c + "]: ");
                    if (value != 0 && value != 1) System.out.println("Enter only 0 or 1.");
                } while (value != 0 && value != 1);
                cells[r * cols + c] = value;
            }
        }

        System.out.println("Enter start and destination coordinates (zero-based).");
        int sr = readInt(sc, "Start row: ");
        int sCol = readInt(sc, "Start column: ");
        int dr = readInt(sc, "Destination row: ");
        int dCol = readInt(sc, "Destination column: ");
        if (sr < 0 || sr >= rows || sCol < 0 || sCol >= cols
                || dr < 0 || dr >= rows || dCol < 0 || dCol >= cols) {
            System.out.println("Coordinates are outside the maze.");
            sc.close();
            return;
        }

        Maze maze;
        try {
            maze = new Maze(rows, cols, cells, sr * cols + sCol, dr * cols + dCol);
        } catch (IllegalArgumentException ex) {
            System.out.println(ex.getMessage());
            sc.close();
            return;
        }

        MazeSolver solver = new MazeSolver(maze);
        MazeFeatures features = new MazeFeatures();
        MazeAnalytics analytics = new MazeAnalytics();
        SolverResult dfs = null, bfs = null;

        while (true) {
            System.out.println("\n===== MAZE NAVIGATION =====");
            System.out.println("1. Display Maze");
            System.out.println("2. Solve using Stack (DFS)");
            System.out.println("3. Solve using Queue (BFS)");
            System.out.println("4. Dead-end Detection and Backtracking");
            System.out.println("5. Display Shortest Path using Queue");
            System.out.println("6. Display Path using Linked List");
            System.out.println("7. Display Path and Traversal Statistics");
            System.out.println("8. Compare DFS and BFS");
            System.out.println("0. Exit");
            int choice = readInt(sc, "Enter choice: ");

            switch (choice) {
                case 1:
                    maze.display(null);
                    break;
                case 2:
                    dfs = solver.solveDFS();
                    System.out.println(dfs.isSolved() ? "Destination reached using DFS." : "No path found using DFS.");
                    maze.display(dfs.path);
                    break;
                case 3:
                    bfs = solver.solveBFS();
                    System.out.println(bfs.isSolved() ? "Shortest path found using BFS." : "No path found using BFS.");
                    maze.display(bfs.path);
                    break;
                case 4:
                    features.displayDeadEndAndBacktracking(dfs);
                    break;
                case 5:
                    features.displayShortestPath(bfs);
                    break;
                case 6:
                    features.displayLinkedListPath(bfs);
                    break;
                case 7:
                    analytics.displayStatistics("DFS", dfs);
                    analytics.displayStatistics("BFS", bfs);
                    break;
                case 8:
                    analytics.compare(dfs, bfs);
                    break;
                case 0:
                    System.out.println("Thank you for using Maze Navigation!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
