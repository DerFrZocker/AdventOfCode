package de.derfrzocker.advent.of.code;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Part2 {

    private static final File DATA = new File("data.txt");
    private static final File EXAMPLE = new File("example.txt");

    public static void main(String[] args) throws IOException {
        List<String> lines = Files.readAllLines(DATA.toPath());

        Map<String, Integer> amounts = new HashMap<>();

        for (String line : lines) {
            amounts.compute(line, (key, value) -> value == null ? 1 : value + 1);
        }

        long result = 1;
        for (int i = 0; i < 3; i++) {
            String minId = null;
            int min = Integer.MAX_VALUE;

            for (Map.Entry<String, Integer> values : amounts.entrySet()) {
                if (values.getValue() < min) {
                    min = values.getValue();
                    minId = values.getKey();
                }
            }

            result *= Long.parseLong(minId);
            amounts.remove(minId);
        }

        System.out.println(result);
    }
}
