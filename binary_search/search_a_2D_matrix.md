# Search a 2D Matrix

You are given an `m x n` integer matrix `matrix` with the following two properties:

- Each row is sorted in non-decreasing order.
- The first integer of each row is greater than the last integer of the previous row.
Given an integer `target`, return `true` if `target` *is in* `matrix` or `false` otherwise.

You must write a solution in `O(log(m * n))` time complexity.

**Example 1:**

![](matrix-1.jpg)

**Input:** matrix = [ [ 1, 3, 5, 7 ], [ 10, 11, 16, 20 ], [ 23, 30, 34, 60] ],  target = 3

**Output:** true

**Example 2:**

![](matrix-2.jpg)

**Input:** matrix = [ [ 1, 3, 5,7 ], [ 10, 11, 16, 20 ], [ 23, 30, 34, 60 ] ],  target = 13

**Output:** false

**Constraints:**

- `m == matrix.length`
- `n == matrix[i].length`
- `1 <= m, n <= 100`
- `10^4 <= matrix[i][j], target <= 10^4`

### My Approaches:
- **First Attempt:**
```
class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        for(int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix[i].length; j++){
                if(matrix[i][j] == target){
                    return true;
                }
            }
        }
        return false;
    }
}
```
A **Brute Force Approach** which passed all the test cases but couldn't pass the Time Complexity threshold.

![Restriction Failed](<Screenshot 2026-12-29 190531-1.png>)

- **Second Attempt**
```
class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m=matrix.length;
        int n=matrix[m].length;

        int low=0;
        int high= (m*n)-1;
        int mid= low+(high-low)/2;
        int row= mid/n;
        int col= mid%n;
        int midVal= matrix[m][n];
        if(midVal==target){
            return true;
        }else if(midVal<target){
            low=mid+1;
        }else{
            high=mid-1;
        }
        return false;
    }
}
```
There are **three small bugs** in your code that cause the `ArrayIndexOutOfBoundsException` and keep the binary search from running:

- **Line 4:** `matrix[m].length` should be `matrix[0].length`

* Since `m = matrix.length` (e.g., `3`), the valid row indices are `0`, `1`, and `2`. Accessing `matrix[3]` goes out of bounds. Use `matrix[0].length` to get the number of columns.

- **Line 11:** `matrix[m][n]` should be `matrix[row][col]`

* `m` and `n` are the *dimensions* of the matrix (also out of bounds). You calculated `row` and `col` specifically to index into the matrix with `matrix[row][col]`.

- **Missing the `while (low <= high)` loop**

* Right now, your code only calculates `mid` and checks it once before returning `false`. Wrapping the `mid` calculation and `if/else` block inside `while (low <= high)` keeps narrowing the search space until it finds `target` or runs out of elements.

**Third Attempt:**
```

class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;
        int n = matrix[0].length;

        int low = 0;
        int high = (m * n) - 1;

        if (low <= high) {
            int mid = low + (high - low) / 2;
            int row = mid / n;
            int col = mid % n;
            int midVal = matrix[row][col];
            if (midVal == target) {
                return true;
            } else if (midVal < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return false;
    }
}

```
I have `if (low <= high)` instead of `while (low <= high)` on **line 9**.

Because you used `if`, the code only checks the middle element once:

- 1. For Case 1 (`matrix = [[1,3,5,7],[10,11,16,20],[23,30,34,60]], target = 3`):

- `low = 0`, `high = 11` **→** `mid = 5`

- `matrix[1][1] = 11`

- Since `11 > 3`, it updates `high = 4`.

- 2. Because it's an `if` statement instead of a loop, it **never goes back to check again**. It immediately drops down to `return false;`.

(And Case 2 only passed by coincidence because its target isn't in the matrix, so returning `false` happened to match.)

### Correct Code:
```
class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;
        int n = matrix[0].length;

        int low = 0;
        int high = (m * n) - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int row = mid / n;
            int col = mid % n;
            int midVal = matrix[row][col];
            if (midVal == target) {
                return true;
            } else if (midVal < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return false;
    }
}
```


