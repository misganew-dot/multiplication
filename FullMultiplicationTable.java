package Fullmultiplicationtable;

public class FullMultiplicationTable {

    public static void main(String[] args) {
     int limit = 12;
        System.out.printf("%4s |", "x");
        for (int j = 1; j <= limit; j++) {
            System.out.printf("%5d", j);
        }
        System.out.println("\n------------------------------------------------------------------");

   
        for (int i = 1; i <= limit; i++) {
            System.out.printf("%4d |", i);
            for (int j = 1; j <= limit; j++) {
                System.out.printf("%5d", i * j);
            }
            System.out.println();
        }
    }
}