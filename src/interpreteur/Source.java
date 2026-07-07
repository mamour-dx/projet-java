package interpreteur;

/**
 * Source de l'analyse : chaîne à analyser et indice courant, avec gestion du
 * débordement par booléens (reprise de la seconde version).
 *
 * @author Groupe DIC1 - Génie Informatique
 * @version 3.0
 */
public class Source {

    /** Caractère sentinelle retourné lorsque la fin de la chaîne est dépassée. */
    public static final char FIN = '\0';

    /** Chaîne de caractères à analyser. */
    private String chaine;

    /** Indice du caractère courant dans la chaîne. */
    private int indice;

    /**
     * Construit une source à partir de la chaîne à analyser.
     *
     * @param chaine la chaîne de caractères à analyser
     */
    public Source(String chaine) {
        this.chaine = chaine;
        this.indice = 0;
    }

    /**
     * Retourne le caractère courant sans le consommer, ou {@link #FIN} si la
     * fin de la chaîne est dépassée.
     *
     * @return le caractère courant ou {@link #FIN}
     */
    public char premier() {
        if (indice >= chaine.length()) {
            return FIN;
        }
        return chaine.charAt(indice);
    }

    /**
     * Avance le pointeur d'un caractère.
     *
     * @return {@code true} si l'avancement a réussi, {@code false} en cas de
     *         débordement
     */
    public boolean suivant() {
        if (indice >= chaine.length()) {
            return false;
        }
        indice++;
        return true;
    }
}
