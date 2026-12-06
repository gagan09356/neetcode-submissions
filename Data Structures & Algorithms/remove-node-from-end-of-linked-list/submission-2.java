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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if(n == 0) return head;
        //if(n == 1) return head.next;
        ListNode temp = head;
        int counter = 0;
        while(temp != null){
            temp = temp.next;
            counter++;
        }
        if (n <= 0 || n > counter) return head;

        int removal = counter - n;
        if (removal == 0) {
            return head.next;
        }
        counter = 0;
        temp = head;
        ListNode prev = null;
        //System.out.print("re" + removal);
        while(counter != removal){
            prev = temp;
            temp = temp.next;
            counter++;
        }
        prev.next = temp.next;
        temp.next = null;
        return head;
    }
}
