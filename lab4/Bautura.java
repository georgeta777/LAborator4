package lab4;

/** Concretă: ceaiul cald și limonada sunt obiecte Bautura. */
public class Bautura extends Produs implements PregatitLaComanda, LaPachet {
    private static final int VOLUM_REFERINTA = 300;

    private final int volumMl;

    public Bautura(String denumire, double pret, int stoc, int volumMl) {
        super(denumire, pret, stoc);
        if (volumMl <= 0) {
            throw new IllegalArgumentException("Volumul trebuie să fie pozitiv: " + volumMl);
        }
        this.volumMl = volumMl;
    }

    public int getVolumMl() { return volumMl; }

    @Override
    public double pretFinal() {
        return rotunjeste(getPret() * volumMl / VOLUM_REFERINTA);
    }

    @Override
    public String categorie() { return Categorii.BAUTURI; }

    @Override
    public int timpPregatireMin() { return 2; }

    @Override
    public String ambalaj() { return "pahar cu capac"; }

    @Override
    public String toString() {
        return super.toString() + ", " + volumMl + " ml";
    }
}

