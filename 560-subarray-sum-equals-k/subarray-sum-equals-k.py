class Solution:
    def subarraySum(self, nums: List[int], k: int) -> int:
        map = {}
        map[0] = 1
        sum = 0
        ans = 0
        for num in nums:
            sum+=num
            count = map.get(sum - k, 0)
            ans+=count
            map[sum] = map.get(sum,0)+1

        return ans