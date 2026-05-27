package Stack;

import java.util.ArrayList;

public class Stack {
//    int cap;
//    int arr[];
//    int top;
//    public
//    Stack(int c){
//        top=-1;
//        cap=c;
//        arr=new int[cap];
//    }
//    public
//    void push(int x){
//        top++;
//        arr[top]=x;
//    }
//    public
//    int pop(){
//        int res=arr[top];
//        top--;
//        return res;
//    }
//    public
//    int size(){
//        return top+1;
//    }
//    public
//    boolean isEmpty(){
//        return(top==-1);
//    }
    ArrayList<Integer> al =new ArrayList<>();
    public
    void push(int x){
        al.add(x);
    }
    public
    int pop(){
        int res=al.get(al.size()-1);
        al.remove(al.size()-1);
        return res;

    }
    public
    int size(){
        return al.size();
    }
    public
    boolean isEmpty(){
        return(al.size()==0);
    }


}
