package edu.csusm;

import org.junit.Test;
import static org.junit.Assert.*;

public class ScoreFormatterTest {

    @Test
    public void padsScoreWithZeros() {
        assertEquals("Total Score: 0042", ScoreFormatter.format(42));
    }
}