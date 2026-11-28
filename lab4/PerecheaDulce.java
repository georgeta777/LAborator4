package lab4;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Regula proprie a standului din lucrarea nr. 3, mutată într-o clasă separată:
 * dacă în comandă există un Bubble Tea și o clătită, toppingul cel mai scump e gratuit.
 * Nu mai verifică clase concrete: folosește categoria produsului și interfața Personalizabil.
 */
public class PerecheaDulce implements RegulaReducere {
    @Override
    public BigDecimal reducere(Comanda comanda) {
        boolean areClatita = false;
        double toppingMax = 0;
        for (LinieComanda l : comanda.getLinii()) {
            Produs p = l.getProdus();
            if (p.categorie().equals(Categorii.CLATITE)) {
                areClatita = true;
            } else if (p.categorie().equals(Categorii.BUBBLE_TEA)
                    && p instanceof Personalizabil pz) {
                toppingMax = Math.max(toppingMax, pz.suplimentOptiune());
            }
        }
        double reducere = areClatita ? toppingMax : 0;
        return BigDecimal.valueOf(reducere).setScale(2, RoundingMode.HALF_UP);
    }
}
