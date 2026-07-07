package version1;

/**
 * Programme principal de la première version de l'analyseur.
 *
 * <p>Il soumet la chaîne {@code "2+3;"} à l'analyseur, comme demandé dans
 * l'énoncé.</p>
 *
 * @author Groupe DIC1 - Génie Informatique
 * @version 1.0
 */
public class Principale {

    /**
     * Point d'entrée du programme.
     *
     * @param args arguments de la ligne de commande (non utilisés)
     */
    public static void main(String[] args) {
        String entree = "2+3;";
        System.out.println("=== Version 1 : analyseur booleen ===");
        System.out.println("Chaine analysee : \"" + entree + "\"");

        Source source = new Source(entree);
        Analyseur analyseur = new Analyseur(source);
        analyseur.analyseur();
    }
}
