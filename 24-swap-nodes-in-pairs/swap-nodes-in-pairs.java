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
    public ListNode swapPairs(ListNode head) {
        if(head == null || head.next == null) return head;
        ListNode num1 = head;
        ListNode num2 = head.next;
        ListNode temp = new ListNode(0);
         ListNode list = temp;
        while(num1!=null && num2!=null){
            if(num2.next == null){
                num1.next = null;
            }
            else{
                num1.next = num2.next;
            }
            num2.next = num1;
            temp.next = num2;
            temp = num1;
            num1 = num1.next != null ? num1.next : null;
            num2 = num1 != null ? num1.next : null;
        }

        return list.next;
    }
}