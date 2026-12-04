package de.derfrzocker.advent.of.code;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

public class Part2 {

    private static final File DATA = new File("data.txt");
    private static final File EXAMPLE = new File("example.txt");

    public static void main(String[] args) throws IOException {
        List<String> lines = Files.readAllLines(DATA.toPath());

        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            builder.append(line);
        }

        String input = builder.toString();
        dance:
        for (int i = 1; i <= input.length(); i++) {
            char[] chars = new char[input.length()];
            for (int j = i; j < input.length(); j++) {
                int position = j % i;

                char base = input.charAt(position);
                char toCheck = input.charAt(j);

                if (toCheck == '?') {
                    continue;
                }
                if (base == '?') {
                    char value = chars[position];
                    if (value == '\0') {
                        chars[position] = toCheck;
                        continue;
                    } else {
                        if (value != toCheck) {
                            continue dance;
                        } else {
                            continue;
                        }
                    }
                }

                if (base != toCheck) {
                    continue dance;
                }
            }

            System.out.println(i);
            return;
        }
    }
}
