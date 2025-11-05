import java.util.*;
public class Challenge7 {
    public static void main(String[] args) {
//7. Compter les Occurrences
        int[] t = {2, 3, 2, 5, 3};
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < t.length; i++) {
            int value = t[i];
            Integer count = map.get(value);
            if (count == null) {
                map.put(value, 1);
            } else {
                map.put(value, count + 1);
            }
        }

        System.out.println(map);
    }
}
