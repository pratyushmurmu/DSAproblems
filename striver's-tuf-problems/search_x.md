# 2. Search X in sorted array

Given a sorted array of integers nums with 0-based indexing, find the index of a specified target integer. If the target is found in the array, return its index. If the target is not found, return -1.

**Example 1:**

**Input:** nums = [-1,0,3,5,9,12], target = 9

**Output:** 4

**Explanation:** The target integer 9 exists in nums and its index is 4

**Example 2:**

**Input:** nums = [-1,0,3,5,9,12], target = 2

**Output:** -1

**Explanation:** The target integer 2 does not exist in nums so return -1

### My Code:
```
class Solution {

    public int search(int[] nums, int target) {

        for(int i = 0; i < nums.length; i++){

            if(nums[i] == target){

                return nums[i];

            }else{

            return -1;

            }

        }

    }

}
```

There are ***three bugs*** in your **brute force loop—one** causing the **compilation error**, and **two logic bugs** that would make it fail the test cases even after it compiles:

- 1. **Missing `return` statement (Compilation Error)**

Java's compiler checks if there's a guaranteed `return` value in case the `for` loop never runs (for example, if `nums` is empty). You need `return -1`; after the loop ends.

- 2. **`else { return -1; }` is inside the loop**

Putting `return -1`; inside the `for` loop means you only check `nums[0]`. If the very first element isn't `target`, it immediately gives up and returns `-1` without checking the rest of the array.

- 3. **`return nums[i];` should be `return i`;**

The problem asks for the **index** of `target`, not the value itself.


### Corrected Code:
```
class Solution {
    public int search(int[] nums, int target) {
       for(int i = 0; i < nums.length; i++){
            if(nums[i] == target){
                return i;
            }
        }
        return -1;
    }
}

```