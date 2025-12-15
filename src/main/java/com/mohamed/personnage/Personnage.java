package com.mohamed.personnage;

public class Personnage {
    // Tableau des orientations
    private String[] orientations = {"NORD",
            "EST",
            "SUD",
            "OUEST"};


        public String tourner(int fois) {
            // Refactoring : une seule règle pour tous les 4 cas
            int index = fois % orientations.length;
            return orientations[index];
        }

}
