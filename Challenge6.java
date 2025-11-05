import java.util.*;
public class Challenge6 {
    public static void main(String[] args) {
        //6. Rotation d’un Tableau

        int[] t = {1, 2, 3, 4, 5};
        int n = t.length;
        int last = t[n - 1];
        for (int i = n - 1; i > 0; i--) {
            t[i] = t[i - 1];
        }
        t[0] = last;
        System.out.println(Arrays.toString(t));
    }
}
