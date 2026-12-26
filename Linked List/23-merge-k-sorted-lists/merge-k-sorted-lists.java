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
    public ListNode mergeKLists(ListNode[] lists) {
        ListNode list = null;
        if(lists.length==0){
            return list;
        }
        if(lists.length==1){
            return lists[0];
        }
        list = lists[0];
        for(int i = 1; i< lists.length; i++){
            list = mergeLists(list, lists[i]);
        }
        return list;
    }

    public ListNode mergeLists(ListNode l1, ListNode l2){
        ListNode head = new ListNode(0);
        ListNode temp = head;
        while(l1!=null && l2!=null){
            if(l1.val<=l2.val){
                temp.next = l1;
                l1 = l1.next;
            }
            else{
                temp.next = l2;
                l2 = l2.next;
            }
            temp = temp.next;
        }
        if(l1!= null){
            temp.next = l1;
        }
        if(l2!=null){
            temp.next = l2;
        }
        // ListNode printi = head;
        // while(printi.next!=null){
        //     System.out.print(printi.val+" ");
        //     printi = printi.next;
        // }
        return head.next;
    }
}