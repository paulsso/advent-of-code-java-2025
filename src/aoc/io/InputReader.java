package aoc.io;

import java.io.IOException;
import java.lang.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

/**
 * Reads a text file into a list of strings.
 *
 * Both overloads trim each line and skip empty or whitespace-only lines.
 *
 * Usage:
 *   InputReader.InputReader("inputs/day01.txt");
 *       Returns one list element per non-empty line.
 *
 *   InputReader.InputReader("inputs/day01.txt", ",");
 *       Splits each non-empty line at commas and returns all tokens
 *       in one list, preserving their order.
 *
 * Relative paths are resolved from the program's working directory,
 * not from the location of this source file.
 *
 * These methods are static, so no InputReader object is needed.
 */
public class InputReader {

    /**
     * Reads the file and splits each non-empty line using a delimiter.
     *
     * The delimiter is a regular expression, not necessarily literal text.
     * Examples of Java string arguments:
     *   ","      matches a comma
     *   "\\s+"   matches one or more whitespace characters
     *   "\\|"    matches a literal pipe character
     *
     * Line boundaries are not preserved in the returned list.
     * Individual tokens are not trimmed after splitting.
     * Trailing empty tokens are discarded by String.split().
     *
     * @param filePath path to the input file
     * @param delim regular expression used to separate tokens
     * @return tokens collected from all non-empty lines;
     *         may be empty or incomplete if an I/O error occurs
     */
    public static ArrayList<String> InputReader(String filePath, String delim) {
        return multiLineReaderWithDelimeter(filePath, delim);
    }

    /**
     * Reads the file without splitting its lines into tokens.
     *
     * @param filePath path to the input file
     * @return trimmed, non-empty lines in their original order;
     *         may be empty or incomplete if an I/O error occurs
     */
    public static ArrayList<String> InputReader(String filePath) {
        return multiLineReader(filePath);
    }

    private static ArrayList<String> multiLineReaderWithDelimeter(
            String filePath, String delim) {

        ArrayList<String> output = new ArrayList<String>();
        String[] input = new String[0];

        // Try-with-resources closes the reader automatically,
        // including when an exception occurs inside the try block.
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;

            // readLine() returns null when the end of the file is reached.
            while ((line = reader.readLine()) != null) {
                // Do not add blank lines to the result.
                if (line.isEmpty()) {
                    continue;
                }

                // Split this line using the supplied regular expression.
                input = (line.split(delim));

                // Append every token to the same list.
                // Tokens from different lines are therefore flattened together.
                for (String s : input) { output.add(s.trim()); }
            }
        } catch (IOException e) {
            // Report the error, then return whatever was collected so far.
            System.err.println("File read error: " + e.getMessage());
        } catch (NumberFormatException e) {
            // Currently unnecessary: this method does not parse any numbers.
            System.err.println("Failed to parse step count: " + e.getMessage());
        }

        return output;
    }

    private static ArrayList<String> multiLineReader(String filePath) {
        ArrayList<String> output = new ArrayList<String>();

        // Close the reader automatically when leaving this try block.
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;

            while ((line = reader.readLine()) != null) {
                line = line.trim();

                if (line.isEmpty()) {
                    continue;
                }

                // Keep the entire trimmed line as one list element.
                output.add(line);
            }
        } catch (IOException e) {
            // An empty result does not necessarily mean the file was empty:
            // opening or reading the file might have failed.
            System.err.println("File read error: " + e.getMessage());
        } catch (NumberFormatException e) {
            // Currently unnecessary: this method does not parse any numbers.
            System.err.println("Failed to parse step count: " + e.getMessage());
        }

        return output;
    }
}