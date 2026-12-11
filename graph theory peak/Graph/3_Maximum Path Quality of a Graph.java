
class Solution {
    int ans = 0;
    int[] values;
    boolean[] visited;
    List<int[]>[] graph;

    public int maximalPathQuality(int[] values, int[][] edges, int maxTime) {
        int n = values.length;

        this.values = values;
        visited = new boolean[n];

        graph = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int[] e : edges) {
            graph[e[0]].add(new int[]{e[1], e[2]});
            graph[e[1]].add(new int[]{e[0], e[2]});
        }

        visited[0] = true;

        dfs(0, 0, values[0], maxTime);

        return ans;
    }

    void dfs(int node, int time, int score, int maxTime) {
        if (node == 0) {
            ans = Math.max(ans, score);
        }

        for (int[] edge : graph[node]) {
            int next = edge[0];
            int cost = edge[1];

            if (time + cost > maxTime) {
                continue;
            }

            int newScore = score;
            boolean firstVisit = !visited[next];

            if (firstVisit) {
                visited[next] = true;
                newScore += values[next];
            }

            dfs(next, time + cost, newScore, maxTime);

            if (firstVisit) {
                visited[next] = false;
            }
        }
    }
}
