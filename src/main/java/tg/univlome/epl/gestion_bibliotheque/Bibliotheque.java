/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.univlome.epl.gestion_bibliotheque;

/**
 *
 * @author HP
 */
import java.util.*;

// Classe expliquant le fonctionnement de la bibliothèque
public class Bibliotheque {
    // ArrayList : stocke et conserve tous les livres dans leur ordre d'ajout
    private List<Livre> livres = new ArrayList<>();
    
    
    // HashSet : stocke uniquement les auteurs distincts (pas de doublons)
    private Set<String> auteurs = new HashSet<>();
    
    // HashMap : associe chaque genre à la liste des livres correspondants
    private Map<String, List<Livre>> livresParGenre = new HashMap<>();
    
    // Ajoute un livre dans les trois collections simultanément
    public void ajouterLivre(Livre livre) {
        // Ajout du livre dans la liste générale
        livres.add(livre);
        
        // Ajout de l'auteur dans le Set (ignoré automatiquement s'il existe déjà)
        auteurs.add(livre.getAuteur());
        
        /**
         * Si le genre n'existe pas encore dans la Map, on crée une nouvelle liste vide,
         * puis on y ajoute le livre
        */ 
        livresParGenre
            .computeIfAbsent(livre.getGenre(), k -> new ArrayList<>())
            .add(livre);
    }
    
    // Affiche tous les livres de la bibliothèque
    public void afficherTousLesLivres() {
        System.out.println("=== Tous les livres ===");
        
        // Parcours avec une référence de méthode (équivalent à une boucle for-each)
        livres.forEach(System.out::println);
    }
    
    
    // Affiche les auteurs uniques et leur nombre total
    public void afficherAuteursUniques() {
        System.out.println("\n=== Auteurs uniques ===");
        auteurs.forEach(System.out::println);
        System.out.println("Total : " + auteurs.size() + " auteur(s)");
    }
    
    // Affiche les livres d'un genre précis passé en paramètre
    public void afficherLivresParGenre(String genre) {
        System.out.println("\n=== Livres du genre : " + genre + " ===");
        
        // getOrDefault() retourne une liste vide si le genre est introuvable dans la Map
        List<Livre> resultats = livresParGenre.getOrDefault(genre, Collections.emptyList());
        
        if (resultats.isEmpty()) {
            System.out.println("Aucun livre trouvé pour ce genre.");
        } else {
            resultats.forEach(System.out::println);
        }
    }
    
    // Détermine et affiche le genre ayant le plus grand nombre de livres
    public void afficherGenreLePlusRepresente() {
        System.out.println("\n=== Genre le plus represente ===");
        
        livresParGenre.entrySet().stream()
                
             // Recherche l'entrée dont la liste de livres est la plus longue
            .max(Comparator.comparingInt(e -> e.getValue().size()))
                
             // Si un résultat existe, on l'affiche (ifPresent protège contre une Map vide)
            .ifPresent(e -> System.out.println(e.getKey() + " (" + e.getValue().size() + " livre(s))"));
        
    }
}