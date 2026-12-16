class Solution {

    public long minimumWeight(int n, int[][] edges, int src1, int src2, int dest) {

        List<List<int[]>> adj = new ArrayList<>();
        List<List<int[]>> rev = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
            rev.add(new ArrayList<>());
        }

        for (int[] e : edges) {
            adj.get(e[0]).add(new int[]{e[1], e[2]});
            rev.get(e[1]).add(new int[]{e[0], e[2]});
        }

        long[] d1 = dijkstra(adj, src1, n);
        long[] d2 = dijkstra(adj, src2, n);
        long[] d3 = dijkstra(rev, dest, n);

        long ans = Long.MAX_VALUE;

        for (int i = 0; i < n; i++) {

            if (d1[i] == Long.MAX_VALUE ||
                d2[i] == Long.MAX_VALUE ||
                d3[i] == Long.MAX_VALUE) {
                continue;
            }

            ans = Math.min(ans, d1[i] + d2[i] + d3[i]);
        }

        return ans == Long.MAX_VALUE ? -1 : ans;
    }

    private long[] dijkstra(List<List<int[]>> adj, int src, int n) {

        long[] dist = new long[n];
        Arrays.fill(dist, Long.MAX_VALUE);

        PriorityQueue<long[]> pq = new PriorityQueue<>(
            (a, b) -> Long.compare(a[1], b[1])
        );

        dist[src] = 0;
        pq.offer(new long[]{src, 0});

        while (!pq.isEmpty()) {

            long[] curr = pq.poll();

            int node = (int) curr[0];
            long d = curr[1];

            if (d > dist[node]) {
                continue;
            }

            for (int[] edge : adj.get(node)) {

                int next = edge[0];
                long weight = edge[1];

                if (d + weight < dist[next]) {

                    dist[next] = d + weight;

                    pq.offer(new long[]{next, dist[next]});
                }
            }
        }

        return dist;
    }
}
