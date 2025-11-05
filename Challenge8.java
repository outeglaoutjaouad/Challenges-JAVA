import java.util.*;
public class Challenge8 {
    public static void main(String[] args) {
        int[] t = {2, 6, 1, 4, 5};
        int cible = 6;

        System.out.println("Sous-tableaux dont la somme est égale à " + cible + " :");

        for (int i = 0; i < t.length; i++) {
            int somme = 0;

            for (int j = i; j < t.length; j++) {
                somme += t[j];

                if (somme == cible) {
                    System.out.print("[ ");
                    for (int k = i; k <= j; k++) {
                        System.out.print(t[k] + " ");
                    }
                    System.out.println("]");
                }

                if (somme > cible) {
                    break;
                }
            }
        }

    }
}
