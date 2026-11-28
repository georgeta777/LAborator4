package lab4;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class LinieComanda {
    private final Produs produs;
    private int cantitate;

    // nu este public: liniile se creează doar în pachet, din Comanda (compoziție)
    LinieComanda(Produs produs, int cantitate) {
        this.produs = produs;
        this.cantitate = cantitate;
    }

    void mareste(int cantitateSuplimentara) { cantitate += cantitateSuplimentara; }

    public Produs getProdus() { return produs; }
    public int getCantitate() { return cantitate; }

    public BigDecimal subtotal() {
        return BigDecimal.valueOf(produs.pretFinal())
                .multiply(BigDecimal.valueOf(cantitate))
                .setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String toString() {
        return String.format("%s x%d = %s lei", produs.getDenumire(), cantitate, subtotal());
    }
}
