
class Solution {
    public String kthDistinct(String[] arr, int k) {

        // Step 1: Count frequency of each string
        HashMap<String, Integer> map = new HashMap<>();

        for (String s : arr) {
            map.put(s, map.getOrDefault(s, 0) + 1);
        }

        // Step 2: Find the kth distinct string
        for (String s : arr) {
            if (map.get(s) == 1) {
                k--;

                if (k == 0) {
                    return s;
                }
            }
        }

        // Step 3: If kth distinct string doesn't exist
        return "";
    }
}
