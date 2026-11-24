package edu.csusm;

import org.apache.commons.lang3.StringUtils;

public class ScoreFormatter {
    public static String format(int score) {
        return "Total Score: " + StringUtils.leftPad(String.valueOf(score), 4, '0');
    }
}
