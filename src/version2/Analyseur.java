package version2;

/**
 * Analyseur syntaxique descendant récursif d'expressions arithmétiques
 * (seconde version).
 *
 * <p>La grammaire reconnue est identique à celle de la première version :</p>
 * <pre>
 *     E -&gt; S ;
 *     S -&gt; P | P + S
 *     P -&gt; T | T * P
 *     T -&gt; C | ( S )
 *     C -&gt; 0 | 1 | 2 | ... | 9
 * </pre>
 *
 * <p>Deux différences avec la première version :</p>
 * <ol>
 *   <li>La classe {@link Source} propage désormais le débordement à l'aide de
 *       booléens ; l'analyse de {@code "2+3"} (sans {@code ;}) ne lève donc
 *       plus d'exception.</li>
 *   <li>Pour observer l'intérêt de la règle {@code E}, la méthode
 *       {@link #analyseur()} lance l'analyse directement par {@link #somme()}
 *       au lieu de {@link #expression()}. On constate alors que la chaîne
 *       {@code "2+3$4;"} (où {@code $} a été tapé à la place de {@code *})
 *       n'est <b>pas</b> signalée comme erronée : {@link #somme()} réussit sur
 *       {@code "2+3"} et personne ne vérifie ce qui suit. C'est précisément ce
 *       que la règle {@code E -> S ;} (via {@link #expression()}) permet
 *       d'éviter.</li>
 * </ol>
 *
 * @author Groupe DIC1 - Génie Informatique
 * @version 2.0
 */
public class Analyseur {

    /** Source donnant accès à la chaîne à analyser. */
    private Source source;

    /**
     * Construit un analyseur travaillant sur la source donnée.
     *
     * @param source la source à analyser
     */
    public Analyseur(Source source) {
        this.source = source;
    }

    /**
     * Lance l'analyse en appelant directement {@link #somme()} (et non
     * {@link #expression()}), conformément à l'expérience demandée dans
     * l'énoncé de la seconde version.
     */
    public void analyseur() {
        if (somme()) {
            System.out.println("Expression syntaxiquement correcte.");
        } else {
            System.out.println("Erreur de syntaxe.");
        }
    }

    /**
     * Règle {@code E -> S ;} : une somme suivie d'un point-virgule.
     * Cette méthode reste disponible ; c'est elle qui, en vérifiant le
     * point-virgule terminal, garantit que toute la chaîne a été consommée.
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
     * Règle {@code S -> P | P + S}.
     *
     * @return {@code true} si l'entrée est une somme correcte
     */
    public boolean somme() {
        if (!produit()) {
            return false;
        }
        if (source.premier() == '+') {
            source.suivant();
            return somme();
        }
        return true;
    }

    /**
     * Règle {@code P -> T | T * P}.
     *
     * @return {@code true} si l'entrée est un produit correct
     */
    public boolean produit() {
        if (!terme()) {
            return false;
        }
        if (source.premier() == '*') {
            source.suivant();
            return produit();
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
     * Règle {@code C -> 0 | 1 | ... | 9}.
     *
     * @return {@code true} si le caractère courant est un chiffre
     */
    public boolean chiffre() {
        char c = source.premier();
        if (c >= '0' && c <= '9') {
            source.suivant();
            return true;
        }
        return false;
    }
}
