package Strings;

public class StringTopic {


    public void frequency(String s){
        int []count=new int [26];
        for(int i=0;i<s.length();i++){
            count[s.charAt(i)-'a']++;
        }
        for(int i=0;i<26;i++){
            if(count[i]>0){
                System.out.print((char)(i+'a')+" : "+count[i]);
            }
        }
    }
}
