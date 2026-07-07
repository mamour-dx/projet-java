package version1;

/**
 * Analyseur syntaxique descendant récursif d'expressions arithmétiques.
 *
 * <p>Il implémente la grammaire suivante :</p>
 * <pre>
 *     E -&gt; S ;
 *     S -&gt; P | P + S
 *     P -&gt; T | T * P
 *     T -&gt; C | ( S )
 *     C -&gt; 0 | 1 | 2 | ... | 9
 * </pre>
 *
 * <p>Le principe est d'associer une méthode à chaque symbole non terminal :
 * {@link #expression()} pour E, {@link #somme()} pour S, {@link #produit()}
 * pour P, {@link #terme()} pour T et {@link #chiffre()} pour C.</p>
 *
 * <p>Dans cette première version, toutes les méthodes d'analyse retournent une
 * valeur booléenne pour gérer les erreurs : une erreur détectée par exemple
 * dans {@link #chiffre()} est remontée jusqu'à {@link #analyseur()}, qui émet
 * le message d'erreur.</p>
 *
 * @author Groupe DIC1 - Génie Informatique
 * @version 1.0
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
     * Lance l'analyse complète de l'expression et écrit un message selon le
     * résultat.
     *
     * <p>Elle se contente d'appeler {@link #expression()} (qui vérifie
     * notamment la présence du point-virgule terminal) puis affiche le
     * verdict.</p>
     */
    public void analyseur() {
        if (expression()) {
            System.out.println("Expression syntaxiquement correcte.");
        } else {
            System.out.println("Erreur de syntaxe.");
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
     * Règle {@code S -> P | P + S} : un produit, éventuellement suivi de
     * {@code + } et d'une autre somme.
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
     * Règle {@code P -> T | T * P} : un terme, éventuellement suivi de
     * {@code * } et d'un autre produit.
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
     * Règle {@code T -> C | ( S )} : un chiffre, ou une somme entre
     * parenthèses.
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
     * Règle {@code C -> 0 | 1 | ... | 9} : un chiffre décimal.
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
