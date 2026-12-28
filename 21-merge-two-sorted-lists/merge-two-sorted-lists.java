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
    public ListNode mergeTwoLists(ListNode a, ListNode b) {
        ListNode temp = new ListNode(-1);
        ListNode ans = temp; 
        while(a != null && b != null){
            if(a.val >= b.val){
                temp.next = b;
                b = b.next;
            }
            else{
                temp.next = a;
                a = a.next;
            }
            temp = temp.next;
        }
        temp.next = (a != null) ? a : b;
        return ans.next;

    }
}