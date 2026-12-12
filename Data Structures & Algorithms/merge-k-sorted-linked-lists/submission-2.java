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
        PriorityQueue<ListNode> pq = new PriorityQueue<>((a, b) -> a.val - b.val);
        for (ListNode list : lists) {
            if (list != null) {
                pq.offer(list);
            }
        }
        ListNode res = new ListNode(0);
        ListNode curr = res;
        while (!pq.isEmpty()) {
            ListNode list = pq.poll();
            curr.next = list;
            if (list.next != null) {
                pq.offer(list.next);
            }
            curr = curr.next;
        }

        return res.next;
    }
}
