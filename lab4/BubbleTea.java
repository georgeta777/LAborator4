package lab4;

public class BubbleTea extends Bautura implements Personalizabil {
    private final Topping topping;

    public BubbleTea(String denumire, double pret, int stoc, int volumMl, Topping topping) {
        super(denumire, pret, stoc, volumMl);
        this.topping = topping;
    }

    public Topping getTopping() { return topping; }

    @Override
    public double pretFinal() {
        return rotunjeste(super.pretFinal() + topping.getSupliment());
    }

    @Override
    public String categorie() { return Categorii.BUBBLE_TEA; }

    @Override
    public String optiune() { return "topping: " + topping; }

    @Override
    public double suplimentOptiune() { return topping.getSupliment(); }

    @Override
    public int timpPregatireMin() {
        return super.timpPregatireMin() + (topping == Topping.FARA ? 0 : 2);
    }

    @Override
    public String ambalaj() { return "pahar mare cu capac și pai lat"; }

    @Override
    public String toString() {
        return super.toString() + ", " + topping;
    }
}

