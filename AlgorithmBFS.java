import java.util.*;

public class AlgorithmBFS {

  public static void main(String[] args) {
    System.out.println("=== Breadth First Search (BFS) Demo ===");

    Map<Integer, List<Integer>> graph = new HashMap<>();
    graph.put(1, Arrays.asList(2, 3));
    graph.put(2, Arrays.asList(4, 5));
    graph.put(3, Arrays.asList(6));
    graph.put(4, Collections.emptyList());
    graph.put(5, Collections.emptyList());
    graph.put(6, Collections.emptyList());

    int startNode = 1;
    System.out.println("Starting BFS from node: " + startNode);
    bfs(graph, startNode);
  }
  
  public static void bfs(Map<Integer, List<Integer>> graph, int start) {
    Queue<Integer> queue = new LinkedList<>();
    Set<Integer> visited = new HashSet<>();

    queue.add(start);
    visited.add(start);
    
    while (!queue.isEmpty()) {
      int current = queue.poll();
      System.out.println("Visited: " + current);

      for (int neighbor : graph.getOrDefault(current, Collections.emptyList())) {
        if (!visited.contains(neighbor)) {
          visited.add(neighbor);
          queue.add(neighbor);
        }
      }
    }
  }
}
