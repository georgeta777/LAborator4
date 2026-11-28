package lab4;

public enum Topping {
    FARA("fără topping", 0.00),
    PERLE_TAPIOCA("perle de tapioca", 5.00),
    JELEU("jeleu de fructe", 4.00),
    SPUMA_BRANZA("spumă de brânză", 7.00);

    private final String eticheta;
    private final double supliment;

    Topping(String eticheta, double supliment) {
        this.eticheta = eticheta;
        this.supliment = supliment;
    }

    public double getSupliment() { return supliment; }

    @Override
    public String toString() { return eticheta; }
}

