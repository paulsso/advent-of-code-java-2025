package aoc.solvers;

import aoc.io.InputReader;

import java.util.List;

public final class DayTwo {
    static final String FILE_PATH = "src/aoc/solvers/real_input_do_not_commit/day2.txt";

    private DayTwo() {
    }

    public static void solve() {
        List<String> ranges = InputReader.readTokens(FILE_PATH, ",");
        System.out.println("Day 2, part 1: " + partOne(ranges));
        System.out.println("Day 2, part 2: " + partTwo(ranges));
    }

    /** Parses "11-22" into {11, 22}. */
    private static long[] extractSpan(String range) {
        String[] parts = range.split("-");
        return new long[] { Long.parseLong(parts[0]), Long.parseLong(parts[1]) };
    }

    private static int digitCount(long number) {
        return Long.toString(number).length();
    }

    /** 10^exponent using exact integer math (Math.pow returns a double). */
    private static long powerOfTen(int exponent) {
        long result = 1;
        for (int i = 0; i < exponent; i++) {
            result *= 10;
        }
        return result;
    }

    /**
     * Builds the number that, multiplied by a pattern of length p, repeats
     * that pattern to fill l digits.
     * Example: l = 6, p = 2 -> 10101, since 12 * 10101 = 121212.
     */
    private static long calculateMask(int l, int p) {
        long output = 0;
        for (int n = 1; n <= l / p; n++) {
            output += powerOfTen(l - n * p);
        }
        return output;
    }

    /** True if the number is some digit pattern repeated at least twice. */
    private static boolean patternFinder(long number) {
        int numberLength = digitCount(number);
        int i = (numberLength % 2 == 0) ? 2 : 3;

        while (i <= numberLength) {
            int patternLength = numberLength / i;
            if (patternLength > 0 && numberLength % patternLength == 0) {
                long patternMask = calculateMask(numberLength, patternLength);
                if (number % patternMask == 0) {
                    return true;
                }
            }
            i += 1;
        }

        return false;
    }

    /** Sums numbers made of a digit pattern repeated exactly twice. */
    static long partOne(List<String> ranges) {
        long answer = 0;
        for (String range : ranges) {
            long[] span = extractSpan(range);
            for (long n = span[0]; n <= span[1]; n++) {
                int numberLength = digitCount(n);
                // "1212" is 12 * 101: a doubled pattern is divisible by 10^(len/2) + 1.
                if (numberLength % 2 == 0 && n % (powerOfTen(numberLength / 2) + 1) == 0) {
                    answer += n;
                }
            }
        }
        return answer;
    }

    /** Sums numbers made of a digit pattern repeated two or more times. */
    static long partTwo(List<String> ranges) {
        long answer = 0;
        for (String range : ranges) {
            long[] span = extractSpan(range);
            for (long n = span[0]; n <= span[1]; n++) {
                if (patternFinder(n)) {
                    answer += n;
                }
            }
        }
        return answer;
    }
}
