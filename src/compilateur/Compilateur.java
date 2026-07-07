package compilateur;

/**
 * Compilateur d'expressions arithmétiques.
 *
 * <p>C'est l'interpréteur précédent transformé en compilateur : au lieu
 * d'<b>exécuter</b> les instructions qui manipulent la pile, on les
 * <b>écrit</b> (ici sur l'écran). Comme le dit l'énoncé, il suffit de mettre
 * les instructions qui utilisent la pile dans un {@code println()}.</p>
 *
 * <p>Le compilateur produit ainsi une suite d'instructions pour une machine à
 * pile (code postfixé / notation polonaise inverse). Par exemple, la chaîne
 * {@code "(2+3)*4;"} est compilée en :</p>
 * <pre>
 *     EMPILER 2
 *     EMPILER 3
 *     ADDITIONNER
 *     EMPILER 4
 *     MULTIPLIER
 * </pre>
 *
 * <p>Grammaire reconnue :</p>
 * <pre>
 *     E -&gt; S ;
 *     S -&gt; P | P + S
 *     P -&gt; T | T * P
 *     T -&gt; C | ( S )
 *     C -&gt; 0 | 1 | 2 | ... | 9
 * </pre>
 *
 * @author Groupe DIC1 - Génie Informatique
 * @version 4.0
 */
public class Compilateur {

    /** Source donnant accès à la chaîne à analyser. */
    private Source source;

    /**
     * Construit un compilateur travaillant sur la source donnée.
     *
     * @param source la source à analyser
     */
    public Compilateur(Source source) {
        this.source = source;
    }

    /**
     * Analyse l'expression et, si elle est correcte, écrit le code compilé
     * correspondant (généré au fil de l'analyse par les autres méthodes).
     */
    public void compilateur() {
        if (expression()) {
            System.out.println("; --- compilation reussie ---");
        } else {
            System.out.println("Erreur de syntaxe : compilation abandonnee.");
        }
    }

    /**
     * Règle {@code E -> S ;} : une somme suivie d'un point-virgule.
     *
     * @return {@code true} si l'entrée est une somme correcte terminée par
     *         un point-virgule
     */
    public boolean expression() {
        if (!somme()) {
            return false;
        }
        if (source.premier() != ';') {
            return false;
        }
        source.suivant();
        return true;
    }

    /**
     * Règle {@code S -> P | P + S}. Émet l'instruction {@code ADDITIONNER}.
     *
     * @return {@code true} si l'entrée est une somme correcte
     */
    public boolean somme() {
        if (!produit()) {
            return false;
        }
        if (source.premier() == '+') {
            source.suivant();
            if (!somme()) {
                return false;
            }
            System.out.println("ADDITIONNER"); // instruction ecrite au lieu d'etre executee
        }
        return true;
    }

    /**
     * Règle {@code P -> T | T * P}. Émet l'instruction {@code MULTIPLIER}.
     *
     * @return {@code true} si l'entrée est un produit correct
     */
    public boolean produit() {
        if (!terme()) {
            return false;
        }
        if (source.premier() == '*') {
            source.suivant();
            if (!produit()) {
                return false;
            }
            System.out.println("MULTIPLIER"); // instruction ecrite au lieu d'etre executee
        }
        return true;
    }

    /**
     * Règle {@code T -> C | ( S )}.
     *
     * @return {@code true} si l'entrée est un terme correct
     */
    public boolean terme() {
        if (source.premier() == '(') {
            source.suivant();
            if (!somme()) {
                return false;
            }
            if (source.premier() != ')') {
                return false;
            }
            source.suivant();
            return true;
        }
        return chiffre();
    }

    /**
     * Règle {@code C -> 0 | 1 | ... | 9}. Émet l'instruction {@code EMPILER n}.
     *
     * @return {@code true} si le caractère courant est un chiffre
     */
    public boolean chiffre() {
        char c = source.premier();
        if (c >= '0' && c <= '9') {
            source.suivant();
            System.out.println("EMPILER " + (c - '0')); // instruction ecrite au lieu d'etre executee
            return true;
        }
        return false;
    }
}
