class Solution {
    public int residuePrefixes(String s) {
        int[] hash = new int[26];
        int ans = 0, dist = 0, len = 0;
        for(char ch: s.toCharArray()) {
            if(hash[ch - 'a'] == 0) dist++;
            hash[ch - 'a']++;
            len++;
            if(len % 3 == dist) ans++;
        }
        return ans;
    }
}