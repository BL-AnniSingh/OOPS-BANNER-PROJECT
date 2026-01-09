package com.bridgelabz.oopsbanner;

import java.util.HashMap;
import java.util.Map;

public class OopsBanner {

    public static void main(String[] args) {
        Map<Character, String[]> characterMap = createCharacterMap();
        String message = "OOPS";
        displayBanner(message, characterMap);
    }
    private static Map<Character, String[]> createCharacterMap() {
        Map<Character, String[]> charMap = new HashMap<>();

        charMap.put('O', new String[]{
                "   ***    ",
                " **   **  ",
                "**     ** ",
                "**     ** ",
                "**     ** ",
                " **   **  ",
                "   ***    "
        });

        charMap.put('P', new String[]{
                "******   ",
                "**    ** ",
                "**    ** ",
                "******   ",
                "**       ",
                "**       ",
                "**       "
        });

        charMap.put('S', new String[]{
                " *****   ",
                "**       ",
                "**       ",
                " *****   ",
                "      ** ",
                "      ** ",
                " *****   "
        });

        return charMap;
    }
    private static void displayBanner(String message, Map<Character, String[]> charMap) {
        int height = charMap.get(message.charAt(0)).length;

        for (int line = 0; line < height; line++) {
            StringBuilder row = new StringBuilder();

            for (char ch : message.toCharArray()) {
                row.append(charMap.get(ch)[line]).append("  ");
            }
            System.out.println(row);
        }
    }
}
