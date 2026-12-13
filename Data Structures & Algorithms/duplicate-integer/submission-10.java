class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> already = new HashSet<>();

        for (int i = 0; i < nums.length; i++) {
            if (already.contains(nums[i])) {
                return true;
            }
            already.add(nums[i]);
        }
        return false;
    }
}