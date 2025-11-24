class Solution:
    def reverse(self, x: int) -> int:
        INT_MAX = (1 << 31) - 1
        INT_MIN = (-1 << 31) 
        if x > 0:
            y = x
            s = 1
        else:
            y = -1 * x
            s = -1
        a = 0
        while y > 0:
            z = y % 10
            a = a * 10 + z
            if a > INT_MAX or a < INT_MIN:
                return 0
            y //= 10
        return a * s
