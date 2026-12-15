from collections import Counter
from typing import List

class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:
        count = Counter(nums)  # {num: frequency}

        # buckets[c] = numbers that appear exactly c times
        buckets = [[] for _ in range(len(nums) + 1)]
        for num, cnt in count.items():
            buckets[cnt].append(num)

        # Scan from highest count down
        res = []
        for i in range(len(buckets) - 1, 0, -1):
            for num in buckets[i]:
                res.append(num)
                if len(res) == k:
                    return res
        return res