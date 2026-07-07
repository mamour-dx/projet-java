package compilateur;

/**
 * Programme principal du compilateur.
 *
 * <p>Il soumet plusieurs expressions au compilateur et affiche le code à pile
 * généré pour chacune.</p>
 *
 * @author Groupe DIC1 - Génie Informatique
 * @version 4.0
 */
public class Principale {

    /**
     * Point d'entrée du programme.
     *
     * @param args arguments de la ligne de commande (non utilisés)
     */
    public static void main(String[] args) {
        System.out.println("=== Compilateur : generation de code a pile ===");

        String[] essais = {
            "2+3;",
            "2+3*4;",
            "(2+3)*4;"
        };

        for (String entree : essais) {
            System.out.println();
            System.out.println("Source : \"" + entree + "\"");
            System.out.println("Code genere :");
            Source source = new Source(entree);
            Compilateur compil = new Compilateur(source);
            compil.compilateur();
        }
    }
}
