class Solution:
    def minDeletion(self, s: str, k: int) -> int:
        fre = [0] * 26
        for i in range(len(s)):
            fre[ord(s[i]) - ord('a')]+=1
        
        fre.sort()

        cnt = 0 
        for i in range(26 - k):
            cnt+=fre[i]

        return cnt