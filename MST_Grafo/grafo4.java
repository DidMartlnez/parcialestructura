import java.util.*;

public class grafo4 {
    static final int INF = Integer.MAX_VALUE / 2;
    static final int N = 10;

    static void floydWarshall(int[][] dist, int[][] pred) {
        for (int k = 0; k < N; k++) {
            for (int i = 0; i < N; i++) {
                for (int j = 0; j < N; j++) {
                    if (dist[i][k] < INF && dist[k][j] < INF && dist[i][k] + dist[k][j] < dist[i][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                        pred[i][j] = pred[k][j];
                    }
                }
            }
        }
    }

    static void printPath(int[][] pred, int s, int t) {
        if (pred[s][t] == -1 && s != t) {
            System.out.println("No hay camino");
            return;
        }
        List<Integer> path = new ArrayList<>();
        for (int at = t; at != s; at = pred[s][at]) {
            if (at == -1) {
                System.out.println("No hay camino");
                return;
            }
            path.add(at);
        }
        path.add(s);
        Collections.reverse(path);
        System.out.print("Ruta: ");
        for (int i = 0; i < path.size(); i++) {
            System.out.print(path.get(i));
            if (i < path.size() - 1) System.out.print(" -> ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[][] adj = new int[N][N];
        Random rand = new Random();

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (i != j) {
                    adj[i][j] = rand.nextInt(100) + 1;
                }
            }
        }

        int[][] dist = new int[N][N];
        int[][] pred = new int[N][N];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (i == j) {
                    dist[i][j] = 0;
                    pred[i][j] = -1;
                } else {
                    dist[i][j] = adj[i][j];
                    pred[i][j] = i;
                }
            }
        }

        floydWarshall(dist, pred);

        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese vértice origen (0-9): ");
        int s = scanner.nextInt();
        System.out.print("Ingrese vértice destino (0-9): ");
        int t = scanner.nextInt();
        System.out.print("Ingrese X: ");
        int X = scanner.nextInt();

        if (s < 0 || s >= N || t < 0 || t >= N) {
            System.out.println("Vértices inválidos");
            return;
        }

        if (dist[s][t] < X) {
            System.out.println("Existe un camino con costo menor que " + X + " (costo: " + dist[s][t] + ")");
            printPath(pred, s, t);
        } else {
            System.out.println("No existe un camino con costo menor que " + X);
        }

        scanner.close();
    }
}
