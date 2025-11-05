import java.util.*;

public class Challenge2 {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
//2. Compte à Rebours
            System.out.println("Entrez un nombre :");
            int nombre = scanner.nextInt() ;
            for (int i = nombre; i >= 0 ; i--) {
                System.out.println(i);
            }
        }
}
