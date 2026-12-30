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
    public int[] nodesBetweenCriticalPoints(ListNode head) {
        int ans[] = {-1,-1};
        int index = 1 , firstIndex = -1 , lastIndex = -1 , midDistance = Integer.MAX_VALUE;
        ListNode a = head;
        ListNode b = a.next;
        ListNode c = b.next;
        if(c == null) return ans;
        while(c != null){
            if((a.val > b.val && b.val < c.val) || (a.val < b.val && b.val > c.val)){
                if(firstIndex == -1) firstIndex = index;
                if(lastIndex != -1){
                    int distance = index - lastIndex;
                    midDistance = Math.min(midDistance , distance);
                }
                lastIndex = index;
            }
            index++;
            a = a.next;
            b = b.next;
            c = c.next;
        }
        int maxDistance = lastIndex - firstIndex;
        if(maxDistance == 0) maxDistance = -1;
        if(midDistance == Integer.MAX_VALUE) midDistance = -1;
        ans[0] = midDistance;
        ans[1] = maxDistance;
        return ans;
    }
}