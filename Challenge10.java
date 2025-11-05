import java.lang.reflect.Array;
import java.util.*;

public class Challenge10 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Entrez la première chaîne : ");
        String chaine1 = s.nextLine();
        System.out.println("Entrez la deuxième chaîne : ");
        String chaine2 = s.nextLine();

        char[] tab1 = chaine1.toCharArray();
        char[] tab2 = chaine2.toCharArray();

        boolean isAnagram = false;

        if (tab1.length == tab2.length) {
            Arrays.sort(tab1);
            Arrays.sort(tab2);
            isAnagram = true;
            for (int i = 0; i < tab1.length; i++) {
                if (tab1[i] != tab2[i]) {
                    isAnagram = false;
                    break;
                }
            }
        }

        if (isAnagram) {
            System.out.println("Les deux mots sont des anagrammes.");
        } else {
            System.out.println("Les deux mots ne sont pas des anagrammes.");
        }

        s.close();
    }
}
