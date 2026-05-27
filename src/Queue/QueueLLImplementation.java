package Queue;


class Node{
    int data;
    Node next;

    Node(int x){
        data=x;
        next=null;
    }
}

class QueueLLImplementation {
    Node front;
    Node rear;

    public QueueLLImplementation(){
        front=null;
        rear=null;
    }
    public void enque(int x){
        Node nx=new Node(x);
        if(front==null){
            rear=front=nx;
            return;

        }
    }
    public void deque(){
        if(front==null)return;
        front=front.next;
        if(front==null)rear=null;
    }
}