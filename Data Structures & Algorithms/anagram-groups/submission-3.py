from collections import defaultdict
from typing import List

class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
        result = defaultdict(list)          # key -> list of strings

        for s in strs:
            result[self.get_signature(s)].append(s)

        return list(result.values())

    def get_signature(self, s: str) -> tuple:
        count = [0] * 26
        for c in s:
            count[ord(c) - ord('a')] += 1
        return tuple(count)                 # tuple is hashable, so it can be a dict key