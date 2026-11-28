package lab4;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/** Este un Produs (se comandă) și are produse (componentele) - agregare. */
public class MeniuCombo extends Produs implements PregatitLaComanda {
    private final List<Produs> componente = new ArrayList<>();

    public MeniuCombo(String denumire, Produs... produse) {
        super(denumire, 0, 0);
        for (Produs p : produse) {
            adaugaComponenta(p);
        }
        if (componente.size() < 2) {
            throw new IllegalArgumentException("Un combo are cel puțin două componente");
        }
    }

    private void adaugaComponenta(Produs p) {
        if (p == null || componente.contains(p)) {
            throw new IllegalArgumentException("Componentă nulă sau repetată");
        }
        componente.add(p);
    }

    /** Prețul de bază al combo-ului = suma prețurilor finale ale componentelor. */
    @Override
    public double getPret() {
        BigDecimal suma = BigDecimal.ZERO;
        for (Produs p : componente) {
            suma = suma.add(BigDecimal.valueOf(p.pretFinal()));
        }
        return suma.doubleValue();
    }

    @Override
    public double pretFinal() {
        return BigDecimal.valueOf(getPret())
                .multiply(BigDecimal.valueOf(100 - Parametri.REDUCERE_COMBO))
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP)
                .doubleValue();
    }

    @Override
    public String categorie() { return Categorii.COMBO; }

    @Override
    public boolean areStocPropriu() { return false; }

    /** Stocul combo-ului = stocul componentei cu cel mai mic stoc. */
    @Override
    public int getStoc() {
        int minim = Integer.MAX_VALUE;
        for (Produs p : componente) {
            minim = Math.min(minim, p.getStoc());
        }
        return minim;
    }

    @Override
    public void scadeStoc(int cantitate) {
        if (cantitate < 0 || cantitate > getStoc()) {
            throw new IllegalArgumentException("Cantitate invalidă: " + cantitate);
        }
        for (Produs p : componente) {
            p.scadeStoc(cantitate);
        }
    }

    /** Timpul combo-ului = cel mai lung timp dintre componentele care se pregătesc la comandă. */
    @Override
    public int timpPregatireMin() {
        int max = 0;
        for (Produs p : componente) {
            if (p instanceof PregatitLaComanda pc) {
                max = Math.max(max, pc.timpPregatireMin());
            }
        }
        return max;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(super.toString())
                .append(", combo -").append(Parametri.REDUCERE_COMBO).append("%: ");
        for (int i = 0; i < componente.size(); i++) {
            sb.append(i > 0 ? " + " : "").append(componente.get(i).getDenumire());
        }
        return sb.toString();
    }
}
