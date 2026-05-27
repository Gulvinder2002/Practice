package LinkedList.Circular;

import LinkedList.Node;

public class CircularLL {
    public static void traversalCll(Node head) {
        if (head == null) return;

        Node curr = head;
        Node tail = head;

        while (curr.next != tail) {
            System.out.print(curr.val + " -> ");
            curr = curr.next;
        }

        System.out.print(curr.val);
    }

    public static Node insertatstart(Node head, int val){
        Node temp=new Node(val);
        if(head==null){
            temp.next=temp;
            return temp;
        }
        Node curr=head;
        while(curr.next!=head){
            curr=curr.next;
        }
        temp.next=curr.next;
        curr.next=temp;
        return temp;
    }
}
