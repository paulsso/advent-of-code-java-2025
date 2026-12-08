package aoc.solvers;

import aoc.collections.ToList;
import aoc.io.InputReader;

import java.util.List;

public final class DayThree {
    static final String FILE_PATH = "src/aoc/solvers/real_input_do_not_commit/day3.txt";

    private DayThree() {
    }

    public static void solve() {
        List<String> lines = InputReader.readLines(FILE_PATH);
        System.out.println("Day 3, part 1: " + partOne(lines));
        System.out.println("Day 3, part 2: " + partTwo(lines));
    }

    /**
     * Returns the index of the largest digit in digits[from, to).
     * On ties the first (leftmost) index wins, which leaves the most
     * digits to the right for the next pick.
     */
    private static int indexOfMax(List<Integer> digits, int from, int to) {
        int best = from;
        for (int i = from + 1; i < to; i++) {
            if (digits.get(i) > digits.get(best)) {
                best = i;
            }
        }
        return best;
    }

    /**
     * Picks `count` digits, keeping their original order, so that together
     * they form the largest possible number.
     *
     * Greedy: for each position, take the largest digit that still leaves
     * enough digits after it to fill the remaining positions.
     */
    private static long largestNumber(List<Integer> digits, int count) {
        long result = 0L;
        int start = 0;
        for (int picked = 0; picked < count; picked++) {
            int remainingAfterThis = count - picked - 1;
            // Stop the search early enough that `remainingAfterThis` digits remain.
            int end = digits.size() - remainingAfterThis;
            int best = indexOfMax(digits, start, end);
            result = result * 10 + digits.get(best);
            start = best + 1;
        }
        return result;
    }

    private static long sumOfLargest(List<String> lines, int count) {
        long answer = 0L;
        for (String line : lines) {
            // The lines are too long to fit in an int, so use the String overload.
            answer += largestNumber(ToList.toIntegerList(line), count);
        }
        return answer;
    }

    static long partOne(List<String> lines) {
        return sumOfLargest(lines, 2);
    }

    static long partTwo(List<String> lines) {
        return sumOfLargest(lines, 12);
    }
}
