class Solution:
    def isValid(self, s: str) -> bool:
        n = len(s)
        a = list(s)
        ind = 0
        for i in range(0,n):
            if s[i] == '(' or s[i] == '[' or s[i] == '{':
                a[ind] = s[i]
                ind += 1
            else:
                ind -= 1
                if ind < 0:
                    return False
                    break
                elif s[i] == ')' and a[ind] != '(':
                    return False
                    break
                elif s[i] == ']' and a[ind] != '[':
                    return False
                    break
                elif s[i] == '}' and a[ind] != '{':
                    return False
                    break
        else:
            if ind != 0:
                return False
            else:
                return True