package Deque;

public class Implementation {
    class Deque{
        int a[];
        int front;
        int size;
        int cap;

        public Deque(int c){
            a=new int [c];
            front=0;
            size=0;
            cap=c;
        }
        int rear=(front+size-1)%cap;

        public void insertatRear(int x){

            rear=(rear+1)%cap;
            a[rear]=x;

        }
        public void deleteatRear(){
            size--;

        }
        public void insertatFront(){
            front=front+cap-1;
        }
        public void deleteFront(){}
    }
}
