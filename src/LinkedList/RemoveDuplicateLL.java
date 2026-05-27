package LinkedList;

public class RemoveDuplicateLL {

    public static Node removeduplicate(Node head){
        if(head==null|| head.next==null)return head;
        Node curr=head;
        while(curr!=null&& curr.next!=null){
            if(curr.next.val==curr.val){
                curr.next=curr.next.next;
            }
            else{
                curr=curr.next;
            }
        }
        return head;

    }

}
