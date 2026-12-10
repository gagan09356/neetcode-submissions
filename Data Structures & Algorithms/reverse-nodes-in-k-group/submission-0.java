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
        ListNode temp = head;
        ListNode prev = null;
        while(temp != null){
            ListNode kthNode = findKthNode(temp, k);
            if(kthNode == null){
                if(prev != null) prev.next = temp;
                break;
            }
            ListNode nextNode = kthNode.next;
            kthNode.next = null;
            reverse(temp);
            if(temp == head){
                head = kthNode;
            }else{
                prev.next = kthNode;
            }
            prev = temp;
            temp = nextNode;
        }
        return head;
    }

    public ListNode findKthNode(ListNode head, int k){
        while(head != null && k > 1){
            head = head.next;
            k--;
        }
        if(k > 1) return null;
        return head;
    }

    public void reverse(ListNode head){
        ListNode prev = null;
        while(head != null){
            ListNode forw = head.next;
            head.next = prev;
            prev = head;
            head = forw;
        }
    }

}
