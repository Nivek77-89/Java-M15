package practical_fonaments;

import java.util.Scanner;

public class Practical_fonaments {

    public static void main(String[] args) {
        Scanner teclat = new Scanner(System.in);

        System.out.print("Introdueix el teu nom: ");
        String nom = teclat.nextLine();

        System.out.print("Introdueix la teva edat: ");
        int edat = teclat.nextInt();

        System.out.println("Hola " + nom + ", tens " + edat + " anys.");

        teclat.close();
    }
}