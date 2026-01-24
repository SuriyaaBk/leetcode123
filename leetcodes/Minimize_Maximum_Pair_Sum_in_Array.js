var minPairSum = function(nums) {
    nums.sort((a, b) => a - b);
    let max_sum = 0, l = 0, r = nums.length - 1;
    while(l < r) {
        max_sum = Math.max(max_sum, nums[l++] + nums[r--]);
    }
    return max_sum;
};