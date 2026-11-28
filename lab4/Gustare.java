package lab4;

public class Gustare extends Produs implements LaPachet {
    private final int gramaj; // prețul de bază este pentru 100 g

    public Gustare(String denumire, double pret, int stoc, int gramaj) {
        super(denumire, pret, stoc);
        if (gramaj <= 0) {
            throw new IllegalArgumentException("Gramajul trebuie să fie pozitiv: " + gramaj);
        }
        this.gramaj = gramaj;
    }

    @Override
    public double pretFinal() {
        return rotunjeste(getPret() * gramaj / 100.0);
    }

    @Override
    public String categorie() { return Categorii.GUSTARI; }

    @Override
    public String ambalaj() { return "pungă de hârtie"; }

    @Override
    public String toString() {
        return super.toString() + ", " + gramaj + " g";
    }
}
