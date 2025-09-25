package principal;

import java.util.*;

public class Main {
    static class Edge {
        int to, weight;
        Edge(int to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        for (int i = 1; i <= N; i++) {
            int n = sc.nextInt();
            int m = sc.nextInt();
            int S = sc.nextInt();
            int T = sc.nextInt();
            List<Edge>[] graph = new List[n];
            for (int j = 0; j < n; j++) {
                graph[j] = new ArrayList<>();
            }
            for (int j = 0; j < m; j++) {
                int u = sc.nextInt();
                int v = sc.nextInt();
                int w = sc.nextInt();
                graph[u].add(new Edge(v, w));
                graph[v].add(new Edge(u, w));
            }
            int[] dist = new int[n];
            Arrays.fill(dist, Integer.MAX_VALUE);
            dist[S] = 0;
            PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> dist[a] - dist[b]);
            pq.offer(S);
            while (!pq.isEmpty()) {
                int u = pq.poll();
                if (u == T) {
                    break;
                }
                for (Edge e : graph[u]) {
                    int v = e.to;
                    int w = e.weight;
                    if (dist[u] != Integer.MAX_VALUE && dist[u] + w < dist[v]) {
                        dist[v] = dist[u] + w;
                        pq.offer(v);
                    }
                }
            }
            if (dist[T] == Integer.MAX_VALUE) {
                System.out.println("Case #" + i + ": unreachable");
            } else {
                System.out.println("Case #" + i + ": " + dist[T]);
            }
        }
    }
}