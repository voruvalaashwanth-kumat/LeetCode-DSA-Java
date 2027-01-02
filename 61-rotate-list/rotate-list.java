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
    public ListNode rotateRight(ListNode head, int k) {

        // Step 1: Check empty list or single node
        if (head == null || head.next == null || k == 0) {
            return head;
        }

        // Step 2: Find length and last node
        int length = 1;
        ListNode tail = head;

        while (tail.next != null) {
            tail = tail.next;
            length++;
        }

        // Step 3: Reduce unnecessary rotations
        k = k % length;

        if (k == 0) {
            return head;
        }

        // Step 4: Find the new tail
        int steps = length - k;

        ListNode newTail = head;

        for (int i = 1; i < steps; i++) {
            newTail = newTail.next;
        }

        // Step 5: Find the new head
        ListNode newHead = newTail.next;

        // Step 6: Connect old tail to old head
        tail.next = head;

        // Step 7: Break the circular connection
        newTail.next = null;

        return newHead;
    }
}