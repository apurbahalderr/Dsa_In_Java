class Solution {
    private int func(int[][] triangle, int n) {
        int[] front = new int[n];
        int[] cur = new int[n];
        for (int j = 0; j < n; j++) {
            front[j] = triangle[n - 1][j];
        }
        for (int i = n - 2; i >= 0; i--) {
            for (int j = i; j >= 0; j--) {
                int down = triangle[i][j] + front[j];
                int diagonal = triangle[i][j] + front[j + 1];
                cur[j] = Math.min(down, diagonal);
            }
            front = cur.clone();
        }
        return front[0];
    }
    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        int[][] arr = new int[n][];
        for (int i = 0; i < n; i++) {
            arr[i] = new int[triangle.get(i).size()];

            for (int j = 0; j < triangle.get(i).size(); j++) {
                arr[i][j] = triangle.get(i).get(j);
            }
        }
        return func(arr, n);
    }
}