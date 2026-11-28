package lab4;

public enum Aluat {
    CLASIC("clasic", 1.00),
    INTEGRAL("integral", 1.15),
    VEGAN("vegan", 1.20);

    private final String eticheta;
    private final double coeficient;

    Aluat(String eticheta, double coeficient) {
        this.eticheta = eticheta;
        this.coeficient = coeficient;
    }

    public double getCoeficient() { return coeficient; }

    @Override
    public String toString() { return "aluat " + eticheta; }
}
