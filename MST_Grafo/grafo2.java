import java.util.*;

public class grafo2 {
    static class Edge {
        int u, v, w;

        Edge(int u, int v, int w) {
            this.u = Math.min(u, v);
            this.v = Math.max(u, v);
            this.w = w;
        }
    }

    static int calculateCost(List<Edge> edges) {
        int cost = 0;
        for (Edge e : edges) cost += e.w;
        return cost;
    }

    static List<Integer> primMSTModified(int[][] adj, int n, int[] comparisons) {
        boolean[] visited = new boolean[n];
        int[] minWeight = new int[n];
        int[] parent = new int[n];
        Arrays.fill(minWeight, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);
        minWeight[0] = 0;

        List<Edge> mstEdges = new ArrayList<>();
        List<Integer> selectionOrder = new ArrayList<>();
        comparisons[0] = 0; 

        for (int i = 0; i < n; i++) {
            int u = -1;
            int min = Integer.MAX_VALUE;
            for (int j = 0; j < n; j++) {
                if (!visited[j]) {
                    comparisons[0]++;
                    if (minWeight[j] < min) {
                        min = minWeight[j];
                        u = j;
                    }
                }
            }
            if (u == -1) break;

            visited[u] = true;
            selectionOrder.add(u);
            if (parent[u] != -1) {
                mstEdges.add(new Edge(parent[u], u, adj[parent[u]][u]));
            }

            for (int v = 0; v < n; v++) {
                if (!visited[v] && adj[u][v] > 0) {
                    comparisons[0]++; 
                    if (adj[u][v] < minWeight[v]) {
                        minWeight[v] = adj[u][v];
                        parent[v] = u;
                    }
                }
            }
        }
        return selectionOrder;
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

        int[] comparisons = new int[1];
        List<Integer> order = primMSTModified(adj, n, comparisons);

        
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

        int totalCost = calculateCost(mstEdges);

        System.out.println("Orden de selección de vértices: " + order);
        System.out.println("Costo total del MST: " + totalCost);
        System.out.println("Número total de comparaciones de peso: " + comparisons[0]);

        System.out.println("\nAristas del MST:");
        for (Edge e : mstEdges) {
            System.out.println(e.u + "-" + e.v + " (peso: " + e.w + ")");
        }
    }
}
