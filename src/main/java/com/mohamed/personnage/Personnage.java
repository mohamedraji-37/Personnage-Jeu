package com.mohamed.personnage;

public class Personnage {
    // Tableau des orientations
    private String[] orientations = {"NORD",
            "EST",
            "SUD",
            "OUEST"};

    public String tourner(int fois) {
       if(fois==1)
           return orientations[1];
        return orientations[0]; // NORD (par défaut)
    }

}
