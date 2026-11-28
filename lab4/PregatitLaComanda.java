package lab4;

/** Capacitate: produsul se pregătește la comandă și are un timp de așteptare. */
public interface PregatitLaComanda {
    int timpPregatireMin();

    default String estimare() {
        int t = timpPregatireMin();
        return t <= 3 ? "rapid (~" + t + " min)" : "~" + t + " min";
    }
}

