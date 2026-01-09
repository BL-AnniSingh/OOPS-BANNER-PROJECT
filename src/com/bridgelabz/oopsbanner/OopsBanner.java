package com.bridgelabz.oopsbanner;

public class OopsBanner {

    public static void main(String[] args) {
        CharacterPattern oPattern = new CharacterPattern(new String[]{
                "   ***    ",
                " **   **  ",
                "**     ** ",
                "**     ** ",
                "**     ** ",
                " **   **  ",
                "   ***    "
        });

        CharacterPattern pPattern = new CharacterPattern(new String[]{
                "******   ",
                "**    ** ",
                "**    ** ",
                "******   ",
                "**       ",
                "**       ",
                "**       "
        });

        CharacterPattern sPattern = new CharacterPattern(new String[]{
                " *****   ",
                "**       ",
                "**       ",
                " *****   ",
                "      ** ",
                "      ** ",
                " *****   "
        });

        CharacterPattern[] word = {oPattern, oPattern, pPattern, sPattern};


        for (int i = 0; i < 7; i++) {
            for (CharacterPattern pattern : word) {
                System.out.print(pattern.getLine(i) + "  ");
            }
            System.out.println();
        }
    }


    static class CharacterPattern {
        private final String[] pattern;

        public CharacterPattern(String[] pattern) {
            this.pattern = pattern;
        }

        public String getLine(int index) {
            return pattern[index];
        }
    }
}
