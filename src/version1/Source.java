package version1;

/**
 * Représente la source de l'analyse : la chaîne de caractères à analyser et
 * l'indice du caractère courant.
 *
 * <p>Dans cette première version, on ne se préoccupe <b>pas</b> du débordement
 * de la chaîne : appeler {@link #premier()} lorsque l'indice a dépassé la fin
 * de la chaîne provoquera une {@link StringIndexOutOfBoundsException}. C'est
 * volontaire — cela met en évidence l'intérêt du point-virgule terminal
 * (voir la seconde version).</p>
 *
 * @author Groupe DIC1 - Génie Informatique
 * @version 1.0
 */
public class Source {

    /** Chaîne de caractères à analyser. */
    private String chaine;

    /** Indice du caractère courant dans la chaîne. */
    private int indice;

    /**
     * Construit une source à partir de la chaîne à analyser.
     * L'indice courant est initialisé au premier caractère.
     *
     * @param chaine la chaîne de caractères à analyser
     */
    public Source(String chaine) {
        this.chaine = chaine;
        this.indice = 0;
    }

    /**
     * Retourne le prochain caractère de la chaîne, <b>sans</b> le consommer
     * (le pointeur n'est pas déplacé).
     *
     * @return le caractère courant
     * @throws StringIndexOutOfBoundsException si l'indice a dépassé la fin de
     *         la chaîne (non traité dans cette version)
     */
    public char premier() {
        return chaine.charAt(indice);
    }

    /**
     * Avance le pointeur d'un caractère (consomme le caractère courant).
     * Le débordement n'est pas traité dans cette version.
     */
    public void suivant() {
        indice++;
    }
}
