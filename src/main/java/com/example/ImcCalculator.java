package com.example;

public class ImcCalculator {
    public String computeCategory(double poids, double taille) {
        if (!validateInputs(poids, taille)) {
            return "Erreur";
        }
        double imc = calculateImc(poids, taille);
        return classifyImc(imc);
    }
    boolean validateInputs(double poids, double taille) {
        return poids > 0 && taille > 0;
    }
    String classifyImc(double imc) {
        if (imc < 18.5) {
            return "Insuffisance pondérale";
        } else if (imc < 25) {
            return "Normal";
        } else if (imc < 30) {
            return "Surpoids";
        } else {
            return "Obésité";
        }
    }   
    double calculateImc(double poids, double taille) {
        return poids / (taille * taille);
    }        


}
