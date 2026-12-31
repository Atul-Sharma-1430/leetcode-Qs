class Solution {
    public int findCenter(int[][] edges) {
        int first = edges[0][0];
        int sec = edges[0][1];

        int count1 = 1;
        int count2 = 1;

        for (int i = 1; i < edges.length; i++) {
            if (edges[i][0] == first || edges[i][1] == first) {
                count1++;
            }

            if (edges[i][0] == sec || edges[i][1] == sec) {
                count2++;
            }
        }

        if (count1 == edges.length) {
            return first;
        }

        return sec;

        // Map<Integer, Integer> map = new HashMap<>();

        // for (int[] edge : edges) {
        //     map.put(edge[0], map.getOrDefault(edge[0], 0) + 1);
        //     map.put(edge[1], map.getOrDefault(edge[1], 0) + 1);
        // }

        // int n = edges.length;

        // for (int key : map.keySet()) {
        //     if (map.get(key) == n) {
        //         return key;
        //     }
        // }

        // return -1;
    }
}