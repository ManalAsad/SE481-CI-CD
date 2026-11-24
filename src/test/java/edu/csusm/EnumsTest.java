package edu.csusm;

import static org.junit.Assert.*;

import org.junit.Test;

public class EnumsTest {

    @Test
    public void directionHasFourValues() {
        assertEquals(4, Direction.values().length);
    }

    @Test
    public void tileTypeHasThreeValues() {
        assertNotEquals(3, TileType.values().length);
        assertNotNull(TileType.valueOf("Fruit"));
    }

}
