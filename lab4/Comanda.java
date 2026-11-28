package lab4;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Comanda {
    private final List<LinieComanda> linii = new ArrayList<>();

    /** Adaugă produsul; la stoc insuficient îl refuză cu un mesaj și întoarce false. */
    public boolean adauga(Produs p, int cantitate) {
        if (p == null || cantitate <= 0) {
            System.out.println("Refuzat: date invalide pentru comandă");
            return false;
        }
        if (p.getStoc() < cantitate) {
            System.out.println("Refuzat: " + p.getDenumire() + " — stoc insuficient (cerut "
                    + cantitate + ", disponibil " + p.getStoc() + ")");
            return false;
        }
        LinieComanda existenta = gasesteLinia(p);
        if (existenta != null) {
            existenta.mareste(cantitate);
        } else {
            linii.add(new LinieComanda(p, cantitate));
        }
        p.scadeStoc(cantitate);
        p.inregistreazaVanzare(cantitate);
        return true;
    }

    private LinieComanda gasesteLinia(Produs p) {
        for (LinieComanda l : linii) {
            if (l.getProdus().equals(p)) {
                return l;
            }
        }
        return null;
    }

    public List<LinieComanda> getLinii() { return Collections.unmodifiableList(linii); }

    public boolean esteGoala() { return linii.isEmpty(); }

    public int numarBucati() {
        int n = 0;
        for (LinieComanda l : linii) n += l.getCantitate();
        return n;
    }

    public BigDecimal totalFaraReduceri() {
        BigDecimal suma = BigDecimal.ZERO;
        for (LinieComanda l : linii) {
            suma = suma.add(l.subtotal());
        }
        return suma.setScale(2, RoundingMode.HALF_UP);
    }
}
