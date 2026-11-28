package lab4;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Bon {
    public static final String CADOU = "pahar reutilizabil FFI + o porție de perle de probă";

    private static int contor = 0;

    private final int numar;
    private final Comanda comanda;          // agregare
    private final RegulaReducere regula;    // comportament transmis din exterior
    private final String numeRegula;
    private final BigDecimal reducere;
    private final String cadou;

    public Bon(Comanda comanda) {
        this(comanda, RegulaReducere.FARA_REDUCERE, "fără reducere");
    }

    public Bon(Comanda comanda, RegulaReducere regula, String numeRegula) {
        if (comanda == null || comanda.esteGoala()) {
            throw new IllegalArgumentException("Nu se poate emite bon pentru o comandă goală");
        }
        this.numar = ++contor;
        this.comanda = comanda;
        this.regula = regula;
        this.numeRegula = numeRegula;
        BigDecimal subtotal = comanda.totalFaraReduceri();
        BigDecimal r = regula.reducere(comanda).setScale(2, RoundingMode.HALF_UP);
        this.reducere = r.signum() < 0 ? BigDecimal.ZERO.setScale(2) : r.min(subtotal);
        this.cadou = (numar % Parametri.K_CADOU == 0) ? CADOU : null;
    }

    public int getNumar() { return numar; }
    public Comanda getComanda() { return comanda; }
    public String getNumeRegula() { return numeRegula; }
    public BigDecimal getReducere() { return reducere; }

    public BigDecimal getSubtotal() { return comanda.totalFaraReduceri(); }

    public BigDecimal getTotal() {
        return comanda.totalFaraReduceri().subtract(reducere).setScale(2, RoundingMode.HALF_UP);
    }

    public void afiseaza() {
        System.out.println("============ Perla FFI — Bon nr. " + numar + " ============");
        for (LinieComanda l : comanda.getLinii()) {
            System.out.printf("%-26s %2d x %6.2f = %7.2f%n", l.getProdus().getDenumire(),
                    l.getCantitate(), l.getProdus().pretFinal(), l.subtotal());
        }
        System.out.println("------------------------------------------");
        System.out.printf("Subtotal: %s lei%n", getSubtotal());
        if (reducere.signum() > 0) {
            System.out.printf("Reducere „%s”: -%s lei%n", numeRegula, reducere);
        }
        System.out.printf("TOTAL: %s lei%n", getTotal());
        if (cadou != null) {
            System.out.println("*** Cadou (bonul nr. " + numar + "): " + cadou + " ***");
        }
        System.out.println("==========================================");
    }
}

