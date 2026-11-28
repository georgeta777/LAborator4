package lab4;

/** Capacitate: produsul poate fi personalizat (topping, umpluturi). */
public interface Personalizabil {
    String optiune();

    double suplimentOptiune();

    default boolean areSupliment() {
        return suplimentOptiune() > 0;
    }
}
