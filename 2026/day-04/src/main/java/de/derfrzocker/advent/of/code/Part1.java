package de.derfrzocker.advent.of.code;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Part1 {

    private static final File DATA = new File("data.txt");
    private static final File EXAMPLE = new File("example.txt");

    public static void main(String[] args) throws IOException {
        List<String> lines = Files.readAllLines(DATA.toPath());

        int result = 0;
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);

            Set<Character> characters = new HashSet<>();
            for (char c : line.toCharArray()) {
                if (c != '?') {
                    characters.add(c);
                }
            }

            if (characters.isEmpty()) {
                result++;
                continue;
            }

            result += findShortest(line, new ArrayList<>(characters));
        }

        System.out.println(result);
    }

    private static int findShortest(String input, List<Character> characters) {
        if (!input.contains("?")) {
            for (int i = 0; i < input.length(); i++) {
                String sub =
                        input.substring(0, i + 1).repeat((input.length() / (i + 1)) + 1).substring(0, input.length());

                if (input.equals(sub)) {
                    return i + 1;
                }
            }
        }

        int shortest = Integer.MAX_VALUE;
        for (Character ch : characters) {
            String newInput = input.replaceFirst("\\?", String.valueOf(ch));
            int newShortest = findShortest(newInput, characters);
            if (newShortest == characters.size()) {
                return characters.size();
            }
            if (newShortest < shortest) {
                shortest = newShortest;
            }
        }

        return shortest;
    }
}
