package de.derfrzocker.advent.of.code;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

public class Part1 {

    private static final File DATA = new File("data.txt");
    private static final File EXAMPLE = new File("example.txt");

    public static void main(String[] args) throws IOException {
        List<String> lines = Files.readAllLines(DATA.toPath());


        boolean[][] map = new boolean[lines.size()][lines.getFirst().length()];
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            for (int j = 0; j < line.length(); j++) {
                map[i][j] = line.charAt(j) == '#';
            }
        }

        int result = 0;
        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[i].length; j++) {
                if (!map[i][j]) {
                    continue;
                }

                for (int k = j + 1; k < map[i].length; k++) {
                    if (!map[i][k]) {
                        continue;
                    }

                    int distance = k - j;
                    if (i + distance >= map.length) {
                        continue;
                    }
                    if (!map[i + distance][j]) {
                        continue;
                    }
                    if (!map[i + distance][k]) {
                        continue;
                    }

                    result++;
                }
            }
        }

        System.out.println(result);
    }
}
