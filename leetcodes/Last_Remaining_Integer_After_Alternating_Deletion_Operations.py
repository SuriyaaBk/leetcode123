class Solution:
    def lastInteger(self, n: int) -> int:
        mask = 0xAAAAAAAAAAAAAAAA
        return 1 + (mask & (n - 1))