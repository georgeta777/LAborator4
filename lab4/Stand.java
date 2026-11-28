package lab4;

/** Aici (și doar aici) se creează produsele concrete ale standului „Perla FFI”. */
public final class Stand {
    private Stand() { }

    public static Catalog catalogulMeu() {
        Catalog c = new Catalog();
        c.adauga(new Bautura("Ceai verde cald", 15.00, 20, 300));
        c.adauga(new Bautura("Limonadă cu mentă", 18.00, 15, 450));
        c.adauga(new BubbleTea("Bubble Tea Taro", 22.00, 12, 450, Topping.PERLE_TAPIOCA));
        c.adauga(new BubbleTea("Bubble Tea Fructe", 20.00, 12, 450, Topping.JELEU));
        c.adauga(new BubbleTea("Bubble Tea Matcha", 24.00, 10, 450, Topping.SPUMA_BRANZA));
        c.adauga(new Clatita("Clătită cu ciocolată", 20.00, 10, Aluat.CLASIC, 1));
        c.adauga(new Clatita("Clătită brânză-spanac", 24.00, 8, Aluat.INTEGRAL, 2));
        c.adauga(new Clatita("Clătită vegană cu fructe", 22.00, 8, Aluat.VEGAN, 2));
        c.adauga(new Gustare("Mochi cu înghețată", 14.00, 3, 150));
        c.adauga(new Gustare("Cookie cu ciocolată", 10.00, 10, 80));
        c.adauga(new MeniuCombo("Combo Pauză dulce", c.gaseste("Bubble Tea Taro"),
                c.gaseste("Clătită cu ciocolată"), c.gaseste("Cookie cu ciocolată")));
        c.adauga(new MeniuCombo("Combo Ceai și Mochi", c.gaseste("Ceai verde cald"),
                c.gaseste("Mochi cu înghețată")));
        return c;
    }
}
