package com.mohamed.personnage;
import org.junit.jupiter.api.Test;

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


}