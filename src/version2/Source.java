package version2;

/**
 * Représente la source de l'analyse : la chaîne de caractères à analyser et
 * l'indice du caractère courant.
 *
 * <p>Par rapport à la première version, cette classe <b>traite le débordement
 * de la chaîne</b>, toujours à l'aide de booléens. Lorsque le pointeur atteint
 * la fin de la chaîne :</p>
 * <ul>
 *   <li>{@link #premier()} retourne le caractère sentinelle {@link #FIN}
 *       au lieu de lever une exception ;</li>
 *   <li>{@link #suivant()} retourne {@code false} pour signaler le
 *       débordement.</li>
 * </ul>
 *
 * <p>Ainsi, analyser {@code "2+3"} (sans point-virgule) ne provoque plus de
 * {@link StringIndexOutOfBoundsException} : le débordement est propagé
 * proprement.</p>
 *
 * @author Groupe DIC1 - Génie Informatique
 * @version 2.0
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
     * Retourne le caractère courant sans le consommer. En cas de débordement,
     * retourne le caractère sentinelle {@link #FIN} (aucune exception n'est
     * levée).
     *
     * @return le caractère courant, ou {@link #FIN} si la fin est dépassée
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
     *         débordement (fin de chaîne déjà atteinte)
     */
    public boolean suivant() {
        if (indice >= chaine.length()) {
            return false;
        }
        indice++;
        return true;
    }
}
