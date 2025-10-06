import java.util.*;

public class grafo1 {
    static class Edge {
        int u, v, w;

        Edge(int u, int v, int w) {
            this.u = Math.min(u, v);
            this.v = Math.max(u, v);
            this.w = w;
        }

        @Override
        public boolean equals(Object o) {
            if (!(o instanceof Edge)) return false;
            Edge e = (Edge) o;
            return u == e.u && v == e.v;
        }

        @Override
        public int hashCode() {
            return u * 1000 + v;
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

    static Set<String> edgesToSet(List<Edge> edges) {
        Set<String> set = new HashSet<>();
        for (Edge e : edges) {
            set.add(e.u + "-" + e.v);
        }
        return set;
    }

    static int calculateCost(List<Edge> edges) {
        int cost = 0;
        for (Edge e : edges) cost += e.w;
        return cost;
    }

    static List<Edge> primMST(int[][] adj, int n) {
        boolean[] visited = new boolean[n];
        int[] minWeight = new int[n];
        int[] parent = new int[n];
        Arrays.fill(minWeight, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);
        minWeight[0] = 0;

        List<Edge> mstEdges = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int u = -1;
            int min = Integer.MAX_VALUE;
            for (int j = 0; j < n; j++) {
                if (!visited[j] && minWeight[j] < min) {
                    min = minWeight[j];
                    u = j;
                }
            }
            if (u == -1) break;

            visited[u] = true;
            if (parent[u] != -1) {
                mstEdges.add(new Edge(parent[u], u, adj[parent[u]][u]));
            }

            for (int v = 0; v < n; v++) {
                if (!visited[v] && adj[u][v] > 0 && adj[u][v] < minWeight[v]) {
                    minWeight[v] = adj[u][v];
                    parent[v] = u;
                }
            }
        }
        return mstEdges;
    }

    static List<Edge> kruskalMST(int[][] adj, int n) {
        List<Edge> allEdges = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (adj[i][j] > 0) {
                    allEdges.add(new Edge(i, j, adj[i][j]));
                }
            }
        }
        Collections.sort(allEdges, (a, b) -> a.w - b.w);

        UnionFind uf = new UnionFind(n);
        List<Edge> mst = new ArrayList<>();
        for (Edge e : allEdges) {
            if (uf.union(e.u, e.v)) {
                mst.add(e);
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
                int weight = rand.nextInt(100) + 1;
                adj[i][j] = adj[j][i] = weight;
            }
        }

        List<Edge> primEdges = primMST(adj, n);
        int primCost = calculateCost(primEdges);

        List<Edge> kruskalEdges = kruskalMST(adj, n);
        int kruskalCost = calculateCost(kruskalEdges);

        System.out.println("Costo del MST con Prim: " + primCost);
        System.out.println("Costo del MST con Kruskal: " + kruskalCost);

        Set<String> primSet = edgesToSet(primEdges);
        Set<String> kruskalSet = edgesToSet(kruskalEdges);

        if (primSet.equals(kruskalSet)) {
            System.out.println("Ambos métodos generan el mismo conjunto de aristas.");
        } else {
            System.out.println("Los métodos generan conjuntos de aristas diferentes.");
            System.out.println("Aristas en Prim pero no en Kruskal:");
            Set<String> diffPrim = new HashSet<>(primSet);
            diffPrim.removeAll(kruskalSet);
            for (String e : diffPrim) {
                System.out.println(e);
            }
            System.out.println("Aristas en Kruskal pero no en Prim:");
            Set<String> diffKruskal = new HashSet<>(kruskalSet);
            diffKruskal.removeAll(primSet);
            for (String e : diffKruskal) {
                System.out.println(e);
            }
        }

        System.out.println("\nAristas del MST de Prim:");
        for (Edge e : primEdges) {
            System.out.println(e.u + "-" + e.v + " (peso: " + e.w + ")");
        }
        System.out.println("\nAristas del MST de Kruskal:");
        for (Edge e : kruskalEdges) {
            System.out.println(e.u + "-" + e.v + " (peso: " + e.w + ")");
        }
    }
}
