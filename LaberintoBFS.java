import java.util.*;

public class LaberintoBFS {

  static class Pos {
    int f, c;
    Pos(int f, int c) { this.f = f; this.c = c; }
  }

  static Scanner sc = new Scanner(System.in);

  public static void main(String[] args) {
    boolean running = true;

    while (running) {
      Object[] data = pedirLaberinto();
      char[][] lab = (char[][]) data[0];
      int N = (int) data[1];
      Pos inicio = (Pos) data[2];
      Pos meta = (Pos) data[3];

      ejecutarComando(lab, N, inicio, meta);
      running = pedirSiSalir();
    }
  }

  // ========== GENERAR LABERINTO ==========

  static Object[] pedirLaberinto() {
    int N;
    while (true) {
      System.out.print("Ingrese el tamaño del laberinto (N x N): ");
      try {
        N = Integer.parseInt(sc.nextLine());
        if (N >= 3) break;
      } catch (Exception ignored) {}
      System.out.println("Ingrese un número válido mayor o igual que 3.");
    }

    char[][] lab;
    Pos inicio, meta;

    while (true) {
      Object[] data = generarLaberinto(N);
      lab = (char[][]) data[0];
      inicio = (Pos) data[1];
      meta = (Pos) data[2];

      List<String> camino = caminoMasCorto(inicio, meta, N, lab);
      if (camino != null) break; // el laberinto es válido
    }

    System.out.println("\n--- Laberinto inicial ---");
    mostrarLaberinto(lab);
    return new Object[]{lab, N, inicio, meta};
  }

  static Object[] generarLaberinto(int N) {
    char[][] lab = new char[N][N];
    for (int i = 0; i < N; i++)
      Arrays.fill(lab[i], '.');

    Pos inicio = new Pos(0, 0);
    Pos meta = new Pos(N - 1, N - 1);
    lab[inicio.f][inicio.c] = 'R';
    lab[meta.f][meta.c] = 'M';

    int obstacles = (N * N) / 3;
    Random r = new Random();

    for (int i = 0; i < obstacles; i++) {
      while (true) {
        int f = r.nextInt(N), c = r.nextInt(N);
        if ((f == 0 && c == 0) || (f == N - 1 && c == N - 1)) continue;
        lab[f][c] = 'X';
        break;
      }
    }
    return new Object[]{lab, inicio, meta};
  }

  static void mostrarLaberinto(char[][] lab) {
    for (char[] fila : lab) {
      for (char c : fila) System.out.print(c + " ");
      System.out.println();
    }
    System.out.println();
  }

  // ========== MOVIMIENTO MANUAL ==========

  static void ejecutarComando(char[][] lab, int N, Pos inicio, Pos meta) {
    int f = inicio.f, c = inicio.c;
    List<String> historial = new ArrayList<>();

    while (true) {
      char comando = pedirComando();
      if (comando == 'X') break;

      int nf = f, nc = c;
      switch (comando) {
        case 'W': nf--; break;
        case 'A': nc--; break;
        case 'S': nf++; break;
        case 'D': nc++; break;
      }

      if (nf < 0 || nc < 0 || nf >= N || nc >= N) {
        System.out.println("Movimiento inválido. Fuera del laberinto.");
        continue;
      }
      if (lab[nf][nc] == 'X') {
        System.out.println("Movimiento inválido. Hay un obstáculo.");
        continue;
      }

      lab[f][c] = '.';
      f = nf;
      c = nc;
      lab[f][c] = 'R';
      historial.add(comando + " (" + f + ", " + c + ")");

      if (f == meta.f && c == meta.c) {
        mostrarLaberinto(lab);
        System.out.println("Has llegado a la meta.");
        lab[f][c] = 'M';
        break;
      }

      mostrarLaberinto(lab);
    }

    mostrarCaminoRealizado(historial);
    mostrarCaminoMasCorto(new Pos(inicio.f, inicio.c), meta, N, lab);
  }

  static char pedirComando() {
    while (true) {
      System.out.print("Ingrese comando (W/A/S/D o X para salir): ");
      String s = sc.nextLine().trim().toUpperCase();
      if (s.matches("[WASDX]")) return s.charAt(0);
      System.out.println("Comando inválido.");
    }
  }

  static void mostrarCaminoRealizado(List<String> hist) {
    if (hist.isEmpty()) {
      System.out.println("No se ha realizado movimientos.");
    } else {
      System.out.println("Camino realizado (" + hist.size() + " movimientos): " + String.join(" -> ", hist));
    }
  }

  // ========== BFS ==========

  static List<String> caminoMasCorto(Pos inicio, Pos meta, int N, char[][] lab) {
    int[][] dirs = {{-1,0},{0,-1},{1,0},{0,1}};
    String[] comandos = {"W","A","S","D"};

    boolean[][] visitado = new boolean[N][N];
    Queue<Object[]> cola = new LinkedList<>();

    cola.add(new Object[]{inicio, new ArrayList<String>()});
    visitado[inicio.f][inicio.c] = true;

    while (!cola.isEmpty()) {
      Object[] current = cola.poll();
      Pos pos = (Pos) current[0];
      @SuppressWarnings("unchecked") // para que no se queje 'hist'
      List<String> hist = (List<String>) current[1];

      if (pos.f == meta.f && pos.c == meta.c)
        return hist;

      for (int i = 0; i < 4; i++) {
        int nf = pos.f + dirs[i][0];
        int nc = pos.c + dirs[i][1];

        if (nf >= 0 && nc >= 0 && nf < N && nc < N && lab[nf][nc] != 'X' && !visitado[nf][nc]) {
          visitado[nf][nc] = true;
          List<String> nuevoHist = new ArrayList<>(hist);
          nuevoHist.add(comandos[i]);

          cola.add(new Object[]{new Pos(nf, nc), nuevoHist});
        }
      }
    }
    return null;
  }

  // ========== ANIMACIÓN DE BFS ==========

  static void mostrarCaminoMasCorto(Pos inicio, Pos meta, int N, char[][] lab) {
    List<String> camino = caminoMasCorto(inicio, meta, N, lab);
    if (camino == null) {
      System.out.println("No hay camino posible hasta la meta.");
      return;
    }

    int f = inicio.f, c = inicio.c;
    List<String> pasos = new ArrayList<>();

    for (String cmd : camino) {
      if (lab[f][c] != 'R') {
        lab[f][c] = '*';
      } else lab[f][c] = '*';

      switch (cmd) {
        case "W": f--; break;
        case "A": c--; break;
        case "S": f++; break;
        case "D": c++; break;
      }

      lab[f][c] = 'R';
      pasos.add(cmd + " (" + f + ", " + c + ")");

      mostrarLaberinto(lab);

      try { Thread.sleep(300); } catch (Exception ignored) {}
    }

    System.out.println("Camino más corto (" + camino.size() + " movimientos): " + String.join(" -> ", pasos));
  }

  // ========== SALIR ==========

  static boolean pedirSiSalir() {
    while (true) {
      System.out.print("¿Desea salir? (y/n): ");
      String op = sc.nextLine().trim().toLowerCase();
      switch (op) {
        case "y":
          System.out.println("Saliendo...");
          return false;
        case "n":
          System.out.println("Comenzando...");
          return true;
      }
      System.out.println("Opción inválida.");
    }
  }
}
