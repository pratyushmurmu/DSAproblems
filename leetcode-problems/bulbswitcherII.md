# Bulb Switcher II
There is a room with n bulbs labeled from 1 to n that all are turned on initially, and four buttons on the wall. Each of the four buttons has a different functionality where:

- **Button 1**: Flips the status of all the bulbs.
- **Button 2**: Flips the status of all the bulbs with even labels (i.e., `2, 4, ...`).
- **Button 3:** Flips the status of all the bulbs with odd labels (i.e., `1, 3, ...`).
- **Button 4:** Flips the status of all the bulbs with a label `j = 3k + 1` where `k = 0, 1, 2, ...` (i.e., `1, 4, 7, 10, ...`).

You must make **exactly** `presses` button presses in total. For each press, you may pick **any** of the four buttons to press.

Given the two integers `n` and `presses`, return *the number of **different possible statuses** after performing all `presses` button presses*.

**Example 1:**

**Input:** n = 1, presses = 1

**Output:** 2

**Explanation:** Status can be:
- [off] by pressing button 1
- [on] by pressing button 2

**Example 2:**

**Input:** n = 2, presses = 1

**Output:** 3

**Explanation:** Status can be:
- [off, off] by pressing button 1
- [on, off] by pressing button 2
- [off, on] by pressing button 3

**Example 3:**

**Input:** n = 3, presses = 1

**Output:** 4

**Explanation:** Status can be:
- [off, off, off] by pressing button 1
- [on, off, on] by pressing button 2
- [off, on, off] by pressing button 3
- [off, on, on] by pressing button 4

**Constraints:**

- `1 <= n <= 1000`
- `0 <= presses <= 1000`

### My Attempted Pseudocode:
```
class Solution {
    public int flipLights(int n, int presses) {
        int count =0;
        int off = 0;
        int on = 1;
        for(int i=0; i<n; i++){
            if(n==0 || n==1){
                button1;
            }
            if(2n==0){
                button2;
            }
            if(2n+1 == 0){
                button3;
            }
            for(int j=1; j<=n; j++){
                for(int k =0;k<n; k++){
                    j = 3k+1;
                    if(j==0 || j==1){
                        button4;
                    }
                }
            }
        }
        return count;
    }
}

```
#### AND
```

class Solution {
    public int flipLights(int n, int presses) {
        int off=0;
        int on=1;
        Set<Integer>Set= new HashSet<>();
        int b1, b2, b3, b4;
        int countUsed = b1 +b2+b3+b4;
        if(b1 ==1){

        }
        if(b2 ==1){

        }if(b3==1){

        }
        if(b4==1){

        }
    return Set.size();
    }
}

```

### Correct Code:

```
class Solution {
    public int flipLights(int n, int presses) {
        n= Math.min(n,3);
        Set<Integer>Set= new HashSet<>();
        for(int b1=0; b1 <=1; b1++){
            for(int b2=0; b2<=1; b2++){
                for(int b3=0; b3<=1; b3++){
                    for(int b4=0; b4<=1; b4++){
                        int countUsed = b1+b2 +b3+b4;

                        if( countUsed <= presses && (presses - countUsed)%2 ==0){
                            int bulbs = (1 << n)-1;

                            if(b1==1){
                                bulbs ^=(1 << n) -1;
                            }
                            if(b2==1){
                                if( n >=2) bulbs ^=(1 << 1);
                            }
                            if(b3 ==1){
                                if(n >=1) bulbs^=(1 << 0);
                                if(n >=3) bulbs^=(1 << 2);
                            }
                            if(b4 ==1){
                                if(n >=1) bulbs^=(1 << 0);
                            }
                            Set.add(bulbs);
                        }
                    }
                }
            }
        }
        return Set.size();
    }
}
```

