package L4;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Input {
    private final Scanner scanner;

    public Input(Scanner scanner) {
        if (scanner == null) throw new IllegalArgumentException("Ввод не может быть пустым");
        this.scanner = scanner;
    }

    public int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Ошибка: введите целое число.");
                scanner.nextLine();
            }
        }
    }

    public int readPositiveInt(String prompt) {
        while (true) {
            int value = readInt(prompt);
            if (value > 0) return value;
            System.out.println("Ошибка: число должно быть положительным.");
        }
    }

    public int readNonNegativeInt(String prompt) {
        while (true) {
            int value = readInt(prompt);
            if (value >= 0) return value;
            System.out.println("Ошибка: число должно быть неотрицательным.");
        }
    }

    public int readIntInRange(String prompt, int min, int max) {
        if (min > max) throw new IllegalArgumentException("min > max");
        while (true) {
            int value = readInt(prompt);
            if (value >= min && value <= max) return value;
            System.out.println("Ошибка: число должно быть в диапазоне [" + min + ", " + max + "].");
        }
    }

    public String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    public String readNonEmptyString(String prompt) {
        while (true) {
            String line = readString(prompt);
            if (!line.isEmpty()) return line;
            System.out.println("Ошибка: строка не может быть пустой.");
        }
    }

    public double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = scanner.nextDouble();
                scanner.nextLine();
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Ошибка: введите число.");
                scanner.nextLine();
            }
        }
    }

    public static <T> T requireNonNull(T value, String name) {
        if (value == null) throw new IllegalArgumentException(name + " не может быть пустым");
        return value;
    }
}