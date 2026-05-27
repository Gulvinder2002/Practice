package LinkedList;

public class NthfromEnd {
    public static Node NthfromEnd(Node head, int n){
        if(head==null)return null;
        Node curr=head;
        while(n!=1  && curr.next!=null){
            n--;
            curr=curr.next;
        }
        if(n>1){
            System.out.println("greate langth");
            return null;
        }
        Node start=head;
        while(curr.next!=null){
            curr=curr.next;
            start=start.next;
        }
        return start;

    }
}
