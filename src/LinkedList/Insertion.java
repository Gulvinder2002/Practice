package LinkedList;

public class Insertion {
    public static Node insertatbegin(int val,Node head){
        Node n=new Node(val);
//        if(head==null)return n;
        n.next=head;
        return n;

    }
    public static Node insertatend(int val,Node head){
        Node n=new Node(val);
        Node curr=head;
        if(head==null)return n;
        while(curr.next!=null){
            curr=curr.next;
        }
        curr.next=n;
        return head;

    }
    public static Node insertatpos(int val, Node head, int pos) {
        if (pos <= 0) {
            System.out.println("Invalid position");
            return head;
        }

        // Insert at beginning
        if (pos == 1 || head == null) {
            return insertatbegin(val, head);
        }

        Node cur = head;

        // Move to (pos-1)th node OR last node
        for (int i = 1; i < pos - 1 && cur.next != null; i++) {
            cur = cur.next;
        }

        // Insert node
        Node temp = new Node(val);
        temp.next = cur.next;
        cur.next = temp;

        return head;
    }

}
