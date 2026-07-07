package interpreteur;

/**
 * Programme principal de l'interpréteur.
 *
 * <p>Il soumet plusieurs expressions à l'interpréteur et affiche leur valeur,
 * ou un message d'erreur si elles sont incorrectes.</p>
 *
 * @author Groupe DIC1 - Génie Informatique
 * @version 3.0
 */
public class Principale {

    /**
     * Point d'entrée du programme.
     *
     * @param args arguments de la ligne de commande (non utilisés)
     */
    public static void main(String[] args) {
        System.out.println("=== Interpreteur : evaluation des expressions ===");

        String[] essais = {
            "2+3;",          // -> 5
            "2*3+4;",        // -> 10
            "2+3*4;",        // -> 14
            "(2+3)*4;",      // -> 20
            "2*(3+4)*5;",    // -> 70
            "2+3$4;"         // -> erreur (le ; ne suit pas la somme)
        };

        for (String entree : essais) {
            System.out.print("\"" + entree + "\"  ->  ");
            Source source = new Source(entree);
            Interpreteur interp = new Interpreteur(source);
            interp.interpreteur();
        }
    }
}
