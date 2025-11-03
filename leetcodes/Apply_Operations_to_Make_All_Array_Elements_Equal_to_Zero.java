class Solution {
    public boolean checkArray(int[] nums, int k) {
        int val = 0;
        for(int i = 0; i < nums.length; i++) {
            if(val > nums[i]) return false;
            nums[i] -= val;
            val += nums[i];
            if(i >= k - 1) val -= nums[i - k + 1];
        }
        return val == 0;
    }
}