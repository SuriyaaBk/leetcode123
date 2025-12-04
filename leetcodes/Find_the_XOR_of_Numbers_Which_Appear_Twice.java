class Solution {
    public int duplicateNumbersXOR(int[] nums) {
        int ans = 0;
        int[] hash = new int[51];
        for(int i = 0; i < nums.length; i++) {
            hash[nums[i]]++;
            if(hash[nums[i]] == 2) ans ^= nums[i];
        }
        return ans;
    }
}