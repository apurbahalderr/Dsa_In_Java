class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> Map = new HashMap<>();
        for (String str : arr) {
            Map.put(str, Map.getOrDefault(str, 0) + 1);
        }
        for (String str : arr) {
            if (Map.get(str) == 1) {
                k--;
            }
            if (k == 0) {
                return str;
            }
        }
        return "";
    }
}