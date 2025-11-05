import java.util.*;

public class Challenge1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
//1. Bonjour Toi

        System.out.print("Entrez votre nom : ");
        String nom = scanner.nextLine();

        System.out.println("Bonjour, "+ nom+" ! ");

        scanner.close();
}
}
