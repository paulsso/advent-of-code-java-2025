package aoc.solvers;

import aoc.collections.ToList;
import aoc.io.InputReader;

import java.util.ArrayList;
import java.util.Iterator;

public final class DayThree {
    static String filePath = "/home/oskar/Projects/java/advent-of-code-java-2025/src/aoc/solvers/real_input_do_not_commit/day3.txt";
    static ArrayList<String> puzzleInput = InputReader.InputReader(filePath, "\\n");
    static Iterator<String> puzzleIterator = puzzleInput.iterator();


    static public void Solve() {
        problemOne();
        puzzleIterator = puzzleInput.iterator();
        // problemTwo();
    }
    static private ArrayList<Integer> toList(Integer input) {
        return new ArrayList<>(ToList.toIntegerList(input));
    }
    static private void print(String str) { System.out.println(str); }

    /**
     * Returns the index of the largest digit in digits[from, to).
     * On ties the first (leftmost) index wins, which leaves the most
     * digits to the right for the next pick.
     */
    static private int indexOfMax(java.util.List<Integer> digits, int from, int to) {
        int best = from;
        for (int i = from + 1; i < to; i++) {
            if (digits.get(i) > digits.get(best)) {
                best = i;
            }
        }
        return best;
    }

    static private void problemOne() {
        long answer = 0L;
        while (puzzleIterator.hasNext()) {
            // The lines are too long to fit in an int, so use the String overload.
            java.util.List<Integer> digits = ToList.toIntegerList(puzzleIterator.next());

            // The tens digit can't be the last digit: something has to come after it.
            int first = indexOfMax(digits, 0, digits.size() - 1);
            // The ones digit is the largest digit to the right of the tens digit.
            int second = indexOfMax(digits, first + 1, digits.size());

            answer += digits.get(first) * 10 + digits.get(second);
        }
        print("Answer problem 1: " + answer);
    }
    static private void problemTwo() {}
}