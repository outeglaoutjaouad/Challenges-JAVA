import java.util.*;
public class Challenge5 {
    public static void main(String[] args) {

        //5. le plus grand élément d’un tableau:
        Scanner scanner = new Scanner(System.in);
        int[] tab = {4, 9, 1, 7, 3};
        int max = tab[0];
        int DeuxiemeMax = tab[0];
        for (int i = 0; i < tab.length; i++) {
            if (tab[i] > max) {
                max = tab[i];
            }
        }
        for (int i = 0; i < tab.length; i++) {
            if (tab[i] == max) {
                max = tab[i];
                continue;
            }
            if (tab[i] > DeuxiemeMax) {
                DeuxiemeMax = tab[i];
            }
        }
        System.out.println(" Deuxième plus grand : " + DeuxiemeMax);
    }
}
