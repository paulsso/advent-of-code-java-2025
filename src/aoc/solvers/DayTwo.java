package aoc.solvers;

import aoc.io.InputReader;
import jdk.jshell.spi.ExecutionControl;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

public class DayTwo {
    static String filePath = "C:\\Users\\ccu395\\IdeaProjects\\HelloWorld\\src\\aoc\\solvers\\day_two_input.txt";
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
    static private Integer digitCounter(Long number) {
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
    static private ArrayList<String> listifyNumber(Long number) {
        ArrayList<String> output = new ArrayList<String>();
        Integer numberLength = digitCounter(number);

        return output;
    }
    static private boolean patternFinder(Long number) {
        Integer numberLength = digitCounter(number);
        Integer longestPossiblePattern = ( numberLength % 2 == 0 ? numberLength/2 : numberLength);
        if (longestPossiblePattern == numberLength) {
            // odd length patterns
            int i = longestPossiblePattern;
            while (i > 0) {
                i -= 2;
            }
        } else {
            // even length patterns
            int i = longestPossiblePattern;

            while (i > 1) {
                // Look up exponent series:
                // test pattern length: p
                // number of digits in test ID: l
                // for digits with l: even, l/p is also necessarily even;
                // we dont need to see if a number with 10 digits have
                // repeating patters with length 3
                // Sum from n=1->(l/p) 10^(l-p*n)

                i = longestPossiblePattern / 2;
            }
        }
        return false;
    }
    static private void problemOne() {
        Long answer = 0L;
        while (puzzleIterator.hasNext()) {
            String line = puzzleIterator.next();
            Long[] span = extractSpan(line);
            Integer numberLength = 0;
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
            Integer numberLength = 0;
            for (Long l=span[0]; l<=span[1]; l++) {
                if ( patternFinder(l) ) { answer += l; }
            }
        }
        System.out.println("Answer problem 2: " + answer);
    }
}
