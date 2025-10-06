import java.util.*;

public class grafo6 {
    static final int INF = Integer.MAX_VALUE / 2;
    static final int N = 10;

    static void floydWarshall(int[][] dist, int[][] pred) {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                pred[i][j] = (i == j) ? -1 : (dist[i][j] < INF ? i : -1);
            }
        }

        for (int k = 0; k < N; k++) {
            for (int i = 0; i < N; i++) {
                for (int j = 0; j < N; j++) {
                    if (dist[i][k] < INF && dist[k][j] < INF) {
                        int newDist = dist[i][k] + dist[k][j];
                        if (newDist < dist[i][j]) {
                            dist[i][j] = newDist;
                            pred[i][j] = pred[k][j];
                        }
                    }
                }
            }
        }
    }

    static void printMatrix(int[][] dist, String title) {
        System.out.println(title + ":");
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (dist[i][j] >= INF) {
                    System.out.print("INF ");
                } else {
                    System.out.print(dist[i][j] + " ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }

    static boolean hasNegativeCycle(int[][] dist) {
        for (int i = 0; i < N; i++) {
            if (dist[i][i] < 0) {
                return true;
            }
        }
        return false;
    }

    static void detectNegativeCycles(int[][] dist) {
        System.out.print("Vértices involucrados en ciclos negativos: ");
        boolean first = true;
        for (int i = 0; i < N; i++) {
            if (dist[i][i] < 0) {
                if (!first) System.out.print(", ");
                System.out.print(i);
                first = false;
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[][] adj = new int[N][N];
        Random rand = new Random();

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (i != j) {
                    adj[i][j] = rand.nextInt(151) - 50;
                }
            }
        }

        int[][] dist = new int[N][N];
        int[][] pred = new int[N][N];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                dist[i][j] = (i == j) ? 0 : (adj[i][j] != 0 ? adj[i][j] : INF);
            }
        }

        floydWarshall(dist, pred);
        printMatrix(dist, "Matriz de distancias mínimas inicial");

        if (hasNegativeCycle(dist)) {
            System.out.println("Se detectaron ciclos negativos.");
            detectNegativeCycles(dist);

            int[][] newAdj = new int[N][N];
            for (int i = 0; i < N; i++) {
                for (int j = 0; j < N; j++) {
                    if (i != j && adj[i][j] > 0) {
                        newAdj[i][j] = adj[i][j];
                    } else if (i == j) {
                        newAdj[i][j] = 0;
                    } else {
                        newAdj[i][j] = 0;
                    }
                }
            }

            int[][] newDist = new int[N][N];
            int[][] newPred = new int[N][N];
            for (int i = 0; i < N; i++) {
                for (int j = 0; j < N; j++) {
                    newDist[i][j] = (i == j) ? 0 : (newAdj[i][j] != 0 ? newAdj[i][j] : INF);
                }
            }

            floydWarshall(newDist, newPred);
            printMatrix(newDist, "Matriz de distancias mínimas después de eliminar aristas negativas");
        } else {
            System.out.println("No se detectaron ciclos negativos.");
        }
    }
}
