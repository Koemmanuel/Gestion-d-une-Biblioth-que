/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.univlome.epl.gestion_bibliotheque;

/**
 *
 * @author HP
 */

// Classe représentant un livre avec ses attributs de base
public class Livre {
    /**
     * Attributs privés - Encapsulation des données du livre
     */
    private String titre;
    private String auteur;
    private int anneePublication;
    private String genre;
    
    /**
     *  Constructeur pour initialiser tous les attributs d'un livre
     * @param titre
     * @param auteur
     * @param anneePublication
     * @param genre 
     */
    public Livre(String titre, String auteur, int anneePublication, String genre) {
        this.titre = titre;
        this.auteur = auteur;
        this.anneePublication = anneePublication;
        this.genre = genre;
    }
    
    /**
     *  Getters - Accéder aux attributs depuis l'extérieur de la classe
     * @return 
     */
    public String getTitre() { return titre; }
    public String getAuteur() { return auteur; }
    public int getAnneePublication() { return anneePublication; }
    public String getGenre() { return genre; }
    
    /**
     * Setters - Modifier les attributs depuis l'extérieur
     * 
     */
    public void setTitre(String titre) {
        this.titre = titre;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    public void setAnneePublication(int anneePublication) {
        this.anneePublication = anneePublication;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }
    
    // Redéfinition de toString() pour afficher un livre de façon lisible
    @Override
    public String toString() {
        return String.format(" %s par %s (%d) [%s]", titre, auteur, anneePublication, genre);
    }

}
