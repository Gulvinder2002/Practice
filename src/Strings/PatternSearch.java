package Strings;

public class PatternSearch {
    public static void patternSearch(String s,String temp){
        int n=s.length();
        int m=temp.length();
        boolean flag=false;

        for(int i=0;i<=n-m;i++){
            int j;
            for(j=0;j<m;j++){
                if(temp.charAt(j)!=s.charAt(i+j)){
                    break;
                }
            }
            if (j == m) {
                System.out.println("Pattern found at index: " + i);
            }

        }

    }
}
