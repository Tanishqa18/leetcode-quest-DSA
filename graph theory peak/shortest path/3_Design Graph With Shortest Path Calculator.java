class Graph {

    List<List<int[]>> adj;
    int n;

    public Graph(int n, int[][] edges) {

        this.n = n;
        adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] e : edges) {
            adj.get(e[0]).add(new int[]{e[1], e[2]});
        }
    }

    public void addEdge(int[] edge) {

        adj.get(edge[0]).add(new int[]{edge[1], edge[2]});
    }

    public int shortestPath(int node1, int node2) {

        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> a[1] - b[1]
        );

        dist[node1] = 0;
        pq.offer(new int[]{node1, 0});

        while (!pq.isEmpty()) {

            int[] curr = pq.poll();

            int node = curr[0];
            int cost = curr[1];

            if (cost > dist[node]) {
                continue;
            }

            if (node == node2) {
                return cost;
            }

            for (int[] edge : adj.get(node)) {

                int next = edge[0];
                int weight = edge[1];

                if (cost + weight < dist[next]) {

                    dist[next] = cost + weight;

                    pq.offer(new int[]{next, dist[next]});
                }
            }
        }

        return -1;
    }
}
