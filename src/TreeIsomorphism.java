import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class TreeIsomorphism {
    private final Graph graph;

    public TreeIsomorphism(Graph graph) {
        if (graph == null) {
            throw new IllegalArgumentException("graph nao pode ser nulo");
        }
        this.graph = graph;
    }

    public Graph getGraph() {
        return graph;
    }

    public boolean isTree() {
        int V = graph.V();
        int E = graph.E();
        if (E != V - 1) return false;

        boolean[] visited = new boolean[V];
        Queue<Integer> queue = new LinkedList<>();
        queue.add(0);
        visited[0] = true;
        int count = 1;

        while (!queue.isEmpty()) {
            int v = queue.poll();
            for (int w : graph.adj(v)) {
                if (!visited[w]) {
                    visited[w] = true;
                    count++;
                    queue.add(w);
                }
            }
        }

        return count == V;
    }

    public String getValidationMessage() {
        int V = graph.V();
        int E = graph.E();

        if (E != V - 1) {
            return String.format(
                "INVALIDO: esperava %d arestas para %d vertices, mas encontrou %d. " +
                "Pode conter ciclos ou ser desconexo.",
                V - 1, V, E
            );
        }

        boolean[] visited = new boolean[V];
        java.util.Queue<Integer> queue = new java.util.LinkedList<>();
        queue.add(0);
        visited[0] = true;
        int count = 1;

        while (!queue.isEmpty()) {
            int v = queue.poll();
            for (int w : graph.adj(v)) {
                if (!visited[w]) {
                    visited[w] = true;
                    count++;
                    queue.add(w);
                }
            }
        }

        if (count != V) {
            return String.format(
                "INVALIDO: grafo desconexo. Apenas %d de %d vertices sao alcancaveis a partir do vertice 0.",
                count, V
            );
        }

        return "VALIDO: o grafo representa uma arvore com " + V + " vertices e " + E + " arestas.";
    }

    public int[] getCenters() {
        int V = graph.V();

        int[] degree = new int[V];
        for (int v = 0; v < V; v++) {
            for (int w : graph.adj(v)) {
                degree[v]++;
            }
        }

        if (V == 1) return new int[]{0};
        if (V == 2) return new int[]{0, 1};

        java.util.Queue<Integer> leaves = new java.util.LinkedList<>();
        for (int v = 0; v < V; v++) {
            if (degree[v] <= 1) leaves.add(v);
        }

        int processed = leaves.size();

        while (processed < V) {
            java.util.Queue<Integer> newLeaves = new java.util.LinkedList<>();
            for (int u : leaves) {
                for (int w : graph.adj(u)) {
                    degree[w]--;
                    if (degree[w] == 1) {
                        newLeaves.add(w);
                    }
                }
            }
            processed += newLeaves.size();
            leaves = newLeaves;
        }

        int[] centers = new int[leaves.size()];
        int i = 0;
        for (int c : leaves) centers[i++] = c;
        return centers;
    }

    public String getCanonicalEncoding() {
        int[] centers = getCenters();
        if (centers.length == 1) return encode(centers[0], -1);

        String code0 = encode(centers[0], centers[1]);
        String code1 = encode(centers[1], centers[0]);
        return code0.compareTo(code1) <= 0 ? code0 : code1;
    }

    private String encode(int root, int parent) {
        List<String> childCodes = new ArrayList<String>();

        for (int child : graph.adj(root)) {
            if (child == parent) continue;
            childCodes.add(encode(child, root));
        }

        Collections.sort(childCodes);

        StringBuilder sb = new StringBuilder("(");
        for (String code : childCodes) sb.append(code);
        sb.append(")");

        return sb.toString();
    }
}