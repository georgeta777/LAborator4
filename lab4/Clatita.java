package lab4;

public class Clatita extends Produs implements PregatitLaComanda, Personalizabil, LaPachet {
    private static final double SUPLIMENT_UMPLUTURA = 3.00; // per umplutură după prima

    private final Aluat aluat;
    private final int umpluturi;

    public Clatita(String denumire, double pret, int stoc, Aluat aluat, int umpluturi) {
        super(denumire, pret, stoc);
        if (umpluturi < 1) {
            throw new IllegalArgumentException("O clătită are cel puțin o umplutură");
        }
        this.aluat = aluat;
        this.umpluturi = umpluturi;
    }

    @Override
    public double pretFinal() {
        return rotunjeste(getPret() * aluat.getCoeficient()
                + (umpluturi - 1) * SUPLIMENT_UMPLUTURA);
    }

    @Override
    public String categorie() { return Categorii.CLATITE; }

    @Override
    public String optiune() { return umpluturi + (umpluturi == 1 ? " umplutură" : " umpluturi"); }

    @Override
    public double suplimentOptiune() { return (umpluturi - 1) * SUPLIMENT_UMPLUTURA; }

    @Override
    public int timpPregatireMin() { return 4 + umpluturi; }

    @Override
    public String ambalaj() { return "cutie din carton"; }

    @Override
    public String toString() {
        return super.toString() + ", " + aluat + ", " + umpluturi + " umpl.";
    }
}

