class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}

class Solution{
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        int carry=0;

        while(l1!= null || l2 != null || carry!= 0){
            int sum = carry;

            if(l1!= null){
            sum += l1.val;
            l1= l1.next;
        }
        if(l2!= null){
            sum += l2.val;
            l2= l2.next;
        }
        carry = sum / 10;
        current.next= new ListNode(sum % 10);
        current=current.next;
    }
    return dummy.next;
    }
}

public class addTwoNumbers {
    public static void main(String[] args) {
        // l1 = 2 -> 4 -> 3 (represents 342)
        ListNode l1 = new ListNode(2, new ListNode(4, new ListNode(3)));
        // l2 = 5 -> 6 -> 4 (represents 465)
        ListNode l2 = new ListNode(5, new ListNode(6, new ListNode(4)));

        Solution sol = new Solution();
        ListNode result = sol.addTwoNumbers(l1, l2);

        // Print the result: 7 -> 0 -> 8
        while (result != null) {
            System.out.print(result.val);
            if (result.next != null) System.out.print(" -> ");
            result = result.next;
        }
    }
}
