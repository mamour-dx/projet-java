package interpreteur;

/**
 * Pile d'entiers (structure LIFO) utilisée par l'interpréteur pour évaluer les
 * expressions arithmétiques.
 *
 * <p>Lorsqu'on rencontre un chiffre, on empile sa valeur. Chaque méthode de
 * l'analyseur empile la valeur qu'elle calcule ; à la fin, le résultat est
 * seul au sommet de la pile.</p>
 *
 * @author Groupe DIC1 - Génie Informatique
 * @version 3.0
 */
public class Pile {

    /** Tableau contenant les éléments de la pile. */
    private int[] elements;

    /** Indice du sommet de la pile ({@code -1} si la pile est vide). */
    private int sommet;

    /**
     * Construit une pile vide de capacité initiale suffisante pour les
     * expressions courantes.
     */
    public Pile() {
        this.elements = new int[128];
        this.sommet = -1;
    }

    /**
     * Empile une valeur au sommet de la pile.
     *
     * @param valeur la valeur à empiler
     */
    public void empiler(int valeur) {
        this.sommet++;
        this.elements[this.sommet] = valeur;
    }

    /**
     * Dépile et retourne la valeur située au sommet de la pile.
     *
     * @return la valeur retirée du sommet
     */
    public int depiler() {
        int valeur = this.elements[this.sommet];
        this.sommet--;
        return valeur;
    }

    /**
     * Retourne (sans la retirer) la valeur située au sommet de la pile.
     *
     * @return la valeur au sommet de la pile
     */
    public int sommet() {
        return this.elements[this.sommet];
    }

    /**
     * Indique si la pile est vide.
     *
     * @return {@code true} si la pile ne contient aucun élément
     */
    public boolean estVide() {
        return this.sommet == -1;
    }
}
