import java.util.*;
public class Challenge3 {
    public static void main(String[] args) {
        //3. Jeu du Nombre Mystère
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int rad = random.nextInt(10);
        int nbr;
        do {
            System.out.println("Devinez le nombre : ");
            nbr = scanner.nextInt();
            if (nbr == rad) {
                System.out.println("Bravo ! Vous avez trouvé.");
                break;
            } else if (rad > nbr) {
                System.out.println("Trop petit ! Essayez encore.");
            } else {
                System.out.println("Trop grand ! Essayez encore.");
            }
        } while (nbr != rad);

        scanner.close();
    }
}
