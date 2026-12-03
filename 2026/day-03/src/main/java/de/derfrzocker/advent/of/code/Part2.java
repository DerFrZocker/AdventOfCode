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

        boolean[][] map = new boolean[lines.size()][lines.getFirst().length()];
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            for (int j = 0; j < line.length(); j++) {
                map[i][j] = line.charAt(j) == '#';
            }
        }

        int xLength = map.length;
        int yLength = map[0].length;
        int result = 0;
        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[i].length; j++) {
                if (!map[i][j]) {
                    continue;
                }

                for (int h = 1; h < (xLength - i); h++) {
                    for (int l = 0; l < (yLength - j); l++) {
                        int x0 = i;
                        int y0 = j;

                        if (x0 + h >= xLength) {
                            continue;
                        }
                        if (y0 + l >= yLength) {
                            continue;
                        }
                        if (x0 - l >= xLength || x0 - l < 0) {
                            continue;
                        }
                        if (y0 + h >= yLength) {
                            continue;
                        }
                        if (x0 + h - l >= xLength || x0 + h - l < 0) {
                            continue;
                        }
                        if (y0 + l + h >= yLength) {
                            continue;
                        }

                        if (!map[x0 + h][y0 + l]) {
                            continue;
                        }
                        if (!map[x0 - l][y0 + h]) {
                            continue;
                        }
                        if (!map[x0 + h - l][y0 + l + h]) {
                            continue;
                        }

                        result++;
                    }
                }
            }
        }

        System.out.println(result);
    }
}
