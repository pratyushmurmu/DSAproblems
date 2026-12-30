# 79. Word Search

Given an `m x n` grid of characters `board` and a string `word`, return `true` *if* `word` *exists in the grid*.

The word can be constructed from letters of sequentially adjacent cells, where adjacent cells are horizontally or vertically neighboring. The same letter cell may not be used more than once

**Example 1:**

![](word2.jpg)

**Input:**

board = [ [ "A", "B", "C", "E" ], [ "S", "F", "C", "S" ], [ "A", "D", "E", "E" ] ], word = "ABCCED"

**Output:** true

**Example 2:**

![alt text](word-1.jpg)

**Input:** 
board = [ [ "A", "B", "C", "E" ], [ "S", "F", "C", "S" ], [ "A", "D", "E", "E" ] ], word = "SEE"

**Output:** true


**Example 3:**

![alt text](word3.jpg)

**Input:** 
board = [ [ "A", "B", "C", "E" ], [ "S", "F", "C", "S" ], [ "A", "D", "E", "E" ] ], word = "ABCB"

**Output:** false

**Constraints:**

- `m == board.length`
- `n = board[i].length`
- `1 <= m, n <= 6`
- `1 <= word.length <= 15`
- `board` and `word` consists of only lowercase and uppercase English letters.

### My Approach:
```
class Solution {

    public boolean exist(char[][] board, String word) {

        String s= String.valueOf(board);

        for(int m = 0; m <= board.length; m++){

            for(int n = 0; n <= board[m].length; n++){

                if(board[m][n] == word){

                    return true;

                }

            }

        }

    return false;

    }

}
```
I tried solving it using **Binary Search** but then realized it can't be solved using that but needed traversals in different directions like up, down, right and left.

The key difference is why Binary Search worked there vs. why it won't work here:

In **Search a 2D Matrix**, the entire `grid` is sorted from start to finish, so looking at one number lets you throw away half the matrix.

In **Word Search**, the letters are in a random order, and you have to build a connected path (up, down, left, right) without reusing the same cell twice. Because there's no sorted order to eliminate half the grid, you have to actually explore paths—which is why it uses **DFS (Depth-First Search) + Backtracking**.

- **2. Another Attempted Code:**
```
class Solution {
    public boolean exist(char[][] board, String word) {
        int row = board.length;
        int col = board[0].length;
         for(int r = 0; r < row; r++){
            for(int c = 0; c < col; c++){
                if(board[r][c] == word.charAt(0)){
                    if(dfs(board, word, r, c, 0)){
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private boolean dfs(char[][]board, String word, int r, int c, int index){
        if(board[r][c] == word.length()){
            return true;
        }
        if(r < 0 || r >= board.length || c < 0 || c >= board[0].length || board[r][c] != word.charAt(index)){
            return false;
        }

        char temp = board[r][c];
        board[r][c] = '#';
        boolean res = dfs(board, word, r + 1, c, index + 1) || dfs(board, word, r - 1, c, index + 1) || dfs(board, word, r, c + 1, index + 1) || dfs(board, word, r, c - 1, index + 1);

        board[r][c] = temp;

        return res;
    }
}
```
Here is what went wrong line by line:

- 1. **Lines 4, 7, 8, and 21 — `i` should be `0`**

You never declared a variable `i`. You meant `0` in all four places:

* `board[0].length` (number of columns)

* `word.charAt(0)` (first letter of the word)

* `dfs(board, word, r, c, 0)` (start at index 0)

- 2. **Line 18 — `board[r][c] == word.length()` should be `index == word.length()`**

*(This wouldn't cause a compile error, but it's a logic/crash bug!)*
 Comparing a character to the length of the word won't trigger the base case, and accessing `board[r][c]` before checking bounds will throw an `ArrayIndexOutOfBoundsException`.

- 3. **Line 21 — Remove board[r][c] != word.length**

In Java, Strings use `.length()` (with parentheses), and you don't need that check here anyway since you already check `board[r][c] != word.charAt(index)` right after it.

- 4. **Line 26 — "#" should be '#'**

**Double quotes (`"#"`)** create a ***String***, while **single quotes (`'#'`)** create a ***char***. Since board is a `char[][]`, use `'#'`.

- 5. **Line 27 — Declare `boolean res`**

Java needs the data type the first time you create a variable: `boolean res = dfs(...)`.

### Corrected Code:
```
class Solution {
    public boolean exist(char[][] board, String word) {
        int row = board.length;
        int col = board[0].length;
        for (int r = 0; r < row; r++) {
            for (int c = 0; c < col; c++) {
                if (board[r][c] == word.charAt(0)) {
                    if (dfs(board, word, r, c, 0)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private boolean dfs(char[][] board, String word, int r, int c, int index) {
        if (index == word.length()) {
            return true;
        }
        if (r < 0 || r >= board.length || c < 0 || c >= board[0].length || board[r][c] != word.charAt(index)) {
            return false;
        }

        char temp = board[r][c];
        board[r][c] = '#';
        boolean res = dfs(board, word, r + 1, c, index + 1) || dfs(board, word, r - 1, c, index + 1)
                || dfs(board, word, r, c + 1, index + 1) || dfs(board, word, r, c - 1, index + 1);

        board[r][c] = temp;

        return res;
    }
}
```

 