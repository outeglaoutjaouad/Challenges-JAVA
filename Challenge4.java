import java.util.*;
public class Challenge4 {
    public static void main(String[] args) {
        // 4. Mini Distributeur (ATM) :
        Scanner scanner = new Scanner(System.in);

        boolean comp = true;
        while (comp) {
            System.out.print("-----Mini Distributeur----");
            System.out.println("1. Consulter le solde ");
            System.out.println("2. Dépôt  ");
            System.out.println("3. Retrait  ");
            System.out.println("4. Quitter ");
            System.out.println("Entrez votre choix : ");
            String choix = scanner.nextLine();
            switch (choix) {
                case "1":
                    System.out.println("Consulter effectué avec succès. ");
                    break;
                case "2":
                    System.out.println("Dépôt effectué avec succès.");
                    break;
                case "3":
                    System.out.println("Retrait effectué avec succès. ");
                    break;
                case "4":
                    System.out.println("À bientôt");
                    comp = false;
                    break;
                default:
                    System.out.println("choix invalid");
                    break;
            }
        }
    }
}
