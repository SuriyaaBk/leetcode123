class Solution {
public:
    int countPermutations(vector<int>& complexity) {
        int mod = 1000000007, ans = 1;
        for(int i = 1; i < complexity.size(); i++) {
            if(complexity[i] <= complexity[0]) return 0;
            else ans = ((long)ans * i) % mod;
        }
        return ans;
    }
};