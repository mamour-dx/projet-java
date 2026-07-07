package interpreteur;

/**
 * Interpréteur d'expressions arithmétiques.
 *
 * <p>C'est l'analyseur syntaxique précédent transformé en interpréteur : en
 * plus de vérifier la syntaxe, il <b>calcule la valeur</b> de l'expression.
 * Comme le suggère l'énoncé, la transformation consiste à ajouter une seule
 * instruction (utilisant une {@link Pile}) à chaque méthode :</p>
 * <ul>
 *   <li>{@link #chiffre()} empile la valeur du chiffre rencontré ;</li>
 *   <li>{@link #produit()} dépile deux valeurs, les multiplie et empile le
 *       résultat ;</li>
 *   <li>{@link #somme()} dépile deux valeurs, les additionne et empile le
 *       résultat.</li>
 * </ul>
 *
 * <p>Après l'appel de l'interpréteur, le résultat se trouve seul au sommet de
 * la pile ; {@link #interpreteur()} n'a plus qu'à l'afficher.</p>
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
 * @version 3.0
 */
public class Interpreteur {

    /** Source donnant accès à la chaîne à analyser. */
    private Source source;

    /** Pile servant à évaluer l'expression. */
    private Pile pile;

    /**
     * Construit un interpréteur travaillant sur la source donnée.
     *
     * @param source la source à analyser
     */
    public Interpreteur(Source source) {
        this.source = source;
        this.pile = new Pile();
    }

    /**
     * Analyse puis évalue l'expression. Affiche un message d'erreur si elle est
     * incorrecte, sinon affiche sa valeur (prise au sommet de la pile).
     */
    public void interpreteur() {
        if (expression()) {
            System.out.println("Resultat = " + pile.sommet());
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
     * Règle {@code S -> P | P + S}. Empile la valeur de la somme.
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
            pile.empiler(pile.depiler() + pile.depiler()); // instruction ajoutee
        }
        return true;
    }

    /**
     * Règle {@code P -> T | T * P}. Empile la valeur du produit.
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
            pile.empiler(pile.depiler() * pile.depiler()); // instruction ajoutee
        }
        return true;
    }

    /**
     * Règle {@code T -> C | ( S )}. La valeur du terme est déjà empilée par
     * {@link #chiffre()} ou par la {@link #somme()} entre parenthèses ; aucune
     * instruction supplémentaire n'est nécessaire.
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
     * Règle {@code C -> 0 | 1 | ... | 9}. Empile la valeur du chiffre.
     *
     * @return {@code true} si le caractère courant est un chiffre
     */
    public boolean chiffre() {
        char c = source.premier();
        if (c >= '0' && c <= '9') {
            source.suivant();
            pile.empiler(c - '0'); // instruction ajoutee
            return true;
        }
        return false;
    }
}
