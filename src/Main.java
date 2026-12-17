import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        zadatak3();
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

    private static void zadatak3() {
        // Napišite Java program koji će omogućiti korisniku unos OIB-a.
        //  a. Provjerite je li uneseni OIB valjan prema pravilima provjere OIB-a u Hrvatskoj:
        // i. OIB mora imati 11 znamenki
        // ii. prvih 10 znamenki OIB-a predstavlja identifikacijski broj, a 11. znamenka je kontrolna
        // znamenka
        // iii. kontrolna znamenka izračunava se pomoću algoritma koji koristi prvih 10 znamenaka
        //
        // iv. algoritam možete pronaći ovdje: https://regos.hr/app/uploads/2018/07/KONTROLA-OIB-a.pdf
        //
        // b. Ispisati rezultat provjere.

        Scanner sc = new Scanner(System.in);

        System.out.println("Unesi OIB:");
        String oib = sc.nextLine();

        final int duzina = 11;

        boolean isValid = oib.length() == duzina && oib.matches("[0-9]{11}");
        
        if (!isValid) {
            System.out.println("OIB mora sadrzavati " + duzina + " brojeva");

            return;
        }

        int ostatak = 10;

        for (int i = 0; i < 10; i++) {
            int znamenka = Character.getNumericValue(oib.charAt(i));
            int ostatakZbroja = (znamenka + ostatak) % 10;

            System.out.println("znamenka= " + znamenka + ", ostatak zbroja= " + ostatakZbroja);

            if (ostatakZbroja == 0) {
                ostatakZbroja = 10;
            }

            ostatak = (ostatakZbroja * 2) % duzina;

            System.out.println("ostatak= " + ostatak);
        }

        int kontrolna = (duzina - ostatak) % 10;
        int zadnja = Character.getNumericValue(oib.charAt(10));

        System.out.println(kontrolna == zadnja ? "Ispravan OIB!" : "Neispravan OIB!");
    }
}