package version2;

/**
 * Programme principal de la seconde version de l'analyseur.
 *
 * <p>Il enchaîne les trois essais demandés dans l'énoncé afin d'illustrer
 * l'intérêt de la règle {@code E -> S ;} et de la gestion du débordement :</p>
 * <ul>
 *   <li>{@code "2+3;"}   : expression correcte ;</li>
 *   <li>{@code "2+3$4;"} : le {@code $} (mis à la place de {@code *}) n'est
 *       <b>pas</b> détecté quand l'analyse est lancée par {@code somme()} ;</li>
 *   <li>{@code "2+3"}    : sans point-virgule, le débordement est traité
 *       proprement (plus de {@code StringIndexOutOfBoundsException}).</li>
 * </ul>
 *
 * @author Groupe DIC1 - Génie Informatique
 * @version 2.0
 */
public class Principale {

    /**
     * Point d'entrée du programme.
     *
     * @param args arguments de la ligne de commande (non utilisés)
     */
    public static void main(String[] args) {
        System.out.println("=== Version 2 : gestion du debordement + analyse par somme() ===");

        String[] essais = { "2+3;", "2+3$4;", "2+3" };
        for (String entree : essais) {
            System.out.println();
            System.out.println("Chaine analysee : \"" + entree + "\"");
            Source source = new Source(entree);
            Analyseur analyseur = new Analyseur(source);
            analyseur.analyseur();
        }

        System.out.println();
        System.out.println("Remarque : \"2+3$4;\" est declaree correcte car l'analyse");
        System.out.println("est lancee par somme() : somme() reussit sur \"2+3\" et");
        System.out.println("personne ne verifie le reste. C'est le role de la regle");
        System.out.println("E -> S ; (methode expression()) que d'exiger le ';' final.");
    }
}
