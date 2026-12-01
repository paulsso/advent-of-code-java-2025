package aoc.collections;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class ToList {

    // Utility class: no instances needed.
    private ToList() {
    }

    /**
     * Converts a nonnegative integer into its decimal digits.
     * Example: 102 -> [1, 0, 2]
     *
     * @throws IllegalArgumentException if value is negative
     */
    public static List<Integer> toIntegerList(int value) {
        if (value < 0) {
            throw new IllegalArgumentException(
                    "Cannot convert a negative integer into a list of digits"
            );
        }

        return toIntegerList(Integer.toString(value));
    }

    /**
     * Converts a string of ASCII digits into integers.
     * Example: "102" -> [1, 0, 2]
     *
     * @throws NullPointerException if value is null
     * @throws IllegalArgumentException if value contains a nondigit
     */
    public static List<Integer> toIntegerList(String value) {
        Objects.requireNonNull(value, "value must not be null");

        List<Integer> result = new ArrayList<>(value.length());

        for (int i = 0; i < value.length(); i++) {
            char character = value.charAt(i);

            if (character < '0' || character > '9') {
                throw new IllegalArgumentException(
                        "Expected a digit at index " + i
                                + ", but found '" + character + "'"
                );
            }

            result.add(character - '0');
        }

        return result;
    }

    /**
     * Converts an integer's decimal representation into characters.
     * Example: -102 -> ['-', '1', '0', '2']
     */
    public static List<Character> toCharacterList(int value) {
        return toCharacterList(Integer.toString(value));
    }

    /**
     * Converts a string into a list of Java char values.
     * Example: "abc" -> ['a', 'b', 'c']
     *
     * @throws NullPointerException if value is null
     */
    public static List<Character> toCharacterList(String value) {
        Objects.requireNonNull(value, "value must not be null");

        List<Character> result = new ArrayList<>(value.length());

        for (int i = 0; i < value.length(); i++) {
            result.add(value.charAt(i));
        }

        return result;
    }
}