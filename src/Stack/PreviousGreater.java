package Stack;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;

public class PreviousGreater {

    public static ArrayList<Integer> PreviousGreater(ArrayList<Integer> st) {
        ArrayList<Integer> res = new ArrayList<>();
        res.add(-1);

        for (int i = 1; i < st.size(); i++) {
            int j;
            for (j = i - 1; j >= 0 && st.get(j) <= st.get(i); j--) {

            }
            if (j < 0) res.add(-1);
            else {
                res.add(st.get(j));
            }


        }
        return res;
    }

    public static ArrayList<Integer> PreviousGreatereff(ArrayList<Integer> st) {

        ArrayList<Integer> res = new ArrayList<>();
        Deque<Integer> dq = new ArrayDeque<>();

        for (int i = 0; i < st.size(); i++) {

            // Remove smaller or equal elements
            while (!dq.isEmpty() && dq.peek() <= st.get(i)) {
                dq.pop();
            }

            // Previous greater element
            if (dq.isEmpty()) {
                res.add(-1);
            } else {
                res.add(dq.peek());
            }

            // Push current element
            dq.push(st.get(i));
        }

        return res;
    }
}