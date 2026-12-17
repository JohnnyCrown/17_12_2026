import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        zadatak2();
    }

    private static void zadatak1() {
        // Napišite program u Javi koji će učitati niz znakova (string) sa standardnog ulaza i okrenuti redoslijed riječi u unesenom stringu.
        // Prikazati transformirani string s obrnutim redoslijedom riječi.
        // - Primjer ulaza: Dobar dan svima
        // - Primjer izlaza: svima dan Dobar

        Scanner sc = new Scanner(System.in);

        System.out.println("Unesi recenicu:");
        String input = sc.nextLine();

        String[] inputArr = input.split("\\s");

        for (int i = inputArr.length - 1; i >= 0; i--) {
            if (i != 0) {
                inputArr[i] = inputArr[i].concat(" ");
            }

            System.out.print(inputArr[i]);
        }
    }

    private static void zadatak2() {
        // Napišite Java program koji će omogućiti korisniku unos niza (polja) cijelih brojeva.
        //  a. Program treba pronaći i ispisati najmanji i najveći broj u nizu.

        Scanner sc = new Scanner(System.in);

        System.out.println("Unesi duljinu niza:");
        int duljina = sc.nextInt();
        int[] niz = new int[duljina];

        for (int i = 0; i < duljina; i++) {
            System.out.println("Unesi " + (i + 1) + ". cijeli broj:");
            niz[i] = sc.nextInt();
        }

        int najmanji = niz[0];
        int najveci = niz[0];

        for (int i = 1; i < duljina; i++) {
            if (niz[i] <= najmanji) {
                najmanji = niz[i];
            }

            if (niz[i] >= najveci) {
                najveci = niz[i];
            }
        }

        System.out.println("Najmanji= " + najmanji);
        System.out.println("Najveci= " + najveci);
    }
}