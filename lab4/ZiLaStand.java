package lab4;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** ETAPA 6: o zi la stand, versiunea a doua (Catalog + interfețe + reguli de reducere). */
public class ZiLaStand {
    private final Catalog catalog;
    private final Map<String, RegulaReducere> reguli = new LinkedHashMap<>();
    private final List<Bon> bonuri = new ArrayList<>();

    public ZiLaStand(Catalog catalog) {
        this.catalog = catalog;
        inregistreaza("Procent fix " + Parametri.PROCENT_FIX + "%",
                new ReducereProcent(Parametri.PROCENT_FIX));
        inregistreaza("Peste " + Parametri.PRAG_COMANDA + " lei: -20 lei",
                new ReducerePestePrag(Parametri.PRAG_COMANDA, 20));
        inregistreaza("Perechea dulce", new PerecheaDulce());
        // regulă transmisă ca expresie lambda: 25% din valoarea clătitelor din comandă
        inregistreaza("Ziua clătitelor (-25% la clătite)", comanda -> {
            BigDecimal clatite = BigDecimal.ZERO;
            for (LinieComanda l : comanda.getLinii()) {
                if (l.getProdus().categorie().equals(Categorii.CLATITE)) {
                    clatite = clatite.add(l.subtotal());
                }
            }
            return clatite.multiply(new BigDecimal("0.25")).setScale(2, RoundingMode.HALF_UP);
        });
    }

    public final void inregistreaza(String nume, RegulaReducere regula) {
        reguli.put(nume, regula);
    }

    /** ZiLaStand alege regula cu reducerea cea mai mare (la egalitate, prima înregistrată). */
    private Map.Entry<String, RegulaReducere> alegeRegula(Comanda comanda) {
        Map.Entry<String, RegulaReducere> cea = null;
        BigDecimal max = BigDecimal.valueOf(-1);
        for (Map.Entry<String, RegulaReducere> e : reguli.entrySet()) {
            BigDecimal r = e.getValue().reducere(comanda);
            if (r.compareTo(max) > 0) {
                max = r;
                cea = e;
            }
        }
        return cea;
    }

    private void emiteBon(Comanda comanda) {
        if (comanda.esteGoala()) {
            System.out.println("Comanda este goală, nu se emite bon.");
            return;
        }
        Map.Entry<String, RegulaReducere> regula = alegeRegula(comanda);
        Bon bon = new Bon(comanda, regula.getValue(), regula.getKey());
        bon.afiseaza();
        bonuri.add(bon);
    }

    private Comanda comanda(String titlu, Object... perechi) {
        System.out.println("\n--- " + titlu + " ---");
        Comanda c = new Comanda();
        for (int i = 0; i < perechi.length; i += 2) {
            c.adauga(catalog.gaseste((String) perechi[i]), (Integer) perechi[i + 1]);
        }
        return c;
    }

    public void ruleaza() {
        System.out.println("##### O zi la standul „Perla FFI” (versiunea 2) #####");
        System.out.println("Reguli active: " + reguli.keySet());

        emiteBon(comanda("Comanda 1: Bubble Tea + clătită",
                "Bubble Tea Taro", 1, "Clătită cu ciocolată", 1));
        emiteBon(comanda("Comanda 2: comandă mică",
                "Ceai verde cald", 2, "Cookie cu ciocolată", 1));
        emiteBon(comanda("Comanda 3: meniu combo (bonul nr. 3 → cadou)",
                "Combo Pauză dulce", 1, "Limonadă cu mentă", 1));
        emiteBon(comanda("Comanda 4: refuz parțial (stoc Mochi = 3)",
                "Mochi cu înghețată", 5, "Mochi cu înghețată", 3,
                "Clătită vegană cu fructe", 2));
        emiteBon(comanda("Comanda 5: comandă mare",
                "Bubble Tea Matcha", 2, "Bubble Tea Fructe", 1, "Clătită brânză-spanac", 2));
        emiteBon(comanda("Comanda 6: trei combo-uri (bonul nr. 6 → cadou)",
                "Combo Pauză dulce", 3, "Ceai verde cald", 1));
        emiteBon(comanda("Comanda 7: numai clătite",
                "Clătită cu ciocolată", 3, "Clătită vegană cu fructe", 1));

        inchideZiua();
    }

    private void inchideZiua() {
        System.out.println("\n##### Închiderea zilei #####");
        BigDecimal incasari = BigDecimal.ZERO;
        BigDecimal subtotaluri = BigDecimal.ZERO;
        Map<String, BigDecimal> peReguli = new LinkedHashMap<>();
        for (String nume : reguli.keySet()) {
            peReguli.put(nume, BigDecimal.ZERO.setScale(2));
        }
        StringBuilder suma = new StringBuilder();
        for (Bon b : bonuri) {
            incasari = incasari.add(b.getTotal());
            subtotaluri = subtotaluri.add(b.getSubtotal());
            suma.append(suma.length() > 0 ? " + " : "").append(b.getTotal());
            peReguli.merge(b.getNumeRegula(), b.getReducere(), BigDecimal::add);
        }
        System.out.println("Bonuri emise: " + bonuri.size());
        System.out.println("Încasări: " + suma + " = " + incasari + " lei");

        System.out.println("\nTop " + Parametri.TOP_K + " produse după vânzări:");
        int loc = 1;
        for (Produs p : catalog.top(Parametri.TOP_K, Comparatori.VANZARI_DESCRESCATOR)) {
            System.out.printf("  %d. %-28s %d buc.%n", loc++, p.getDenumire(), p.getVandute());
        }

        System.out.println("\nStocul rămas:");
        catalog.afiseaza();
        System.out.println("Valoarea stocului rămas: " + catalog.valoareStoc() + " lei");

        BigDecimal totalReduceri = BigDecimal.ZERO;
        System.out.println("\nReduceri acordate, pe reguli:");
        for (Map.Entry<String, BigDecimal> e : peReguli.entrySet()) {
            System.out.printf("  %-36s %7s lei%n", e.getKey(), e.getValue());
            totalReduceri = totalReduceri.add(e.getValue());
        }
        System.out.println("Suma totală a reducerilor: " + totalReduceri + " lei");
        System.out.println("Verificare: subtotaluri " + subtotaluri + " - reduceri " + totalReduceri
                + " = " + subtotaluri.subtract(totalReduceri) + " (încasări " + incasari + ")");
    }
}

