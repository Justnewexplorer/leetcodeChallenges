class Solution {
    int[] parent;
    public boolean[] friendRequests(
        int n,
        int[][] restrictions,
        int[][] requests
    ) {

        parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int pu = find(u);
            int pv = find(v);

            // Already in the same group
            if (pu == pv) {
                result[i] = true;
                continue;
            }

            boolean valid = true;

            // Check all restrictions
            for (int[] restriction : restrictions) {

                int x = find(restriction[0]);
                int y = find(restriction[1]);

                if ((x == pu && y == pv) ||
                    (x == pv && y == pu)) {

                    valid = false;
                    break;
                }
            }

            if (valid) {
                parent[pu] = pv;
                result[i] = true;
            } else {
                result[i] = false;
            }
        }
        return result;
    }

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
}
