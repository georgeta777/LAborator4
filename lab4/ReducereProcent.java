package lab4;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** Procent fix din total: 5 + N % 5 = 8 %. */
public class ReducereProcent implements RegulaReducere {
    private final int procent;

    public ReducereProcent(int procent) {
        if (procent < 0 || procent > 100) {
            throw new IllegalArgumentException("Procent invalid: " + procent);
        }
        this.procent = procent;
    }

    @Override
    public BigDecimal reducere(Comanda comanda) {
        return comanda.totalFaraReduceri()
                .multiply(BigDecimal.valueOf(procent))
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
    }
}

