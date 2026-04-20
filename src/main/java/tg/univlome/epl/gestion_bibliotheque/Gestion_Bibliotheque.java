/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package tg.univlome.epl.gestion_bibliotheque;

/**
 *
 * @author HP
 */
public class Gestion_Bibliotheque {

    public static void main(String[] args) {
        Bibliotheque bibliotheque = new Bibliotheque();

        // Ajout des livres
        bibliotheque.ajouterLivre(new Livre("Les Miserables",       "Victor Hugo",         1862, "Roman"));
        bibliotheque.ajouterLivre(new Livre("Notre-Dame de Paris",  "Victor Hugo",         1831, "Roman"));
        bibliotheque.ajouterLivre(new Livre("Fondation",            "Isaac Asimov",        1951, "Science-fiction"));
        bibliotheque.ajouterLivre(new Livre("Dune",                 "Frank Herbert",       1965, "Science-fiction"));
        bibliotheque.ajouterLivre(new Livre("Le Seigneur des Anneaux", "J.R.R. Tolkien",   1954, "Fantastique"));
        bibliotheque.ajouterLivre(new Livre("Sapiens",              "Yuval Noah Harari",   2011, "Histoire"));
        bibliotheque.ajouterLivre(new Livre("1984",                 "George Orwell",       1949, "Science-fiction"));

        // Affichages
        bibliotheque.afficherTousLesLivres();
        bibliotheque.afficherAuteursUniques();
        bibliotheque.afficherLivresParGenre("Science-fiction");
        bibliotheque.afficherGenreLePlusRepresente();
    }
}
