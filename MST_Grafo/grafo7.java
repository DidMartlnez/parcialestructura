import java.util.*;

public class grafo7 {
    static final int N = 10;

    static void warshall(int[][] adj) {
        for (int k = 0; k < N; k++) {
            for (int i = 0; i < N; i++) {
                for (int j = 0; j < N; j++) {
                    if (adj[i][k] == 1 && adj[k][j] == 1) {
                        adj[i][j] = 1;
                    }
                }
            }
        }
    }

    static boolean isStronglyConnected(int[][] R) {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (i != j && R[i][j] == 0) {
                    return false;
                }
            }
        }
        return true;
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

        void union(int x, int y) {
            int px = find(x), py = find(y);
            if (px != py) parent[px] = py;
        }
    }

    static void findSCCs(int[][] R) {
        UnionFind uf = new UnionFind(N);
        for (int i = 0; i < N; i++) {
            for (int j = i + 1; j < N; j++) {
                if (R[i][j] == 1 && R[j][i] == 1) {
                    uf.union(i, j);
                }
            }
        }

        Map<Integer, List<Integer>> components = new HashMap<>();
        for (int i = 0; i < N; i++) {
            int root = uf.find(i);
            components.computeIfAbsent(root, k -> new ArrayList<>()).add(i);
        }

        List<List<Integer>> sccs = new ArrayList<>(components.values());
        Collections.sort(sccs, (a, b) -> Integer.compare(a.get(0), b.get(0)));
        for (List<Integer> comp : sccs) {
            Collections.sort(comp);
        }

        System.out.println("Componentes fuertemente conexos:");
        for (int i = 0; i < sccs.size(); i++) {
            List<Integer> comp = sccs.get(i);
            System.out.print("CFC" + (i + 1) + ": [");
            for (int j = 0; j < comp.size(); j++) {
                char label = (char) ('A' + comp.get(j));
                System.out.print(label);
                if (j < comp.size() - 1) System.out.print(", ");
            }
            System.out.println("]");
        }
    }

    public static void main(String[] args) {
        int[][] adj = new int[N][N];
        Random rand = new Random();

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (i != j) {
                    adj[i][j] = rand.nextBoolean() ? 1 : 0;
                } else {
                    adj[i][j] = 1;
                }
            }
        }

        int[][] R = new int[N][N];
        for (int i = 0; i < N; i++) {
            System.arraycopy(adj[i], 0, R[i], 0, N);
        }

        warshall(R);

        if (isStronglyConnected(R)) {
            System.out.println("El grafo es fuertemente conexo.");
        } else {
            System.out.println("El grafo no es fuertemente conexo.");
            findSCCs(R);
        }
    }
}
