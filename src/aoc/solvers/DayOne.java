package aoc.solvers;

import aoc.collections.BidirectionalArrayList;
import aoc.collections.BidirectionalIterator;
import aoc.io.InputReader;

import java.util.List;

public final class DayOne {
    static final String FILE_PATH = "src/aoc/solvers/real_input_do_not_commit/day1.txt";
    static final int DIAL_SIZE = 100;
    static final int DIAL_START = 50;

    private DayOne() {
    }

    public static void solve() {
        List<String> lines = InputReader.readLines(FILE_PATH);
        System.out.println("Day 1, part 1: " + partOne(lines));
        System.out.println("Day 1, part 2: " + partTwo(lines));
    }

    /** A fresh dial positioned at DIAL_START, so each part starts from the same state. */
    private static BidirectionalIterator<Integer> newDial() {
        BidirectionalArrayList<Integer> numbers = new BidirectionalArrayList<>();
        for (int i = 0; i < DIAL_SIZE; i++) {
            numbers.add(i);
        }
        return numbers.bidirectionalIterator(DIAL_START);
    }

    /** Moves the dial one click in the given direction and returns the new position. */
    private static int click(BidirectionalIterator<Integer> dial, char direction) {
        return switch (direction) {
            case 'L' -> dial.previous();
            case 'R' -> dial.next();
            default -> throw new IllegalArgumentException("Unknown direction: " + direction);
        };
    }

    /** Counts how many rotations end with the dial on 0. */
    static long partOne(List<String> lines) {
        BidirectionalIterator<Integer> dial = newDial();
        long answer = 0;
        int position = DIAL_START;

        for (String line : lines) {
            // Extract direction char and parse substring step count
            char direction = line.charAt(0);
            int steps = Integer.parseInt(line.substring(1).trim());
            for (int j = 0; j < steps; j++) {
                position = click(dial, direction);
            }
            if (position == 0) {
                answer++;
            }
        }

        return answer;
    }

    /** Counts every click that lands on 0, including mid-rotation. */
    static long partTwo(List<String> lines) {
        BidirectionalIterator<Integer> dial = newDial();
        long answer = 0;

        for (String line : lines) {
            char direction = line.charAt(0);
            int steps = Integer.parseInt(line.substring(1).trim());
            for (int j = 0; j < steps; j++) {
                if (click(dial, direction) == 0) {
                    answer++;
                }
            }
        }

        return answer;
    }
}
