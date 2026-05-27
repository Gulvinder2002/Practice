package DoublyLinkedList;

public class dllTraveersal {
    public static void traversal(dnode head){
        while(head!=null){
            System.out.print(head.val);
            System.out.print("->");
            head=head.next;

        }
    }

}
