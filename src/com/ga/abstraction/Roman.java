package com.ga.abstraction;

public class Roman {
    public static String intToRoman(int value) {
        // Arrays for Roman numeral symbols and their values
        int[] values = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        String[] symbols = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};

        StringBuilder result = new StringBuilder();

        // Loop through each value
        for (int i = 0; i < values.length; i++) {
            // While value is greater than or equal to current roman value
            while (value >= values[i]) {
                result.append(symbols[i]);
                value -= values[i];
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println(intToRoman(3));
        System.out.println(intToRoman(4));
        System.out.println(intToRoman(9));
        System.out.println(intToRoman(58));
        System.out.println(intToRoman(1994));
    }
}
