public class SolverResult {
    public final int[] path;
    public final int visitedCells, backtracks, deadEnds, processedCells;
    public final long executionTimeNanos;

    public SolverResult(int[] path, int visitedCells, int backtracks,
                        int deadEnds, int processedCells, long executionTimeNanos) {
        this.path = path;
        this.visitedCells = visitedCells;
        this.backtracks = backtracks;
        this.deadEnds = deadEnds;
        this.processedCells = processedCells;
        this.executionTimeNanos = executionTimeNanos;
    }

    public boolean isSolved() { return path != null && path.length > 0; }
    public int pathLength() { return isSolved() ? path.length - 1 : -1; }
}
