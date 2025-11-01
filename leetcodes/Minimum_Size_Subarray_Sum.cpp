class Solution {
public:
    int minSubArrayLen(int target, vector<int>& nums) {
        int left = 0, right = 0, sum = 0, ans = INT_MAX;
        while(right < nums.size()) {
            sum += nums[right];
            while((sum - nums[left]) >= target) {
                sum -= nums[left];
                left++;
            }
            right++;
            if(sum >= target) {
                ans = min(right - left , ans);
            } 
        }
        if(ans == INT_MAX) return 0;
        return ans;
    }
};