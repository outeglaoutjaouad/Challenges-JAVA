import java.util.*;
public class Challenge9 {
    public static void main(String[] args) {
        int [] Liste1 = {1, 2, 3, 4} ;
        int [] Liste2 = {3, 4, 5, 6} ;
        HashSet<Integer> set1 = new HashSet<>();
        HashSet<Integer> set2 = new HashSet<>();
        HashSet<Integer> set3 = new HashSet<>();

        for (int nbr : Liste1){
            set1.add(nbr);
        }
        for (int nbr : Liste2){
            set2.add(nbr);
        }
       for (int nbr : set2){
          if (set1.contains(nbr)){
              set3.add(nbr);
          }

       }
        System.out.println(set1);
        System.out.println((set2));
        System.out.println((set3));
    }
}
