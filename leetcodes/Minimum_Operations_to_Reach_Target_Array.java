class Solution {
    public int minOperations(int[] nums, int[] target) {
        int[] hash = new int[100001];
        int ans = 0;
        for(int i = 0; i < nums.length; i++) {
            if(nums[i] != target[i]) {
                if(hash[nums[i]] != 1) ans += 1;
                hash[nums[i]] = 1;
            }
        }
        return ans;
    }
}