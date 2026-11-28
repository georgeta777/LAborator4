package lab4;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        System.out.println("Parametri: N = " + Parametri.N + ", procent fix = "
                + Parametri.PROCENT_FIX + "%, prag = " + Parametri.PRAG_COMANDA
                + " lei, top = " + Parametri.TOP_K);
        Scanner sc = new Scanner(System.in);
        int optiune;
        do {
            System.out.println("\n=== Perla FFI — Lucrarea 4 ===");
            System.out.println("1. Produsul abstract");
            System.out.println("2. Interfețele standului");
            System.out.println("3. Catalogul polimorf");
            System.out.println("4. Ordonarea produselor");
            System.out.println("5. Regulile de reducere");
            System.out.println("6. O zi la stand (versiunea 2)");
            System.out.println("0. Ieșire");
            System.out.print("Alege: ");
            optiune = sc.nextInt();
            System.out.println();
            switch (optiune) {
                case 1 -> Demonstratii.etapa1();
                case 2 -> Demonstratii.etapa2();
                case 3 -> Demonstratii.etapa3();
                case 4 -> Demonstratii.etapa4();
                case 5 -> Demonstratii.etapa5();
                case 6 -> Demonstratii.etapa6();
                case 0 -> System.out.println("La revedere!");
                default -> System.out.println("Opțiune inexistentă");
            }
        } while (optiune != 0);
    }
}

