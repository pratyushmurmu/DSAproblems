
from typing import List
class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        for i in range(len(nums)):
            for j in range(i+1,len(nums)):
                if(nums[i]+nums[j]==target):
                    return [i,j]

        return []

if __name__ == "__main__":
    # Input
    nums = list(map(int, input("Enter numbers separated by spaces: ").split()))
    target = int(input("Enter target: "))

    # Output
    sol = Solution()
    result = sol.twoSum(nums, target)
    print("Output:", result)