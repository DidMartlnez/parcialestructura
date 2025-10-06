import java.util.*;

public class grafo8 {
    private final Map<String, List<String>> adj;

    public grafo8() {
        adj = new HashMap<>();
    }

    public void agregarUsuario(String usuario) {
        if (!adj.containsKey(usuario)) {
            adj.put(usuario, new ArrayList<>());
        }
    }

    public void agregarAmistad(String u1, String u2) {
        agregarUsuario(u1);
        agregarUsuario(u2);
        adj.get(u1).add(u2);
        adj.get(u2).add(u1);
    }

    public List<String> recomendarAmigos(String usuario) {
        Set<String> recomendaciones = new HashSet<>();
        if (!adj.containsKey(usuario)) {
            return new ArrayList<>();
        }

        List<String> amigos = adj.get(usuario);

        for (String amigo : amigos) {
            List<String> amigosDeAmigo = adj.get(amigo);
            if (amigosDeAmigo != null) {
                for (String recomendado : amigosDeAmigo) {
                    if (!recomendado.equals(usuario) && !amigos.contains(recomendado)) {
                        recomendaciones.add(recomendado);
                    }
                }
            }
        }

        return new ArrayList<>(recomendaciones);
    }

    public int rutaMasCorta(String u1, String u2) {
        if (!adj.containsKey(u1) || !adj.containsKey(u2)) {
            return -1;
        }
        if (u1.equals(u2)) {
            return 0;
        }

        Queue<String> cola = new LinkedList<>();
        Map<String, Integer> distancia = new HashMap<>();
        cola.add(u1);
        distancia.put(u1, 0);

        while (!cola.isEmpty()) {
            String actual = cola.poll();
            int dist = distancia.get(actual);

            for (String vecino : adj.get(actual)) {
                if (!distancia.containsKey(vecino)) {
                    distancia.put(vecino, dist + 1);
                    cola.add(vecino);
                    if (vecino.equals(u2)) {
                        return dist + 1;
                    }
                }
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        grafo8 rs = new grafo8();
        rs.agregarAmistad("Alice", "Bob");
        rs.agregarAmistad("Bob", "Charlie");
        rs.agregarAmistad("Alice", "Charlie");
        rs.agregarAmistad("Charlie", "David");

        System.out.println("Recomendaciones para Alice: " + rs.recomendarAmigos("Alice"));
        System.out.println("Ruta más corta Alice a David: " + rs.rutaMasCorta("Alice", "David"));
    }
}
