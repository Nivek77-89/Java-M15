package practical_fonaments;

import java.util.Scanner;

public class Practical_fonaments {

    public static void main(String[] args) {
        Scanner teclat = new Scanner(System.in);

        System.out.print("Introdueix la teva edat: ");
        int edat = teclat.nextInt();

        boolean esMajorEdat = edat >= 18;

        if (esMajorEdat) {
            System.out.println("Ets major d'edat");
        } else {
            System.out.println("Ets menor d'edad");
        }

        teclat.close();
    }
}