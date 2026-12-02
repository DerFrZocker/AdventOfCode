package de.derfrzocker.advent.of.code;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

public class Part2 {

    private static final File DATA = new File("data.txt");
    private static final File EXAMPLE = new File("example.txt");

    private static final String WAYPOINTS_HELPER = "roygbvroygbv";

    public static void main(String[] args) throws IOException {
        List<String> lines = Files.readAllLines(DATA.toPath());

        char current = 'r';
        int distance = 0;

        for (char c : rearrange(lines.getFirst()).toCharArray()) {
            int index = -1;
            for (int i = 0; i < WAYPOINTS_HELPER.length(); i++) {
                if (WAYPOINTS_HELPER.charAt(i) == current) {
                    if (index == -1) {
                        index = i;
                        continue;
                    }
                }
                if (WAYPOINTS_HELPER.charAt(i) == c && index != -1) {
                    distance += (i - index);
                    current = c;
                    break;
                }
            }
        }

        System.out.println(distance);
    }

    private static String rearrange(String input) {
        int r = 0;
        int o = 0;
        int y = 0;
        int g = 0;
        int b = 0;
        int v = 0;

        for (char c : input.toCharArray()) {
            if (c == 'r') {
                r++;
            }
            if (c == 'o') {
                o++;
            }
            if (c == 'y') {
                y++;
            }
            if (c == 'g') {
                g++;
            }
            if (c == 'b') {
                b++;
            }
            if (c == 'v') {
                v++;
            }
        }
        return "r".repeat(r) + "v".repeat(v) + "b".repeat(b) + "g".repeat(g) + "y".repeat(y) + "o".repeat(o);
    }
}
