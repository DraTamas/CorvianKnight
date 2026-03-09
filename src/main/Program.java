package main;

public class Program {
    public static void main(String[] args) {
        CorvianKnight knight1 = new CorvianKnight(20, 5, 8, 3);
        CorvianKnight knight2 = new CorvianKnight(18, 6, 7, 4);

        System.out.println("Kezdeti állapotok:");
        System.out.println("Knight1: " + knight1.allapot());
        System.out.println("Knight2: " + knight2.allapot());
        System.out.println();
          
        knight1.sebzestKap(knight2.getFegyverSebzes());
        knight2.sebzestKap(knight1.getFegyverSebzes());

        System.out.println("Állapotok harc után:");
        System.out.println("Knight1: " + knight1.allapot());
        System.out.println("Knight2: " + knight2.allapot());
        System.out.println();

        if (knight1.egyforma(knight2)) {
            System.out.println("A két lovag teljesen egyforma.");
        } else {
            System.out.println("A két lovag nem egyforma.");
        }
    }
}