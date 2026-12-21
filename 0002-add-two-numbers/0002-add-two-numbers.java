/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode prev = new ListNode();
        ListNode curr = new ListNode();
        ListNode head = curr;
        int temp = 0;
        int carry = 0;
        int a = l1.val,b = l2.val;
        while(l1!=null || l2!=null){
            temp = (a + b + carry)%10;
            carry = (a + b+ carry)/10;
            curr.val = temp;
            prev.next = curr;
            prev = curr;
            // System.out.println(curr.val);
            curr = new ListNode();
            if(l1 != null && l1.next != null){
                l1 = l1.next;
                a = l1.val;
                // System.out.println(l1.val);
            }
            else{
                l1 = null;
                a = 0;
            }
            if(l2 != null && l2.next != null){
                l2 = l2.next;
                b = l2.val;
                // System.out.println(l2.val);
            }
            else{
                l2 = null;
                b = 0;
            }
            
        }
        if(carry!=0){
            curr.val = carry;
            prev.next = curr;
        }
        return head;
    }
}