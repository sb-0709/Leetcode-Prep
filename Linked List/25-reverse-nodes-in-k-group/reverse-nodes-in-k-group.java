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
    public ListNode reverseKGroup(ListNode head, int k) {
        // if(k==1){
        //     return head;
        // }
        ArrayList<Integer> arr = new ArrayList<>();
        while(head!=null){
            arr.add(head.val);
            head = head.next;
        }
        int i=0, j=k;
        while(j<=arr.size()){
            Collections.reverse(arr.subList(i,j));
            i=j; j+=k;
        }
        ListNode list = new ListNode();
        ListNode answer = list;
        for(int x=0;x<arr.size();x++){
            ListNode node = new ListNode(arr.get(x));
            list.next = node;
            list = list.next;
        }
        return answer.next;
    }
}