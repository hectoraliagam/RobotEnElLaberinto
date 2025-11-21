package src;
import java.util.*;

public class PlayerController {
  
  private final Maze maze;
  private int f, c;
  private final List<String> moves = new ArrayList<>();

  public PlayerController(Maze maze) {
    this.maze = maze;
    this.f = maze.start.f();
    this.c = maze.start.c();
  }

  public void play() {
    Scanner sc = new Scanner(System.in);

    while (true) {
      System.out.print("Comando (W/A/S/D, X para salir): ");
      String in = sc.nextLine().trim().toUpperCase();

      if (in.equals("X")) break;
      if (!in.matches("[WASD]")) {
        System.out.println("Comando inválido.");
        continue;
      }

      int nf = f, nc = c;

      switch (in) {
        case "W" -> nf--;
        case "A" -> nc--;
        case "S" -> nf++;
        case "D" -> nc++;
      }

      if (!maze.isWalkable(nf, nc)) {
        System.out.println("Movimiento inválido.");
        continue;
      }

      maze.grid[f][c] = '.';
      f = nf; c = nc;
      maze.grid[f][c] = 'R';
      moves.add(in + "(" + f + "," + c + ")");

      MazeRenderer.render(maze);

      if (f == maze.goal.f() && c == maze.goal.c()) {
        System.out.println("Has llegado a la meta.");
        break;
      }
    }
    showHistory();
  }

  private void showHistory() {
    if (moves.isEmpty()) {
      System.out.println("No hubo movimientos.");
    } else {
      System.out.println("Camino realizado (" + moves.size() + "): " + String.join(" -> ", moves));
    }
  }

}
