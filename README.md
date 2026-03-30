### Rapport de TP Clean Code.

1\. Les obstacles à la testabilité ?
--------------------------------------------------

Plusieurs éléments rendaient le code difficile à tester :

### Effets de bord (System.out.println)

La méthode affichait directement du texte dans la console, ce qui :

*   mélangeait logique métier et affichage,
    
*   compliquait les tests unitaires,
    
*   empêchait la vérification simple des résultats.
    

### Méthode multi-responsabilités

La méthode faisait :

*   validation des entrées,
    
*   calcul IMC,
    
*   classification,
    
*   affichage.
    

 Cela rendait les tests ciblés difficiles.

### Gestion d’erreur peu claire

Retourner la chaîne "Erreur" ne permettait pas de distinguer clairement une erreur métier d’un résultat valide.

2\. 2 principes du Clean Code appliqués
---------------------------------------------

### Principe de responsabilité unique

Chaque méthode a désormais un rôle précis :

*   validateInputs() → validation
    
*   calculateImc() → calcul
    
*   classifyImc() → classification
    

 Le code est plus clair et modulaire.

### Séparation des responsabilités

La logique métier est séparée de l’affichage.

 La classe calcule uniquement le résultat sans interaction avec la console.

3\. Pourquoi ce nouveau code est-il plus maintenable ?
------------------------------------------------------

Le code refactorisé est plus maintenable car :

### Lisibilité améliorée

Des méthodes courtes et des noms explicites facilitent la compréhension.

### Modularité

Chaque étape du calcul est isolée → modification plus facile.

### Testabilité accrue

Les méthodes peuvent être testées individuellement.

### Réduction des effets de bord

La suppression des impressions console rend le code plus prévisible.

### Évolutivité

Si les seuils IMC changent ou si une nouvelle catégorie est ajoutée, seule la méthode classifyImc() doit être modifiée.