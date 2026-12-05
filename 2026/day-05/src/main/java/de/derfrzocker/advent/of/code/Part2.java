package de.derfrzocker.advent.of.code;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Part2 {

    private static final File DATA = new File("data.txt");
    private static final File EXAMPLE = new File("example.txt");

    public static void main(String[] args) throws IOException {
        List<String> lines = Files.readAllLines(DATA.toPath());

        List<Instruction> instructions = new ArrayList<>();
        String[] split = lines.getFirst().split(" ");
        for (String instruction : split) {
            instruction = instruction.substring(1, instruction.length() - 1);
            if (instruction.contains("->")) {
                instructions.add(new Replace(instruction.charAt(0), instruction.charAt(3)));
                continue;
            }
            if (instruction.startsWith("*")) {
                instructions.add(new Multiply(Integer.parseInt(instruction.substring(1))));
                continue;
            }
            if (instruction.startsWith("/")) {
                instructions.add(new Divide(Integer.parseInt(instruction.substring(1))));
                continue;
            }
            if (instruction.equals("oct")) {
                instructions.add(new Octal());
                continue;
            }
            if (instruction.equals("bksp")) {
                instructions.add(new Backspace());
                continue;
            }

            instructions.add(new Append(Integer.parseInt(instruction)));
        }

        Set<Integer> values = new HashSet<>();
        values.add(0);
        while (true) {
            Set<Integer> newValues = new HashSet<>();
            for (Instruction instruction : instructions) {
                for (Integer value : values) {
                    int newValue = instruction.run(value);

                    if (newValue > 9999) {
                        continue;
                    }

                    newValues.add(newValue);
                }
            }
            if (newValues.isEmpty()) {
                break;
            }

            int size = values.size();
            values.addAll(newValues);

            if (values.size() == size) {
                break;
            }
        }

        int result = 0;
        for (Integer value : values) {
            result += value;
        }

        System.out.println(result);
    }

    private interface Instruction {

        int run(int value);
    }

    private record Append(int value) implements Instruction {

        @Override
        public int run(int value) {
            return (value * 10) + this.value;
        }
    }

    private record Multiply(int value) implements Instruction {

        @Override
        public int run(int value) {
            return value * this.value;
        }
    }

    private record Divide(int value) implements Instruction {

        @Override
        public int run(int value) {
            return value / this.value;
        }
    }

    private record Replace(char from, char to) implements Instruction {

        @Override
        public int run(int value) {
            String current = Integer.toString(value);
            current = current.replace(this.from, this.to);
            return Integer.parseInt(current);
        }
    }

    private record Octal() implements Instruction {

        @Override
        public int run(int value) {
            return Integer.parseInt(Integer.toOctalString(value));
        }
    }

    private record Backspace() implements Instruction {

        @Override
        public int run(int value) {
            return value / 10;
        }
    }
}
