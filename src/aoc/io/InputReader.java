package aoc.io;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Reads puzzle input files.
 *
 * Both methods trim each line and skip empty or whitespace-only lines.
 *
 * Usage:
 *   InputReader.readLines("inputs/day01.txt");
 *       Returns one list element per non-empty line.
 *
 *   InputReader.readTokens("inputs/day01.txt", ",");
 *       Splits each non-empty line at commas and returns all tokens
 *       in one list, preserving their order.
 *
 * Relative paths are resolved from the program's working directory
 * (the project root when run from IntelliJ), not from the location
 * of this source file.
 *
 * If the file cannot be read, an UncheckedIOException is thrown.
 * Failing loudly is deliberate: an empty list would silently produce
 * a wrong answer instead.
 *
 * This is a utility class: all methods are static, so no instance is needed.
 */
public final class InputReader {

    private InputReader() {
    }

    /**
     * Reads the file without splitting its lines into tokens.
     *
     * @param filePath path to the input file
     * @return trimmed, non-empty lines in their original order
     * @throws UncheckedIOException if the file cannot be read
     */
    public static List<String> readLines(String filePath) {
        List<String> output = new ArrayList<>();

        for (String line : readAllLines(filePath)) {
            line = line.trim();
            if (!line.isEmpty()) {
                output.add(line);
            }
        }

        return output;
    }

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
     * Each token is trimmed, and empty tokens are skipped.
     *
     * @param filePath path to the input file
     * @param delimiterRegex regular expression used to separate tokens
     * @return tokens collected from all non-empty lines
     * @throws UncheckedIOException if the file cannot be read
     */
    public static List<String> readTokens(String filePath, String delimiterRegex) {
        List<String> output = new ArrayList<>();

        for (String line : readLines(filePath)) {
            for (String token : line.split(delimiterRegex)) {
                token = token.trim();
                if (!token.isEmpty()) {
                    output.add(token);
                }
            }
        }

        return output;
    }

    private static List<String> readAllLines(String filePath) {
        try {
            return Files.readAllLines(Path.of(filePath));
        } catch (IOException e) {
            // Wrap the checked exception so callers don't need throws clauses,
            // but keep the original as the cause for the stack trace.
            throw new UncheckedIOException("Could not read input file: " + filePath, e);
        }
    }
}
