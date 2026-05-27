package DoublyLinkedList;

public class reversedll {
    public static dnode reversedll(dnode head){

        if(head==null|| head.next==null)return head;
        dnode curr=head;
        dnode prev=null;
        while(curr!=null){
            prev=curr.prev;
            curr.prev=curr.next;
            curr.next=prev;
            curr=curr.prev;
        }
        return prev.prev;
    }
}
