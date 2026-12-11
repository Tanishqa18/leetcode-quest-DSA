
class Solution {
    boolean[] visited;
    List<Integer>[] graph;
    int vertices;
    int edges;

    public int countCompleteComponents(int n, int[][] edges) {
        graph = new ArrayList[n];
        visited = new boolean[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int[] edge : edges) {
            graph[edge[0]].add(edge[1]);
            graph[edge[1]].add(edge[0]);
        }

        int count = 0;

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                vertices = 0;
                this.edges = 0;

                dfs(i);

                if (this.edges / 2 == vertices * (vertices - 1) / 2) {
                    count++;
                }
            }
        }

        return count;
    }

    void dfs(int node) {
        visited[node] = true;
        vertices++;
        edges += graph[node].size();

        for (int next : graph[node]) {
            if (!visited[next]) {
                dfs(next);
            }
        }
    }
}
