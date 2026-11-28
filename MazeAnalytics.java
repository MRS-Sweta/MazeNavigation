public class MazeAnalytics {
    public void displayStatistics(String algorithm, SolverResult result) {
        if (result == null) {
            System.out.println("Run " + algorithm + " first.");
            return;
        }
        System.out.println("\n--- " + algorithm + " STATISTICS ---");
        System.out.println("Solved: " + (result.isSolved() ? "Yes" : "No"));
        System.out.println("Path length (moves): " + result.pathLength());
        System.out.println("Cells visited: " + result.visitedCells);
        System.out.println("Cells processed: " + result.processedCells);
        System.out.println("Backtracking moves: " + result.backtracks);
        System.out.println("Dead ends: " + result.deadEnds);
        System.out.println("Execution time: " + result.executionTimeNanos + " ns");
    }

    public void compare(SolverResult dfs, SolverResult bfs) {
        if (dfs == null || bfs == null) {
            System.out.println("Run both DFS and BFS before comparing.");
            return;
        }
        System.out.println("\n--- DFS vs BFS COMPARISON ---");
        System.out.printf("%-12s %-12s %-12s %-15s %-15s%n",
                "Algorithm", "Path moves", "Visited", "Processed", "Time (ns)");
        printRow("DFS", dfs);
        printRow("BFS", bfs);
        System.out.println("DFS backtracks: " + dfs.backtracks);
        System.out.println("DFS dead ends: " + dfs.deadEnds);
        if (bfs.isSolved())
            System.out.println("BFS returns a shortest path in an unweighted maze.");
    }

    private void printRow(String name, SolverResult r) {
        System.out.printf("%-12s %-12d %-12d %-15d %-15d%n",
                name, r.pathLength(), r.visitedCells, r.processedCells, r.executionTimeNanos);
    }
}
