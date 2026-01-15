class Solution {
    public int diagonalSum(int[][] mat) {
        int sum = 0, n = mat.length - 1;
        for(int i = 0; i <= n; i++) sum += mat[i][i] + mat[i][n-i];
        if(n % 2 == 0) sum -= mat[n/2][n/2];
        return sum;
    }
}