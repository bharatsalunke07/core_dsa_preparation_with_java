public class RatInMaze {

    static int n = 3;

    public static boolean isSafe(
            int[][] maze,
            int row,
            int col,
            boolean[][] visited) {

        return row >= 0 && row < n
                && col >= 0 && col < n
                && maze[row][col] == 1
                && !visited[row][col];
    }

    public static void solve(
            int[][] maze,
            int row,
            int col,
            boolean[][] visited,
            String path) {

        // Destination reached
        if (row == n - 1 && col == n - 1) {
            System.out.println(path);
            return;
        }

        if (!isSafe(maze, row, col, visited)) {
            return;
        }

        // Mark current cell
        visited[row][col] = true;

        // Move Down
        solve(maze, row + 1, col, visited, path + "D");

        // Move Right
        solve(maze, row, col + 1, visited, path + "R");

        // Backtrack
        visited[row][col] = false;
    }

    public static void main(String[] args) {

        int[][] maze = {
            {1, 1, 0},
            {1, 1, 1},
            {0, 1, 1}
        };

        boolean[][] visited = new boolean[n][n];

        System.out.println("Available paths:");

        solve(maze, 0, 0, visited, "");

    }
}