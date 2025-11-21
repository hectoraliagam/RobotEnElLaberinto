package src;

public class Maze {

  public final int size;
  public final char[][] grid;

  public Position start;
  public Position goal;

  public Maze(int size) {
    this.size = size;
    this.grid = new char[size][size];
  }

  public boolean isWalkable(int f, int c) {
    return f >= 0 && c >= 0 && f < size && c < size && grid[f][c] != 'X';
  }

  public record Position(int f, int c) {}

}
