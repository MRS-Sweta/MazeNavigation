import java.util.Arrays;

/** Scenario 1: Linear (1D) representation of a 2D maze. */
public class Maze {
    private final int rows, cols;
    private final int[] cells; // 0 = path, 1 = wall
    private final int start, destination;

    public Maze(int rows, int cols, int[] cells, int start, int destination) {
        if (rows <= 0 || cols <= 0 || cells == null || cells.length != rows * cols)
            throw new IllegalArgumentException("Invalid maze dimensions or cells.");
        if (start < 0 || start >= cells.length || destination < 0 || destination >= cells.length)
            throw new IllegalArgumentException("Start/destination is outside the maze.");
        if (cells[start] != 0 || cells[destination] != 0)
            throw new IllegalArgumentException("Start and destination must be open path cells (0).");
        this.rows = rows;
        this.cols = cols;
        this.cells = Arrays.copyOf(cells, cells.length);
        this.start = start;
        this.destination = destination;
    }

    public int getRows() { return rows; }
    public int getCols() { return cols; }
    public int size() { return cells.length; }
    public int getStart() { return start; }
    public int getDestination() { return destination; }
    public int getIndex(int row, int col) { return row * cols + col; }
    public int getRow(int index) { return index / cols; }
    public int getCol(int index) { return index % cols; }
    public boolean isOpen(int index) { return index >= 0 && index < cells.length && cells[index] == 0; }

    public boolean isValid(int row, int col) {
        return row >= 0 && row < rows && col >= 0 && col < cols
                && isOpen(getIndex(row, col));
    }

    public int[] getNeighbours(int position) {
        int r = getRow(position), c = getCol(position);
        int[] dr = {-1, 1, 0, 0}, dc = {0, 0, -1, 1};
        int[] temp = new int[4];
        int count = 0;
        for (int i = 0; i < 4; i++) {
            int nr = r + dr[i], nc = c + dc[i];
            if (isValid(nr, nc)) temp[count++] = getIndex(nr, nc);
        }
        return Arrays.copyOf(temp, count);
    }

    public void display(int[] path) {
        boolean[] onPath = new boolean[size()];
        if (path != null) for (int p : path) if (p >= 0 && p < size()) onPath[p] = true;
        System.out.println("\nMaze legend: S=start, D=destination, #=wall, .=path, *=solution");
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                int p = getIndex(r, c);
                String symbol = p == start ? "S" : p == destination ? "D"
                        : cells[p] == 1 ? "#" : onPath[p] ? "*" : ".";
                System.out.print(symbol + " ");
            }
            System.out.println();
        }
    }
}
