package LinkedList;

public class SeggregateEvenOdd {
    public static Node seggregatge(Node head){
        if(head == null) return null;

        Node curr = head;
        Node odd = null;
        Node even = null;
        Node temp1, temp2;

        while(curr != null){
            temp2 = curr.next; // always save next first

            if(curr.val % 2 == 0){ // even
                if(even == null){
                    even = curr;
                } else {
                    temp1 = even.next;
                    even.next = curr;
                    curr.next = temp1;
                    even = curr;
                }
            } else { // odd
                if(odd == null){
                    odd = curr;
                } else {
                    temp1 = odd.next;
                    odd.next = curr;
                    curr.next = temp1;
                    odd = curr;
                }
            }

            curr = temp2; // ALWAYS move forward
        }

        return head;
    }
}