package Strings;

import java.util.ArrayDeque;
import java.util.Deque;

public class WordReverseInString {

    public static String reverseWordInString(String s) {

        int n = s.length();

        Deque<String> st = new ArrayDeque<>();

        int start = 0;

        while (start < n) {

            // Skip spaces
            while (start < n && s.charAt(start) == ' ') {
                start++;
            }

            StringBuilder temp = new StringBuilder();

            // Build word
            while (start < n && s.charAt(start) != ' ') {
                temp.append(s.charAt(start));
                start++;
            }

            // Push word
            if (temp.length() > 0) {
                st.push(temp.toString());
            }
        }

        // Build result
        StringBuilder res = new StringBuilder();

        while (!st.isEmpty()) {
            res.append(st.pop());

            if (!st.isEmpty()) {
                res.append(" ");
            }
        }

        return res.toString();
    }
    public static void reverse(char []temp,int start,int end){
        int n=temp.length;
        while(start<end){
            char a=temp[start];
            char b=temp[end];
            temp[start]=b;
            temp[end]=a;
            start++;
            end--;

        }

    }
    public static String reverseWordInStringSecond(String s) {
        char []temp=s.toCharArray();
        int start=0;
        int n=s.length();
        for(int end=0;end<n;end++){
            if(temp[end]==' '){
                reverse(temp,start,end-1);
                start=end+1;
            }
        }
        reverse(temp,start,n-1);//It will not reverse last word so explicitely reversing last word
        reverse(temp,0,n-1);
        return new String(temp);
    }
    public static String reverseWordInStringThird(String s) {
        int n=s.length();
        String temp="";
        String res="";
        int start=0;
        while(start<n){
            if(s.charAt(start)==' '){
                res=temp+ " "+ res;
                temp="";
            }
            else{
                temp+=s.charAt(start);
            }
            start++;
        }
        res=temp+" " +res;
        return res;
    }



}