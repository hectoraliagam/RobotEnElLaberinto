package src;

public class MazeRenderer {
  
  private static final String RESET  = "\u001B[0m";
  private static final String RED    = "\u001B[31m"; // Robot
  private static final String GREEN  = "\u001B[32m"; // Meta
  private static final String YELLOW = "\u001B[33m"; // Camino BFS
  private static final String GRAY   = "\u001B[90m"; // Obstáculos

  public static void render(Maze maze) {
    for (int f = 0; f < maze.size; f++) {
      for (int c = 0; c < maze.size; c++) {
        char v = maze.grid[f][c];

        switch (v) {
          case 'R' -> System.out.print(RED + "R " + RESET);
          case 'M' -> System.out.print(GREEN + "M " + RESET);
          case 'X' -> System.out.print(GRAY + "X " + RESET);
          case '*' -> System.out.print(YELLOW + "* " + RESET);
          default  -> System.out.print(". ");
        }
      }
      System.out.println();
    }
    System.out.println();
  }

  public static void animateShortestPath(Maze maze) {
    var path = BFSPathfinder.findShortestPath(maze);

    if (path == null) {
      System.out.println("No hay camino.");
      return;
    }

    int f = maze.start.f();
    int c = maze.start.c();

    for (String step : path) {

      switch (step) {
        case "W" -> f--;
        case "A" -> c--;
        case "S" -> f++;
        case "D" -> c++;
      }

      if (maze.grid[f][c] != 'M') maze.grid[f][c] = '*';
      System.out.println("Mostrando BFS...");
      render(maze);

      try { Thread.sleep(200); } catch (Exception ignored) {}
    }
  }

}
