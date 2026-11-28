import java.util.*;

public class Dijkstra {

    static class Edge {
        int to;
        int weight;

        Edge(int to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    static class Node implements Comparable<Node> {
        int vertex;
        int dist;

        Node(int vertex, int dist) {
            this.vertex = vertex;
            this.dist = dist;
        }

        @Override
        public int compareTo(Node other) {
            return Integer.compare(this.dist, other.dist);
        }
    }

    public static int[] dijkstra(int n, List<List<Edge>> adj, int start) {
        int[] dist = new int[n + 1];
        boolean[] visited = new boolean[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);

        PriorityQueue<Node> pq = new PriorityQueue<>();
        dist[start] = 0;
        pq.add(new Node(start, 0));

        while (!pq.isEmpty()) {
            Node current = pq.poll();
            int u = current.vertex;

            // Nếu đỉnh đã được chọn trước đó thì bỏ qua
            if (visited[u]) {
                continue;
            }
            visited[u] = true;

            for (Edge e : adj.get(u)) {
                int v = e.to;
                int w = e.weight;

                if (!visited[v] && dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    pq.add(new Node(v, dist[v]));
                }
            }
        }
        return dist;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Nhập số đỉnh n và số cạnh m (đánh số đỉnh từ 1 đến n)
        int n = sc.nextInt();
        int m = sc.nextInt();

        List<List<Edge>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        // Nhập m cạnh: u v w (đồ thị vô hướng)
        for (int i = 0; i < m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            int w = sc.nextInt();
            adj.get(u).add(new Edge(v, w));
            adj.get(v).add(new Edge(u, w));
        }

        // Nhập đỉnh nguồn
        int start = sc.nextInt();

        int[] dist = dijkstra(n, adj, start);

        // In khoảng cách ngắn nhất từ đỉnh nguồn tới các đỉnh còn lại
        for (int i = 1; i <= n; i++) {
            if (i == start) continue;
            if (dist[i] == Integer.MAX_VALUE) {
                System.out.println(start + " -> " + i + ": Không có đường đi");
            } else {
                System.out.println(start + " -> " + i + ": " + dist[i]);
            }
        }

        sc.close();
    }
}
