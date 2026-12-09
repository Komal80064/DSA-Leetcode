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
       PriorityQueue<ListNode> pq = new PriorityQueue<>((a,b) -> a.val - b.val);

        for(ListNode listNode : lists){
            if(listNode != null) pq.add(listNode);
        }

        ListNode dummy = new ListNode();
        ListNode ans = dummy;

        while(!pq.isEmpty()){
            ListNode smallest = pq.poll();
            ans.next = smallest;
            ans = ans.next;

            if(smallest.next != null) pq.add(smallest.next);
        }
        return dummy.next;
    }
}