package lab4;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/** ETAPA 3: catalog polimorf — fără nume de subclase concrete în această clasă. */
public class Catalog {
    private final List<Produs> produse = new ArrayList<>();

    public void adauga(Produs p) {
        if (p == null || produse.contains(p)) {
            throw new IllegalArgumentException("Produs nul sau deja în catalog");
        }
        produse.add(p);
    }

    public Produs gaseste(String denumire) {
        for (Produs p : produse) {
            if (p.getDenumire().equals(denumire)) {
                return p;
            }
        }
        throw new IllegalArgumentException("Produs inexistent: " + denumire);
    }

    public List<Produs> getProduse() { return Collections.unmodifiableList(produse); }

    public void afiseaza() {
        System.out.printf("%-4s %-30s %-14s %9s %9s %5s%n", "Id", "Denumire",
                "Categorie", "Preț bază", "Preț final", "Stoc");
        for (Produs p : produse) {
            System.out.printf("%-4d %-30s %-14s %9.2f %9.2f %5d%n", p.getId(), p.getDenumire(),
                    p.categorie(), p.getPret(), p.pretFinal(), p.getStoc());
        }
    }

    /** Suma (preț final × stoc), cu BigDecimal. Combo-urile nu au stoc propriu: nu se adună. */
    public BigDecimal valoareStoc() {
        BigDecimal suma = BigDecimal.ZERO;
        for (Produs p : produse) {
            if (p.areStocPropriu()) {
                BigDecimal pret = BigDecimal.valueOf(p.pretFinal());
                suma = suma.add(pret.multiply(BigDecimal.valueOf(p.getStoc())));
            }
        }
        return suma.setScale(2, RoundingMode.HALF_UP);
    }

    public List<Produs> dinCategoria(String categorie) {
        List<Produs> rezultat = new ArrayList<>();
        for (Produs p : produse) {
            if (p.categorie().equalsIgnoreCase(categorie)) {
                rezultat.add(p);
            }
        }
        return rezultat;
    }

    /** O copie a listei, ordonată după criteriu (catalogul în sine nu se modifică). */
    public List<Produs> sortat(Comparator<? super Produs> criteriu) {
        List<Produs> copie = new ArrayList<>(produse);
        copie.sort(criteriu);
        return copie;
    }

    /** Primele k produse după criteriul dat. */
    public List<Produs> top(int k, Comparator<Produs> criteriu) {
        List<Produs> ordonate = sortat(criteriu);
        return new ArrayList<>(ordonate.subList(0, Math.min(k, ordonate.size())));
    }
}
