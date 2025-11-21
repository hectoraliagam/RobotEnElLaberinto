package src;
import java.util.*;

public class MazeGenerator {
  
  public static Maze generate(int n) {
    Maze maze = new Maze(n);

    for (int i = 0; i < n; i++) {
      java.util.Arrays.fill(maze.grid[i], '.');
    }

    maze.start = new Maze.Position(0, 0);
    maze.goal = new Maze.Position(n - 1, n - 1);

    maze.grid[0][0] = 'R';
    maze.grid[n - 1][n - 1] = 'M';

    int obstacles = (n * n) / 3;
    Random rand = new Random();

    for (int i = 0; i < obstacles; i++) {
      while (true) {
        int f = rand.nextInt(n);
        int c = rand.nextInt(n);

        if ((f == 0 && c == 0) || (f == n - 1 && c == n - 1)) continue;
        maze.grid[f][c] = 'X';
        break;
      }
    }
    return maze;
  }

  public static Maze createInteractive() {
    Scanner sc = new Scanner(System.in);
    int n;

    while (true) {
      System.out.print("Ingrese tamaño del laberinto (N >= 3): ");
      try {
        n = Integer.parseInt(sc.nextLine());
        if (n >= 3) break;
      } catch (Exception ignored) {}
      System.out.println("Número inválido.");
    }

    Maze maze;

    while (true) {
      maze = generate(n);

      if (BFSPathfinder.findShortestPath(maze) != null) {
        break; // se garantiza un camino válido
      }
    }

    return maze;
  }

}
