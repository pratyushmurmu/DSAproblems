

class Solution {
    public int search(int[] nums, int target) {
        int start=0;
        int end= nums.length-1;

        while(start <= end){
            int mid = (start + end)/2;
            if(nums[mid] == target){
                return mid;
            }else if(target > nums[mid]){
                start= mid+1;
            }else{
                end= mid-1;
            }
        }
        return -1;
    }
}
public class search {
    public static void main(String[] args) {
        Solution sol = new Solution();
        int[] nums = {1, 2, 3, 4, 5};
        int target = 3;
        int result = sol.search(nums, target);
        System.out.println("Index of " + target + ": " + result); // Output: Index of 3: 2
    }
}