package DoublyLinkedList;

public class Insertion {
    public static dnode insertbegin(int val, dnode head){
        dnode temp=new dnode(val);
        temp.next=head;
        if(head==null)head.prev=temp;;

        return temp;
    }
    public static dnode insertend(int val, dnode head){
        dnode curr=head;
        dnode temp=new dnode(val);
        if(curr==null)return temp;
        while(curr.next!=null){

            curr=curr.next;
        }
        curr.next=temp;
        temp.prev=curr;
        return head;
    }
}
