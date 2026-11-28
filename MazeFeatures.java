public class MazeFeatures {
    public void displayDeadEndAndBacktracking(SolverResult dfs) {
        if (dfs == null) {
            System.out.println("Run DFS first.");
            return;
        }
        System.out.println("DFS dead ends encountered: " + dfs.deadEnds);
        System.out.println("DFS backtracking moves: " + dfs.backtracks);
    }

    public void displayShortestPath(SolverResult bfs) {
        if (bfs == null || !bfs.isSolved()) {
            System.out.println("Run BFS first; no shortest path is currently available.");
            return;
        }
        System.out.println("Shortest path positions (BFS):");
        for (int p : bfs.path) System.out.print(p + " ");
        System.out.println("\nMinimum number of moves: " + bfs.pathLength());
    }

    public void displayLinkedListPath(SolverResult bfs) {
        if (bfs == null || !bfs.isSolved()) {
            System.out.println("Run BFS first to create a path.");
            return;
        }
        PathList list = new PathList();
        for (int p : bfs.path) list.add(p);
        list.display();
    }
}
