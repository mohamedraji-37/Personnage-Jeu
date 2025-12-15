package com.mohamed.personnage;

public class Personnage {

    private String[] orientations = {"NORD", "EST", "SUD", "OUEST"};
    private int orientationActuelle;

    // Constructeur par défaut : NORD
    public Personnage() {
        this.orientationActuelle = 0;
    }

    // Constructeur pour orientation initiale personnalisée
    public Personnage(String orientationInitiale) {
        // Trouver l’index correspondant dans le tableau
        for (int i = 0; i < orientations.length; i++) {
            if (orientations[i].equals(orientationInitiale)) {
                this.orientationActuelle = i;
                break;
            }
        }
    }

    public String tourner(int fois) {
        orientationActuelle = (orientationActuelle + fois) % orientations.length;
        return orientations[orientationActuelle];
    }
}
