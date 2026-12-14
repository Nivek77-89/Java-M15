package practical_fonaments;

import java.util.Scanner;

public class Practical_fonaments {

    public static void main(String[] args) {
        Scanner teclat = new Scanner(System.in);

        System.out.print("Introdueix el primer nombre decimal (ex. 4,5): ");
        double num1 = teclat.nextDouble();

        System.out.print("Introdueix el segon nombre decimal (ex. 2,0): ");
        double num2 = teclat.nextDouble();

        double suma = num1 + num2;
        double producte = num1 * num2;

        System.out.println("Suma: " + suma);
        System.out.println("Producte: " + producte);

        teclat.close();
    }
}