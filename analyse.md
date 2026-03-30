1) Noms non significatifs:
    - Le nom de la méthode calculer.
    - Une catégorie est retourné n'est pas claire.

2) La methode calculer :
    - valide les entrées,
    - calcule l’IMC,
    - détermine la catégorie,
    - affiche le résultat,
    - retourne une valeur.

3) Effets de bord:
    - rend le code difficile à tester

4) Duplication logique:
    - répète une condition inutile:
        else if (imc >= 18.5 && imc < 25)
        else if (imc >= 25 && imc < 30)

5) Gestion d’erreurs opaque:
    - retourner "Erreur" n’est pas explicite