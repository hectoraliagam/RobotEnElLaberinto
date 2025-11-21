package src;
import java.util.*;

public class BFSPathfinder {
  
  public static List<String> findShortestPath(Maze maze) {
    int n = maze.size;
    boolean[][] visited = new boolean[n][n];
    Queue<Node> queue = new LinkedList<>();

    queue.add(new Node(maze.start.f(), maze.start.c(), new ArrayList<>()));
    visited[maze.start.f()][maze.start.c()] = true;

    int[][] d = {{-1,0},{0,-1},{1,0},{0,1}};
    String[] cmd = {"W","A","S","D"};

    while (!queue.isEmpty()) {
      Node cur = queue.poll();

      if (cur.f == maze.goal.f() && cur.c == maze.goal.c())
        return cur.path;

      for (int i = 0; i < 4; i++) {
        int nf = cur.f + d[i][0];
        int nc = cur.c + d[i][1];

        if (nf >= 0 && nc >= 0 && nf < n && nc < n && maze.grid[nf][nc] != 'X' && !visited[nf][nc]) {
          visited[nf][nc] = true;
          List<String> newPath = new ArrayList<>(cur.path);
          newPath.add(cmd[i]);
          queue.add(new Node(nf, nc, newPath));
        }
      }
    }
    return null;
  }

  private record Node(int f, int c, List<String> path) {}

}
