import java.util.*;

public class grafo3 {
    static class Edge {
        int u, v, w;

        Edge(int u, int v, int w) {
            this.u = Math.min(u, v);
            this.v = Math.max(u, v);
            this.w = w;
        }

        @Override
        public String toString() {
            return u + "-" + v + " (peso: " + w + ")";
        }
    }

    static class UnionFind {
        int[] parent;

        UnionFind(int n) {
            parent = new int[n];
            for (int i = 0; i < n; i++) parent[i] = i;
        }

        int find(int x) {
            if (parent[x] != x) parent[x] = find(parent[x]);
            return parent[x];
        }

        boolean union(int x, int y) {
            int px = find(x), py = find(y);
            if (px == py) return false;
            parent[px] = py;
            return true;
        }
    }

    static int calculateCost(List<Edge> edges) {
        int cost = 0;
        for (Edge e : edges) cost += e.w;
        return cost;
    }

    static List<Edge> kruskalMST(int[][] adj, int n, int[] cyclesDetected) {
        List<Edge> allEdges = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (adj[i][j] != 0) {
                    allEdges.add(new Edge(i, j, adj[i][j]));
                }
            }
        }
        Collections.sort(allEdges, (a, b) -> a.w - b.w);

        System.out.println("Aristas ordenadas por peso:");
        for (Edge e : allEdges) {
            System.out.println(e);
        }

        UnionFind uf = new UnionFind(n);
        List<Edge> mst = new ArrayList<>();
        cyclesDetected[0] = 0;
        for (Edge e : allEdges) {
            if (uf.find(e.u) == uf.find(e.v)) {
                cyclesDetected[0]++;
            } else {
                if (uf.union(e.u, e.v)) {
                    mst.add(e);
                }
            }
            if (mst.size() == n - 1) break;
        }
        return mst;
    }

    public static void main(String[] args) {
        int n = 10;
        int[][] adj = new int[n][n];
        Random rand = new Random();

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int weight = rand.nextInt(201) - 100; // Pesos entre -100 y 100
                adj[i][j] = adj[j][i] = weight;
            }
        }

        int[] cyclesDetected = new int[1];
        List<Edge> mstEdges = kruskalMST(adj, n, cyclesDetected);

        int totalCost = calculateCost(mstEdges);
        System.out.println("\nNúmero de ciclos potenciales detectados y descartados: " + cyclesDetected[0]);
        System.out.println("Costo total del MST: " + totalCost);
        System.out.println("\nAristas del MST:");
        for (Edge e : mstEdges) {
            System.out.println(e);
        }
    }
}
