class Solution {
public:
    int maxProduct(vector<int>& nums) {
        int ans = nums[0], MIN = nums[0], MAX = nums[0];
        for(int i = 1; i < nums.size(); i++) {
            if(nums[i] < 0) {
                int temp = MAX;
                MAX = MIN;
                MIN = temp;
            }
            MAX = max(nums[i] , nums[i] * MAX);
            MIN = min(nums[i] , nums[i] * MIN);
            ans = max(ans , MAX);
        }
        return ans;
    }
};