package lab4;

import java.util.Comparator;

/** ETAPA 4: ordini suplimentare (din afara clasei Produs). */
public final class Comparatori {
    /** crescător după prețul final; la egalitate, ordinea naturală (alfabetic) */
    public static final Comparator<Produs> DUPA_PRET_FINAL =
            Comparator.comparingDouble(Produs::pretFinal).thenComparing(Comparator.naturalOrder());

    /** crescător după numărul de unități vândute */
    public static final Comparator<Produs> DUPA_VANZARI =
            Comparator.comparingInt(Produs::getVandute).thenComparing(Comparator.naturalOrder());

    /** cele mai vândute primele; la egalitate, alfabetic */
    public static final Comparator<Produs> VANZARI_DESCRESCATOR =
            Comparator.comparingInt(Produs::getVandute).reversed()
                    .thenComparing(Comparator.naturalOrder());

    private Comparatori() { }
}

