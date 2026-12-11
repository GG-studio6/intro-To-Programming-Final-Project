package org.example;

import java.util.Locale;

/**
 * Author: Geewant Khanal
 * Student Id: 2676028
 */

public class Util {

    /**
     * This is a method that converts a string to Title Case.
     *  (first letter of each word is in uppercase and the
     * remaining letters in each word is in lowercase).
     */
    public static String toTitleCase(String str) {
      String[] words = str.split(" ");
      for (int i = 0; i < words.length; i++) {
          if (!words[i].isEmpty()) {
              words[i] = words[i].substring(0, 1).toUpperCase() + words[i].substring(0,1).toUpperCase()
              + words[i].substring(1).toLowerCase(Locale.ROOT);
          }
      }
      return String.join(" ", words);
    }
}
