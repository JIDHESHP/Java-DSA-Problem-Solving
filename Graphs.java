import java.util.*;

/** Graph traversal and shortest-path patterns. Vertices are numbered 0..n-1. */
public class Graphs {
    // 1. Number of islands — O(rows * cols)
    public static int numIslands(char[][] grid) {
        if (grid.length == 0) return 0;
        int rows = grid.length, cols = grid[0].length, count = 0;
        int[] dr = {-1, 1, 0, 0}, dc = {0, 0, -1, 1};
        for (int r = 0; r < rows; r++) for (int c = 0; c < cols; c++) {
            if (grid[r][c] == '1') {
                count++;
                Queue<int[]> q = new ArrayDeque<>(); q.offer(new int[]{r, c}); grid[r][c] = '0';
                while (!q.isEmpty()) {
                    int[] p = q.poll();
                    for (int d = 0; d < 4; d++) {
                        int nr = p[0] + dr[d], nc = p[1] + dc[d];
                        if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] == '1') {
                            grid[nr][nc] = '0'; q.offer(new int[]{nr, nc});
                        }
                    }
                }
            }
        }
        return count;
    }

    // 2. Course schedule / cycle detection in directed graph — O(V+E)
    public static boolean canFinish(int n, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        int[] indegree = new int[n];
        for (int[] p : prerequisites) { adj.get(p[1]).add(p[0]); indegree[p[0]]++; }
        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < n; i++) if (indegree[i] == 0) q.offer(i);
        int done = 0;
        while (!q.isEmpty()) {
            int u = q.poll(); done++;
            for (int v : adj.get(u)) if (--indegree[v] == 0) q.offer(v);
        }
        return done == n;
    }

    // 3. Dijkstra shortest paths for non-negative edge weights — O((V+E) log V)
    public static long[] dijkstra(int n, List<List<int[]>> graph, int source) {
        long[] dist = new long[n]; Arrays.fill(dist, Long.MAX_VALUE);
        dist[source] = 0;
        PriorityQueue<long[]> pq = new PriorityQueue<>(Comparator.comparingLong(a -> a[1]));
        pq.offer(new long[]{source, 0});
        while (!pq.isEmpty()) {
            long[] cur = pq.poll(); int u = (int) cur[0]; long d = cur[1];
            if (d != dist[u]) continue;
            for (int[] edge : graph.get(u)) {
                int v = edge[0], w = edge[1];
                if (dist[v] > d + w) { dist[v] = d + w; pq.offer(new long[]{v, dist[v]}); }
            }
        }
        return dist;
    }
}
