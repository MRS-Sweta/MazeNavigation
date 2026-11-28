import java.util.*;

/** Scenarios 2 and 3: Stack-based DFS and Queue-based BFS traversal. */
public class MazeSolver {
    private final Maze maze;

    public MazeSolver(Maze maze) { this.maze = maze; }

    public SolverResult solveDFS() {
        long startTime = System.nanoTime();
        Stack<Integer> stack = new Stack<>();
        boolean[] visited = new boolean[maze.size()];
        ArrayList<Integer> currentPath = new ArrayList<>();
        stack.push(maze.getStart());
        currentPath.add(maze.getStart());
        visited[maze.getStart()] = true;
        int visitedCount = 1, backtracks = 0, deadEnds = 0, processed = 0;

        while (!stack.isEmpty()) {
            int current = stack.peek();
            processed++;
            if (current == maze.getDestination()) break;

            int nextUnvisited = -1;
            for (int next : maze.getNeighbours(current)) {
                if (!visited[next]) { nextUnvisited = next; break; }
            }
            if (nextUnvisited != -1) {
                visited[nextUnvisited] = true;
                visitedCount++;
                stack.push(nextUnvisited);
                currentPath.add(nextUnvisited);
            } else {
                if (current != maze.getStart() && maze.getNeighbours(current).length <= 1)
                    deadEnds++;
                stack.pop();
                currentPath.remove(currentPath.size() - 1);
                if (!stack.isEmpty()) backtracks++;
            }
        }
        int[] path = null;
        if (!stack.isEmpty()) {
            path = new int[currentPath.size()];
            for (int i = 0; i < path.length; i++) path[i] = currentPath.get(i);
        }
        return new SolverResult(path, visitedCount, backtracks, deadEnds, processed,
                System.nanoTime() - startTime);
    }

    public SolverResult solveBFS() {
        long startTime = System.nanoTime();
        Queue<Integer> queue = new LinkedList<>();
        boolean[] visited = new boolean[maze.size()];
        int[] parent = new int[maze.size()];
        Arrays.fill(parent, -1);
        queue.add(maze.getStart());
        visited[maze.getStart()] = true;
        int visitedCount = 1, processed = 0;

        while (!queue.isEmpty()) {
            int current = queue.remove();
            processed++;
            if (current == maze.getDestination()) break;
            for (int next : maze.getNeighbours(current)) {
                if (!visited[next]) {
                    visited[next] = true;
                    visitedCount++;
                    parent[next] = current;
                    queue.add(next);
                }
            }
        }
        int[] path = null;
        if (visited[maze.getDestination()]) {
            ArrayList<Integer> reverse = new ArrayList<>();
            for (int p = maze.getDestination(); p != -1; p = parent[p]) reverse.add(p);
            Collections.reverse(reverse);
            path = new int[reverse.size()];
            for (int i = 0; i < path.length; i++) path[i] = reverse.get(i);
        }
        return new SolverResult(path, visitedCount, 0, 0, processed,
                System.nanoTime() - startTime);
    }
}
