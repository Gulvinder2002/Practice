package LinkedList;

public class reversell {
    public static Node reversell(Node head){
        if(head==null||head.next==null)return head;
        Node prev=null;
        Node curr=head;
        while(curr!=null){
            Node temp=curr.next;
            curr.next=prev;
            prev=curr;
            curr=temp;
        }
        return prev;


    }
    public static Node recursivereversell(Node head){
        //base case
        if(head==null||head.next==null)return head;

        Node recHead=recursivereversell(head.next);
        Node rectail=head.next;
        rectail.next=head;
        head.next=null;
        return recHead;



    }
}
