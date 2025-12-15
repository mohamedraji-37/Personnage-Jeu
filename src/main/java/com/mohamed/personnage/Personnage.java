package com.mohamed.personnage;

public class Personnage {
    // Tableau des orientations
    private String[] orientations = {"NORD",
            "EST",
            "SUD",
            "OUEST"};

    public String tourner(int fois) {
        if (fois == 1) {
            return orientations[1]; // EST
        }
        if (fois == 2) {
            return orientations[2]; // SUD
        }
        if (fois == 3) {
            return orientations[3]; // OUEST
        }
        if (fois == 4) {
            return orientations[0]; // NORD
        }
        return orientations[0]; // NORD par défaut
    }

}
