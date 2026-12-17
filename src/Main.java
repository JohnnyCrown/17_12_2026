import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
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
}