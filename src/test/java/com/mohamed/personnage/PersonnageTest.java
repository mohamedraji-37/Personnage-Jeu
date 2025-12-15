package com.mohamed.personnage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class PersonnageTest {
    @Test
    public void Should_return_EST_when_turning_1_time_from_NORTH() {
        // GIVEN : personnage orienté initialement vers le NORD
        Personnage personnage = new Personnage();

        // WHEN
        String orientation = personnage.tourner(1);

        // THEN
        assertEquals("EST", orientation);
    }
    @Test
    public void Should_return_SUD_when_turning_2_times_from_NORTH() {
        // GIVEN : personnage orienté initialement vers le NORD
        Personnage personnage = new Personnage();

        // WHEN : deux quarts de tour
        String orientation = personnage.tourner(2);

        // THEN
        assertEquals("SUD", orientation);
    }
    @Test
    public void Should_return_OUEST_when_turning_3_times_from_NORTH() {
        // GIVEN : personnage orienté initialement vers le NORD
        Personnage personnage = new Personnage();

        // WHEN : trois quarts de tour
        String orientation = personnage.tourner(3);

        // THEN : orientation = OUEST
        assertEquals("OUEST", orientation);
    }
    @Test
    public void Should_return_NORD_when_turning_4_times_from_NORTH() {
        // GIVEN : personnage orienté initialement vers le NORD
        Personnage personnage = new Personnage();

        // WHEN : quatre quarts de tour
        String orientation = personnage.tourner(4);

        // THEN : orientation = NORD
        assertEquals("NORD", orientation);
    }
    @Test
    public void Should_return_SUD_when_turning_1_from_EST() {
        // GIVEN : personnage initialisé à EST
        Personnage personnage = new Personnage("EST"); // constructeur avec orientation de départ

        // WHEN : un quart de tour
        String orientation = personnage.tourner(1);

        // THEN : orientation = SUD
        assertEquals("SUD", orientation);
    }
    @ParameterizedTest
    @CsvSource({
            "NORD, EST",
            "EST, SUD",
            "SUD, OUEST",
            "OUEST, NORD"
    })
    public void testTourner1FromAnyOrientation(String start, String expected) {
        // GIVEN : personnage initialisé à une orientation de départ
        Personnage personnage = new Personnage(start);

        // WHEN : on tourne d’un quart de tour
        String result = personnage.tourner(1);

        // THEN : on vérifie la nouvelle orientation
        assertEquals(expected, result);
    }



}