package Stack;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class StockSpan {

    public static ArrayList<Integer> StockSpan(ArrayList<Integer> st) {
        ArrayList<Integer> res = new ArrayList<>();

        // First day's span is always 1
        res.add(1);

        for (int i = 1; i < st.size(); i++) {
            int cnt = 1;

            // Check previous days
            for (int j = i - 1; j >= 0 && st.get(j) <= st.get(i); j--) {
                cnt++;
            }

            res.add(cnt);
        }

        return res;
    }
    public static ArrayList<Integer> StockSpanEff(ArrayList<Integer> st) {
        ArrayList<Integer> res = new ArrayList<>();
        Deque<Integer> stt=new ArrayDeque<>();
        // First day's span is always 1
        res.add(1);
        stt.push(0);


        for(int i=1;i<st.size();i++){

            while(!stt.isEmpty() && st.get(stt.peek())<=st.get(i)){
                stt.pop();
            }

            res.add(stt.isEmpty()?i+1:i-stt.peek());
            stt.push(i);
        }

        return res;
    }
}
