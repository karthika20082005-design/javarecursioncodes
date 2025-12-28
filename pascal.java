import java.util.*;

public class pascal {

    public static List<Integer> getRow(int n) {
        if (n == 1) {
            List<Integer> first = new ArrayList<>();
            first.add(1);
            return first;
        }

        List<Integer> prev = getRow(n - 1);
        List<Integer> curr = new ArrayList<>();
        curr.add(1);

        for (int i = 1; i < prev.size(); i++) {
            curr.add(prev.get(i - 1) + prev.get(i));
        }

        curr.add(1);
        return curr;
    }

    public static void main(String[] args) {
        int n = 5;
        System.out.println(getRow(n));
    }
}

