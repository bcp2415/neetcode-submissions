class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> n = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int maybe = target - nums[i];

            if (n.containsKey(maybe)) {
                return new int[]{n.get(maybe), i};
            }

            n.put(nums[i], i);
        }

        return new int[]{0, 0};
    }
}
