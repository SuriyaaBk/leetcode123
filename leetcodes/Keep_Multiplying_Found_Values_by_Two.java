class Solution {
    public int findFinalValue(int[] nums, int original) {
        int bits = 0;
        for(int i = 0; i < nums.length; i++) {
            if(nums[i] % original == 0) {
                int n = nums[i] / original;
                if((n & (n - 1)) == 0) bits |= n;
            }
        }
        return original * (++bits & -bits);
    }
}