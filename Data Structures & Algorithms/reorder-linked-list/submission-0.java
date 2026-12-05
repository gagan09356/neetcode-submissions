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
    public void reorderList(ListNode head) {
       ListNode mid =  findMid(head);
       ListNode otherHalf = mid.next;
       mid.next = null;
        otherHalf = reverse(otherHalf);
       ListNode temp = head;
       while(temp != null && otherHalf != null){
        ListNode forw = temp.next;
        ListNode last = otherHalf.next;
        temp.next = otherHalf;
        otherHalf.next = forw;
        temp = forw;
        otherHalf = last;
       }
      // if(otherHalf != null) temp.next = otherHalf;
    }
    ListNode findMid(ListNode head){
        ListNode slow = head;
        ListNode fast = head;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    ListNode reverse(ListNode head){
        ListNode temp = head;
        ListNode prev = null;
        while(temp != null){
            ListNode forw = temp.next;
            temp.next = prev;
            prev = temp;
            temp = forw;
        }
        return prev;
    }
}
