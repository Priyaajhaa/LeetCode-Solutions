
class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();

        // Store each number and its index
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        // Perform operations
        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];

            int index = map.get(oldVal);

            nums[index] = newVal;

            map.remove(oldVal);
            map.put(newVal, index);
        }

        return nums;
    }
}
