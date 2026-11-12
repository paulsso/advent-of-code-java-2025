package aoc.solvers;

import aoc.io.InputReader;
import jdk.jshell.spi.ExecutionControl;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

public class DayTwo {
    static String filePath = "/home/oskar/Projects/java/advent-of-code-java-2025/src/aoc/solvers/day_two_input.txt";
    static ArrayList<String> puzzleInput = InputReader.InputReader(filePath, ",");
    static Iterator<String> puzzleIterator = puzzleInput.iterator();


    static public void DayTwo() {
        // setup();
        problemOne();
        puzzleIterator = puzzleInput.iterator();
        problemTwo();
    }
    static private void setup() throws ExecutionControl.NotImplementedException {
        throw new ExecutionControl.NotImplementedException("Setup method not yet implemented");
    }
    static private Long[] extractSpan(String line) {
        Long[] output = new Long[2];
        String[] output_string = line.split("-");
        output[0] = Long.parseLong(output_string[0]);
        output[1] = Long.parseLong(output_string[1]);
        return output;
    }
    static private int digitCounter(Long number) {
        LinkedList<Long> stack = new LinkedList<Long>();
        ArrayList<Long> output = new ArrayList<Long>();
        while (number > 0) {
            stack.push( number % 10 );
            number = number / 10;
        }
        while (!stack.isEmpty()) {
            output.add(stack.pop());
        }
        return output.size();
    }
    static private double calculateMask(int l, int p) {
        double output = 0;
        double exponent = 0.0;
        for (int n = 1; n <= l/p; n++) {
            exponent = l-n*p;
            output += Math.pow(10, exponent);
        }
        return output;
    }
    static private boolean patternFinder(Long number) {
        int numberLength = digitCounter(number);
        int patternLength = 0;
        int patternMask = 0;
        int i = 0;
        if (numberLength % 2 == 0) {
            i = 2;
        } else {
            i = 3;
        }
        while (i <= numberLength) {
            patternLength = numberLength / i;
            if ( patternLength > 0 ) {
                if (numberLength % patternLength == 0) {
                    patternMask = (int) calculateMask(numberLength, patternLength);
                    if (number % patternMask == 0) {
                        return true;
                    }
                }
            }
            i += 1;
        }

        return false;
    }
    static private void problemOne() {
        Long answer = 0L;
        while (puzzleIterator.hasNext()) {
            String line = puzzleIterator.next();
            Long[] span = extractSpan(line);
            int numberLength = 0;
            for (Long l=span[0]; l<=span[1]; l++) {
                numberLength = digitCounter(l);
                if (numberLength%2 == 0) {
                    if (l % (Math.pow(10, (double) numberLength/2) + 1) == 0) {
                        answer = answer + l;
                    }
                }
            }
        }
        System.out.println("Answer problem 1: " + answer);
    }
    static private void problemTwo() {
        Long answer = 0L;
        while (puzzleIterator.hasNext()) {
            String line = puzzleIterator.next();
            Long[] span = extractSpan(line);
            for (Long l=span[0]; l<=span[1]; l++) {
                if ( patternFinder(l) ) {
                    answer += l;
                }
            }
        }
        System.out.println("Answer problem 2: " + answer);
    }
}
