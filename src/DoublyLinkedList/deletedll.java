package DoublyLinkedList;

public class deletedll {
    public static dnode deletedll(dnode head){
        if(head==null||head.next==null){
            System.out.println("Empty");
            return null;
        }
        dnode temp=head.next;
        head.next=null;
        temp.prev=null;
        return temp;


    }
    public static dnode deletedlastll(dnode head){

        if(head==null||head.next==null){
            System.out.println("Empty");
            return null;
        }
        dnode curr=head;
        while(curr.next!=null){
            curr=curr.next;
        }
        curr.prev.next=null;
//        curr.prev=null;
        return head;


    }
}
