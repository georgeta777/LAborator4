package lab4;

import java.math.BigDecimal;

/** Dacă totalul depășește pragul (100 + 10 * (N % 4) = 100 lei), se scade o sumă fixă. */
public class ReducerePestePrag implements RegulaReducere {
    private final BigDecimal prag;
    private final BigDecimal suma;

    public ReducerePestePrag(int prag, int suma) {
        this.prag = BigDecimal.valueOf(prag);
        this.suma = BigDecimal.valueOf(suma).setScale(2);
    }

    @Override
    public BigDecimal reducere(Comanda comanda) {
        return comanda.totalFaraReduceri().compareTo(prag) > 0 ? suma : BigDecimal.ZERO.setScale(2);
    }
}
