package LinkedList;

public class loopdetection {
    public static Node looppresent(Node head){
        Node slow=head;
        Node fast=head;
        boolean flag=false;
        while(fast!=null&& fast.next!=null){
            fast=fast.next.next;
            slow=slow.next;
            if(slow==fast){
                flag=true;
                break;
            };
        }
        if(flag==true){
            System.out.println("true");
            slow=head;
            while(slow.next!=fast.next){
                slow=slow.next;
                fast=fast.next;

            }
            System.out.println(slow.next.val);
            fast.next=null;
        }
        else{
            System.out.println(false);
        }
        return head;


    }

}
