package lab4;

/** Parametrii personali ai studentului (N = numărul din catalog). */
public final class Parametri {
    public static final int N = 8;
    // lucrarea nr. 3
    public static final int MIN_PRODUSE = 6 + N % 3;        // 8
    public static final int REDUCERE_COMBO = 10 + N % 6;    // 12 (%)
    public static final int K_CADOU = 3 + N % 4;            // 3
    // lucrarea nr. 4
    public static final int PROCENT_FIX = 5 + N % 5;        // 8 (%)
    public static final int PRAG_COMANDA = 100 + 10 * (N % 4); // 100 lei
    public static final int TOP_K = 3 + N % 3;              // 5

    private Parametri() { }
}
