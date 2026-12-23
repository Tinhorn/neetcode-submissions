class Solution:
    def longestConsecutive(self, nums: List[int]) -> int:
        numSet = set(nums)

        longestRun = 0

        for num in nums:
            if num - 1 not in numSet:
                run = 1
                seqNum = num + 1
                while seqNum in numSet:
                    run += 1
                    seqNum += 1
                if run > longestRun:
                    longestRun = run
                
        
        return longestRun
        