import java.util.*;

public class grafo5 {
    static final int INF = Integer.MAX_VALUE / 2;
    static final int N = 10;

    static void dijkstra(int[][] adj, int src, int[] dist, int[] pred) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> dist[a] - dist[b]);
        Arrays.fill(dist, INF);
        Arrays.fill(pred, -1);
        dist[src] = 0;
        pq.add(src);

        while (!pq.isEmpty()) {
            int u = pq.poll();
            for (int v = 0; v < N; v++) {
                if (adj[u][v] > 0) {
                    int alt = dist[u] + adj[u][v];
                    if (alt < dist[v]) {
                        dist[v] = alt;
                        pred[v] = u;
                        pq.add(v);
                    }
                }
            }
        }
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

        long[] totalDistances = new long[N];
        int[] dist = new int[N];
        int[] pred = new int[N];

        for (int src = 0; src < N; src++) {
            dijkstra(adj, src, dist, pred);
            for (int i = 0; i < N; i++) {
                if (dist[i] < INF) {
                    totalDistances[src] += dist[i];
                }
            }
        }

        int centralVertex = 0;
        long minSum = totalDistances[0];
        for (int i = 1; i < N; i++) {
            if (totalDistances[i] < minSum) {
                minSum = totalDistances[i];
                centralVertex = i;
            }
        }

        System.out.println("Vértice más central: " + centralVertex);
        System.out.println("Suma total de distancias desde él: " + minSum);

        System.out.println("\nSuma de distancias desde cada vértice:");
        for (int i = 0; i < N; i++) {
            System.out.println("Vértice " + i + ": " + totalDistances[i]);
        }
    }
}
