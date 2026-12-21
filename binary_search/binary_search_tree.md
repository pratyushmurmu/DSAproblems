# 96. Binary Search Tree
Given an integer `n`, return *the number of structurally unique ***BST***'s (binary search trees) which has exactly `n` nodes of unique values from `1` to `n`.*

**Example 1:**
![BST image](uniquebstn3-leetcode.jpg)

**Input:** n = 3

**Output:** 5

**Example 2:**

**Input:** n = 1

**Output:** 1


**Constraints:**

* `1 <= n <= 19`
### My code:

````
class Solution {
    public int numTrees(int n) {
        if(n<=1){
            return 1;
        }

        int ans = 0;
        for(int i =1; i <n; i++){
            ans= numTrees(i-1) * numTrees(n-i);
        }
        return ans; 
    }
}
````
**Passed all test cases but `Time Limit Exceeded`**
````
class Solution {
    public int numTrees(int n) {
        if(n<1){
            return 1;
        }

        int ans = 0;
        for(int i =1; i <=n; i++){
            ans+= numTrees(i-1) * numTrees(n-i);
        }
        return ans; 
    }
}
````
### Corrected Code:
````
class Solution {
    public int numTrees(int n) {
        if(n<=1){
            return 1;
        }

        int ans = 0;
        for(int i =1; i <=n; i++){
            ans+= numTrees(i-1) * numTrees(n-i);
        }
        return ans; 
    }
}
````

