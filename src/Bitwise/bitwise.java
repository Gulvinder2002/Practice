package Bitwise;

import java.util.ArrayList;
import java.util.Scanner;

public class bitwise {

    public int leftbyone(int sc) {
        return sc>>1;
    }
    public void kthsetbit(int a, int b) {
        int x=1<<(b-1);
        if((a&x)!=0) System.out.println("Yes");
        else System.out.println("No");
    }
    public int countsetbit(int n) {
        int count=0;
        while(n!=0) {
            if((n&1)!=0){
                count++;

            }
            n=n>>1;

        }
        return count;
    }
    public void twooddappearing(ArrayList<Integer> al){
        int x=0;
        for(int i=0;i<al.size();i++){
            x=x^al.get(i);
        }
        int k=x&(~(x-1));
        int a1=0,a2=0;
        for(int i=0;i<al.size();i++){

            if((al.get(i)&k)!=0){
                a1=a1^al.get(i);
            }
            else{
                a2=a2^al.get(i);
            }
        }
        System.out.println(a1+" "+a2);
    }
}
