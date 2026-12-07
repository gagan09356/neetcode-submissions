/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        Node temp = head;
        while(temp != null){
            Node nextNode = temp.next;
            Node nn = new Node(temp.val);
            nn.next = nextNode;
            temp.next = nn;
            temp = nextNode;
        }
        temp = head;
        while(temp != null){
            Node newNode = temp.next;
            newNode.random =(temp.random != null) ? temp.random.next : null;
            temp = newNode.next;
        }
        temp = head;
        Node newHead = new Node(-1);
        Node newTemp = newHead;
        while(temp != null){
            newTemp.next = temp.next;
            temp.next = temp.next.next;
            temp = temp.next;
            newTemp = newTemp.next;
        }
        return newHead.next;
    }
}
