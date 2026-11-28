package lab4;

import java.math.BigDecimal;

/**
 * ETAPA 5: interfață funcțională. Metoda întoarce SUMA reducerii (nu totalul redus),
 * astfel încât regulile se pot compara direct: cea mai mare sumă = cea mai avantajoasă.
 */
@FunctionalInterface
public interface RegulaReducere {
    RegulaReducere FARA_REDUCERE = comanda -> BigDecimal.ZERO;

    BigDecimal reducere(Comanda comanda);
}
