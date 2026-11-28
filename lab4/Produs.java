package lab4;

import java.text.Collator;
import java.util.Locale;

/**
 * ETAPA 1 + 4: Produs este clasă ABSTRACTĂ (un "produs" generic nu se vinde)
 * și implementează Comparable (ordinea naturală: alfabetic după denumire).
 */
public abstract class Produs implements Comparable<Produs> {
    private static final Collator ALFABETIC = Collator.getInstance(Locale.forLanguageTag("ro-RO"));
    private static int contor = 0;

    private final int id;
    private final String denumire;
    private double pret;
    private int stoc;
    private int vandute;

    protected Produs(String denumire, double pret) {
        this(denumire, pret, 10);
    }

    protected Produs(String denumire, double pret, int stoc) {
        valideaza(denumire, pret, stoc);
        this.id = ++contor;
        this.denumire = denumire.trim();
        this.pret = pret;
        this.stoc = stoc;
    }

    private static void valideaza(String denumire, double pret, int stoc) {
        if (denumire == null || denumire.isBlank()) {
            throw new IllegalArgumentException("Denumirea nu poate fi goală");
        }
        valideazaPret(pret);
        if (stoc < 0) {
            throw new IllegalArgumentException("Stocul nu poate fi negativ: " + stoc);
        }
    }

    private static void valideazaPret(double pret) {
        if (Double.isNaN(pret) || pret < 0) {
            throw new IllegalArgumentException("Prețul nu poate fi negativ: " + pret);
        }
    }

    protected static double rotunjeste(double valoare) {
        return Math.round(valoare * 100) / 100.0;
    }

    // ---- metodele abstracte: fiecare subclasă concretă le implementează ----
    public abstract double pretFinal();

    public abstract String categorie();

    // ---- date comune ----
    public int getId() { return id; }
    public String getDenumire() { return denumire; }
    public double getPret() { return pret; }

    public void setPret(double pret) {
        valideazaPret(pret);
        this.pret = pret;
    }

    public int getStoc() { return stoc; }

    /** false pentru produsele fără stoc propriu (meniurile combo). */
    public boolean areStocPropriu() { return true; }

    public void scadeStoc(int cantitate) {
        if (cantitate < 0 || cantitate > stoc) {
            throw new IllegalArgumentException("Cantitate invalidă: " + cantitate);
        }
        stoc -= cantitate;
    }

    public int getVandute() { return vandute; }

    void inregistreazaVanzare(int cantitate) { vandute += cantitate; }

    // ---- ordinea naturală: după denumire (alfabetic), la egalitate după id ----
    @Override
    public int compareTo(Produs alta) {
        int c = ALFABETIC.compare(denumire, alta.denumire);
        return c != 0 ? c : Integer.compare(id, alta.id);
    }

    @Override
    public String toString() {
        return String.format("[%d] %s (%s), baza %.2f lei, final %.2f lei",
                id, denumire, categorie(), getPret(), pretFinal());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        return id == ((Produs) o).id;
    }

    @Override
    public int hashCode() {return Integer.hashCode(id); }
    }
