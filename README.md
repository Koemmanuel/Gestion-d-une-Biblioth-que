Travaux Pratiques — Java

========Gestion d'une bibliothèque=======

==Contexte==

L'objectif de ce TP est de concevoir un petit système de gestion de bibliothèque en Java. Ce
système doit permettre d'ajouter des livres, de les organiser et d'afficher des informations
pertinentes. Vous mettrez en pratique les trois grandes interfaces de l'API Collections : List,
Set et Map.

==Modèle de données==

Un Livre est caractérisé par les informations suivantes :
• Un titre (String)
• Un auteur (String)
• Une année de publication (int)
• Un genre (String) — ex : Roman, Science-fiction, Histoire…

Ce que le programme doit faire:
Votre programme devra accomplir les tâches suivantes :

1. Stocker une liste de livres dans une ArrayList, en conservant leur ordre d'ajout.
2. Éviter les doublons d'auteurs en conservant les auteurs distincts dans un HashSet.
3. Regrouper les livres par genre dans une HashMap<String, List<Livre>>.

Le programme devra également être capable d'afficher :

• Tous les livres disponibles dans la bibliothèque
• La liste des auteurs uniques (sans doublon)
• Les livres appartenant à un genre donné (ex : Roman)
• Le genre le plus représenté dans la bibliothèque

==Contraintes==

• Créer une classe Livre avec un constructeur, les getters appropriés et une redéfinition
de toString().
• Créer une classe Bibliotheque contenant toute la logique métier.
• La classe Main ou Gestion_Bibliotheque doit alimenter la bibliothèque avec au 
moins 6 livres aux genres etauteurs variés, et appeler chaque fonctionnalité.
