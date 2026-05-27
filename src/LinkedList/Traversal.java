package LinkedList;

public class Traversal {
    public static void traversal(Node head){
        Node curr=head;
        while(curr!=null){
            System.out.print(curr.val+"->");
            curr=curr.next;
        }
    }
    public static void recursivetraversal(Node head){
        if(head==null){
            return;
        }
        System.out.print(head.val+"->");
        recursivetraversal(head.next);

    }
}
