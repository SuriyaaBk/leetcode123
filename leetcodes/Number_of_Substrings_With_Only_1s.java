class Solution {
    public int numSub(String s) {
        int ans = 0, c = 0, mod = 1000000007;
        for(char ch: s.toCharArray()) {
            if(ch == '1') {
                c = (++c) % mod;
                ans = (ans + c) % mod;
            } else c = 0;
        }  
        return ans;
    }
}