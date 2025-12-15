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
        if (fois == 2)
            return orientations[2]; // SUD
        if (fois == 3)
            return orientations[3]; // OUEST
           return orientations[0]; // NORD (par défaut)
    }

}
