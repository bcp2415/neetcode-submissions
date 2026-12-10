class Solution {
    public int search(int[] nums, int target) {
        int low = 0;
        int high = nums.length - 1;
        return search(nums, target, low, high);    
    }

    private int search(int[] nums, int target, int low, int high) {

        if (low > high) {
            return -1;
        }

        int mid = low + ((high - low) / 2);
        int maybe = nums[mid];

        if (maybe == target) {
            return mid;
        } else if (maybe < target) {
            low = mid + 1;
            return search(nums, target, low, high);
        } else {
            high = mid - 1;
            return search(nums, target, low, high);
        }
        
    }
    
}
