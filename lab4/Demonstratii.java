package lab4;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class Demonstratii {

    // ---------------------------------------------------------------- ETAPA 1
    public static void etapa1() {
        System.out.println("=== Etapa 1: produsul abstract ===");
        // Produs p = new Produs("x", 10, 5) {...};  -> eroare de compilare:
        //   'Produs' is abstract; cannot be instantiated
        Catalog catalog = Stand.catalogulMeu();
        for (Produs p : catalog.getProduse()) {
            System.out.println(p);
        }
    }

    // ---------------------------------------------------------------- ETAPA 2
    public static void etapa2() {
        System.out.println("=== Etapa 2: interfețele standului ===");
        Catalog catalog = Stand.catalogulMeu();
        List<Produs> produse = new ArrayList<>(catalog.getProduse());
        for (Produs p : produse) {
            System.out.println(p.getDenumire() + " (" + p.categorie() + ")");
            if (p instanceof PregatitLaComanda pc) {
                System.out.println("    - se pregătește la comandă: " + pc.estimare());
            }
            if (p instanceof Personalizabil pz) {
                System.out.printf("    - personalizabil: %s (supliment %.2f lei, are=%b)%n",
                        pz.optiune(), pz.suplimentOptiune(), pz.areSupliment());
            }
            if (p instanceof LaPachet lp) {
                System.out.println("    - la pachet: " + lp.ambalaj());
            }
        }
    }

    // ---------------------------------------------------------------- ETAPA 3
    /** Subclasă nouă, adăugată fără a modifica Catalog. */
    private static class Supa extends Produs {
        Supa(String denumire, double pret, int stoc) { super(denumire, pret, stoc); }

        @Override public double pretFinal() { return getPret(); }
        @Override public String categorie() { return "Supe"; }
    }

    public static void etapa3() {
        System.out.println("=== Etapa 3: catalogul polimorf ===");
        Catalog catalog = Stand.catalogulMeu();
        catalog.afiseaza();
        System.out.println("Valoarea stocului: " + catalog.valoareStoc() + " lei");

        System.out.println("\nDin categoria „" + Categorii.CLATITE + "”:");
        for (Produs p : catalog.dinCategoria(Categorii.CLATITE))
            System.out.println("  " + p.getDenumire());
        System.out.println("Din categoria „" + Categorii.BUBBLE_TEA + "”:");
        for (Produs p : catalog.dinCategoria(Categorii.BUBBLE_TEA))
            System.out.println("  " + p.getDenumire());

        System.out.println("\n--- Verificare manuală pe trei produse ---");
        Catalog mic = new Catalog();
        mic.adauga(catalog.gaseste("Ceai verde cald"));          // 15.00 x 20 = 300.00
        mic.adauga(catalog.gaseste("Mochi cu înghețată"));       // 21.00 x 3  = 63.00
        mic.adauga(catalog.gaseste("Bubble Tea Matcha"));        // 43.00 x 10 = 430.00
        System.out.println("15.00*20 + 21.00*3 + 43.00*10 = 300 + 63 + 430 = 793.00");
        System.out.println("Programul: " + mic.valoareStoc() + " lei");

        System.out.println("\n--- Subclasă nouă (Supa), Catalog nemodificat ---");
        catalog.adauga(new Supa("Supă cremă de dovleac", 18.00, 5));
        for (Produs p : catalog.dinCategoria("Supe")) System.out.println("  " + p);
        System.out.println("Valoarea stocului acum: " + catalog.valoareStoc()
                + " lei (+ 18.00*5 = 90.00)");
    }

    // ---------------------------------------------------------------- ETAPA 4
    public static void etapa4() {
        System.out.println("=== Etapa 4: ordonarea produselor ===");
        Catalog catalog = Stand.catalogulMeu();

        // vânzările zilei (bonurile): produsul = cantitate
        Comanda c = new Comanda();
        c.adauga(catalog.gaseste("Bubble Tea Taro"), 3);
        c.adauga(catalog.gaseste("Ceai verde cald"), 2);
        c.adauga(catalog.gaseste("Clătită cu ciocolată"), 4);
        c.adauga(catalog.gaseste("Cookie cu ciocolată"), 2);
        c.adauga(catalog.gaseste("Bubble Tea Fructe"), 1);
        c.adauga(catalog.gaseste("Limonadă cu mentă"), 1);
        c.adauga(catalog.gaseste("Bubble Tea Matcha"), 2);
        System.out.println("Vândut: Taro 3, Ceai 2, Clătită ciocolată 4, Cookie 2, "
                + "Fructe 1, Limonadă 1, Matcha 2\n");

        System.out.println("--- Ordinea naturală (Comparable: alfabetic) ---");
        List<Produs> naturala = catalog.sortat(null);
        for (Produs p : naturala) System.out.println("  " + p.getDenumire());

        System.out.println("\n--- După prețul final (crescător) ---");
        for (Produs p : catalog.sortat(Comparatori.DUPA_PRET_FINAL))
            System.out.printf("  %-28s %6.2f lei%n", p.getDenumire(), p.pretFinal());

        System.out.println("\n--- După unitățile vândute (crescător) ---");
        for (Produs p : catalog.sortat(Comparatori.DUPA_VANZARI))
            System.out.printf("  %-28s %d buc.%n", p.getDenumire(), p.getVandute());

        System.out.println("\n--- Top " + Parametri.TOP_K + " după vânzări ---");
        for (Produs p : catalog.top(Parametri.TOP_K, Comparatori.VANZARI_DESCRESCATOR))
            System.out.printf("  %-28s %d buc.%n", p.getDenumire(), p.getVandute());

        System.out.println("\n--- Top 3 cele mai scumpe ---");
        for (Produs p : catalog.top(3, Comparatori.DUPA_PRET_FINAL.reversed()))
            System.out.printf("  %-28s %6.2f lei%n", p.getDenumire(), p.pretFinal());
    }

    // ---------------------------------------------------------------- ETAPA 5
    public static void etapa5() {
        System.out.println("=== Etapa 5: regulile de reducere interschimbabile ===");
        Catalog catalog = Stand.catalogulMeu();
        Comanda c = new Comanda();
        c.adauga(catalog.gaseste("Bubble Tea Taro"), 1);      // 38.00
        c.adauga(catalog.gaseste("Bubble Tea Matcha"), 1);    // 43.00
        c.adauga(catalog.gaseste("Clătită cu ciocolată"), 1); // 20.00
        BigDecimal subtotal = c.totalFaraReduceri();
        System.out.println("Comanda: 38.00 + 43.00 + 20.00 = " + subtotal + " lei");

        Map<String, RegulaReducere> reguli = new java.util.LinkedHashMap<>();
        reguli.put("Procent fix " + Parametri.PROCENT_FIX + "%",
                new ReducereProcent(Parametri.PROCENT_FIX));
        reguli.put("Peste " + Parametri.PRAG_COMANDA + " lei: -20 lei",
                new ReducerePestePrag(Parametri.PRAG_COMANDA, 20));
        reguli.put("Perechea dulce", new PerecheaDulce());
        // regulă NOUĂ, ca lambda: 3 lei pentru fiecare bucată - clasa Bon nu se modifică
        reguli.put("3 lei / bucată (lambda)",
                comanda -> BigDecimal.valueOf(3L * comanda.numarBucati()).setScale(2));

        System.out.println("\nCalcul manual:");
        System.out.println("  8% din 101.00 = 8.08  -> 101.00 - 8.08 = 92.92");
        System.out.println("  peste 100 lei -> -20.00 -> 81.00");
        System.out.println("  Perechea dulce: cel mai scump topping = 7.00 -> 94.00");
        System.out.println("  3 lei x 3 bucăți = 9.00 -> 92.00");

        System.out.println("\nAceeași comandă, reguli diferite:");
        String cea = null;
        BigDecimal max = BigDecimal.ZERO;
        for (Map.Entry<String, RegulaReducere> e : reguli.entrySet()) {
            BigDecimal r = e.getValue().reducere(c);
            System.out.printf("  %-30s reducere %6s -> total %7s lei%n",
                    e.getKey(), r, subtotal.subtract(r));
            if (r.compareTo(max) > 0) { max = r; cea = e.getKey(); }
        }
        System.out.println("Cea mai avantajoasă pentru client: " + cea + " (" + max + " lei)\n");

        Bon bon = new Bon(c, reguli.get(cea), cea);
        bon.afiseaza();
    }

    // ---------------------------------------------------------------- ETAPA 6
    public static void etapa6() {
        new ZiLaStand(Stand.catalogulMeu()).ruleaza();
    }
}

