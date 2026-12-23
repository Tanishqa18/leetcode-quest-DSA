
class Solution {

    int[] tree;
    int n;

    public int[] leftmostBuildingQueries(int[] heights, int[][] queries) {
        n = heights.length;
        tree = new int[4 * n];

        build(heights, 1, 0, n - 1);

        int[] ans = new int[queries.length];

        for (int i = 0; i < queries.length; i++) {

            int a = queries[i][0];
            int b = queries[i][1];

            if (a > b) {
                int temp = a;
                a = b;
                b = temp;
            }

            if (a == b) {
                ans[i] = a;
            }
            else if (heights[a] < heights[b]) {
                ans[i] = b;
            }
            else {
                ans[i] = findFirst(
                    1, 0, n - 1, b + 1, heights[a]
                );
            }
        }

        return ans;
    }

    void build(int[] heights, int node, int start, int end) {

        if (start == end) {
            tree[node] = heights[start];
            return;
        }

        int mid = (start + end) / 2;

        build(heights, node * 2, start, mid);
        build(heights, node * 2 + 1, mid + 1, end);

        tree[node] = Math.max(
            tree[node * 2],
            tree[node * 2 + 1]
        );
    }

    int findFirst(int node, int start, int end,
                  int ql, int target) {

        if (end < ql || tree[node] <= target) {
            return -1;
        }

        if (start == end) {
            return start;
        }

        int mid = (start + end) / 2;

        int left = findFirst(
            node * 2, start, mid, ql, target
        );

        if (left != -1) {
            return left;
        }

        return findFirst(
            node * 2 + 1, mid + 1, end, ql, target
        );
    }
}
