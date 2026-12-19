class Solution:
    def isPrefixString(self, s: str, words: list[str]) -> bool:
        n = len(s)
        i = 0
        for j in words:
            for k in j:
                if i < n and k == s[i]:
                    i+=1
                else:
                    return False
            if i == n:
                return True
        return False