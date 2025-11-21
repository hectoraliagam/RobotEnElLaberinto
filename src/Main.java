package src;
import java.util.*;

public class Main {
  
  public static void main(String[] args) {
    boolean running = true;

    while (running) {
      Maze maze = MazeGenerator.createInteractive();
      MazeRenderer.render(maze);

      PlayerController controller = new PlayerController(maze);
      controller.play();

      MazeRenderer.animateShortestPath(maze);

      running = askToContinue();
    }

    System.out.println("Saliendo...");
  }

  private static boolean askToContinue() {
    Scanner sc = new Scanner(System.in);

    while (true) {
      System.out.print("¿Desea salir? (y/n): ");
      String input = sc.nextLine().trim().toLowerCase();

      if (input.equals("y")) return false;
      if (input.equals("n")) return true;

      System.out.println("Opción inválida.");
    }
  }

}
