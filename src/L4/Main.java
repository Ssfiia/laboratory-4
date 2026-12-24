package L4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class Main {
    private static final Scanner SC = new Scanner(System.in);
    private static final Input IN = new Input(SC);

    public static void main(String[] args) {
        while (true) {
            printMainMenu();
            int choice = IN.readInt("Ваш выбор: ");
            switch (choice) {
                case 1: menuTask11(); break;
                case 2: menuTask13(); break;
                case 3: menuTask22(); break;
                case 4: menuTask31(); break;
                case 5: menuTask32(); break;
                case 6: menuTask33(); break;
                case 7: menuTask34(); break;
                case 0:
                    System.out.println("Выход. До свидания!");
                    return;
                default:
                    System.out.println("Неверный выбор. Повторите.");
            }
        }
    }

    private static void printMainMenu() {
        System.out.println("\n ЛАБОРАТОРНАЯ РАБОТА 4");
        System.out.println(" 1. Задание 1.1: Обобщенная коробка");
        System.out.println(" 2. Задание 1.3: Сравнимое");
        System.out.println(" 3. Задание 2.2: Поиск максимума");
        System.out.println(" 4. Задание 3.1: Функция");
        System.out.println(" 5. Задание 3.2: Фильтр");
        System.out.println(" 6. Задание 3.3: Сокращение");
        System.out.println(" 7. Задание 3.4: Коллекционирование");
        System.out.println(" 0. Выход");
    }

    private static void menuTask11() {
        while (true) {
            System.out.println("\n ЗАДАНИЕ 1.1: ОБОБЩЕННАЯ КОРОБКА");
            System.out.println(" 1. Демонстрация из условия");
            System.out.println(" 2. Управление коробкой");
            System.out.println(" 0. Назад");
            int choice = IN.readInt("Ваш выбор: ");
            switch (choice) {
                case 1: demoTask11(); break;
                case 2: interactiveTask11(); break;
                case 0: return;
                default: System.out.println("Неверный выбор.");
            }
        }
    }

    private static void demoTask11() {
        Box<Object> box = new Box<>();
        System.out.println("Добавим в коробку число 3");
        box.put(3);
        System.out.println("Заполнена? " + !box.isEmpty());
        printBox(box);
        System.out.println("Пуста после извлечения? " + box.isEmpty());
    }

    private static void printBox(Box<Object> box) {
        System.out.println("Извлечено: " + box.take());
    }

    private static void interactiveTask11() {
        Box<Object> box = new Box<>();
        while (true) {
            System.out.println("\n " + box);
            System.out.println(" 1. Положить объект");
            System.out.println(" 2. Забрать значение");
            System.out.println(" 3. Проверить заполненность");
            System.out.println(" 0. Назад");
            int action = IN.readInt(" Действие: ");
            if (action == 0) break;

            switch (action) {
                case 1:
                    System.out.println("Добавить: ");
                    Object v = SC.nextLine();
                    try {
                        box.put(v);
                        System.out.println("Положено.");
                    } catch (IllegalStateException e) {
                        System.out.println("Ошибка: " + e.getMessage());
                    }
                    break;
                case 2:
                    if (box.isEmpty()) {
                        System.out.println("Коробка пуста.");
                    } else {
                        System.out.println("Извлечено: " + box.take());
                    }
                    break;
                case 3:
                    System.out.println(box.isEmpty() ? "Коробка пуста." : "Коробка заполнена.");
                    break;
                default:
                    System.out.println("Неверное действие.");
            }
        }
    }

    private static void menuTask13() {
        while (true) {
            System.out.println("\n ЗАДАНИЕ 1.3: СРАВНИМОЕ");
            System.out.println(" 1. Демонстрация");
            System.out.println(" 2. Сравнить вручную");
            System.out.println(" 0. Назад");
            int choice = IN.readInt("Ваш выбор: ");
            switch (choice) {
                case 1: demoTask13(); break;
                case 2: manualTask13(); break;
                case 0: return;
                default: System.out.println("Неверный выбор.");
            }
        }
    }

    private static void demoTask13() {
        Comparable cmp = new Comparable() {
            public <T> int compare(T other) {
                if (other instanceof String s) return Integer.compare(s.length(), 0);
                if (other instanceof Integer n) return Integer.compare(n, 0);
                return 0;
            }
        };
        System.out.println("Сравнение числа/длины строки с нулём");
        System.out.println("compare(\"\") = " + cmp.compare(""));
        System.out.println("compare(\"abcd\") = " + cmp.compare("abcd"));
        System.out.println("compare(42) = " + cmp.compare(42));
        System.out.println("compare(-2) = " + cmp.compare(-2));
    }

    private static void manualTask13() {
        Comparable cmp = new Comparable() {
            public <T> int compare(T other) {
                if (other instanceof String s) return Integer.compare(s.length(), 0);
                if (other instanceof Integer n) return Integer.compare(n, 0);
                return 0;
            }
        };
        System.out.println("Сравнение что длина строки больше нуля: ");
        String s = IN.readNonEmptyString("Введите строку для сравнения: ");
        System.out.println("compare(\"" + s + "\") = " + cmp.compare(s));
        System.out.println("Сравнение что число больше нуля: ");
        int n = IN.readInt("Введите число для сравнения: ");
        System.out.println("compare(" + n + ") = " + cmp.compare(n));
    }

    private static void menuTask22() {
        while (true) {
            System.out.println("\n ЗАДАНИЕ 2.2: ПОИСК МАКСИМУМА");
            System.out.println(" 1. Демонстрация");
            System.out.println(" 2. Ввести коробки вручную");
            System.out.println(" 0. Назад");
            int choice = IN.readInt("Ваш выбор: ");
            switch (choice) {
                case 1: demoTask22(); break;
                case 2: manualTask22(); break;
                case 0: return;
                default: System.out.println("Неверный выбор.");
            }
        }
    }

    private static void demoTask22() {
        System.out.println("Создаются коробки со занчениями: 5, 2.7");
        Box<Integer> b1 = new Box<>(); b1.put(5);
        Box<Double>  b2 = new Box<>(); b2.put(2.7);
        System.out.println("Максимум: " + MaxFinder.maxOfBoxes(List.of(b1, b2)));
    }

    private static void manualTask22() {
        int count = IN.readPositiveInt("Сколько коробок создать? ");
        List<Box<? extends Number>> boxes = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            double v = IN.readDouble("Число для коробки " + (i + 1) + ": ");
            Box<Double> b = new Box<>();
            b.put(v);
            boxes.add(b);
        }
        System.out.println("Максимум: " + MaxFinder.maxOfBoxes(boxes));
    }

    private static void menuTask31() {
        while (true) {
            System.out.println("\n ЗАДАНИЕ 3.1: ФУНКЦИЯ");
            System.out.println(" 1. Демонстрация");
            System.out.println(" 2. Ввести данные вручную");
            System.out.println(" 0. Назад");
            int choice = IN.readInt("Ваш выбор: ");
            switch (choice) {
                case 1: demoTask31(); break;
                case 2: manualTask31(); break;
                case 0: return;
                default: System.out.println("Неверный выбор.");
            }
        }
    }

    private static void demoTask31() {
        List<String> strings = Arrays.asList("qwerty", "asdfg", "zx");
        System.out.println("Длины: " + MapMethod.map(strings, String::length));

        List<Integer> nums = Arrays.asList(1, -3, 7);
        System.out.println("Модули: " + MapMethod.map(nums, Math::abs));

        List<int[]> arrays = Arrays.asList(
                new int[]{1, 5, 3},
                new int[]{-2, -8, 0},
                new int[]{10, -5, 7}
        );
        System.out.println("Максимумы: " + MapMethod.map(arrays, arr -> {
            int m = arr[0];
            for (int x : arr) if (x > m) m = x;
            return m;
        }));
    }

    private static void manualTask31() {
        while (true) {
            System.out.println(" 1. Длины строк");
            System.out.println(" 2. Модули");
            System.out.println(" 3. Максимумы");
            System.out.println(" 0. Назад");
            int choice = IN.readInt("Ваш выбор: ");
            switch (choice) {
                case 1:
                int n = IN.readPositiveInt("Сколько строк ввести? ");
                List<String> strings = new ArrayList<>();
                for (int i = 0; i < n; i++) {
                    strings.add(IN.readNonEmptyString("Строк: "));
                }
                System.out.println("Длины: " + MapMethod.map(strings, String::length));
                break;

                case 2:
                int m = IN.readPositiveInt("Сколько чисел ввести? ");
                List<Integer> nums = new ArrayList<>();
                for (int i = 0; i < m; i++) {
                    nums.add(IN.readInt("Число: "));
                }
                System.out.println("Модули: " + MapMethod.map(nums, Math::abs));
                break;

                case 3:
                int c = IN.readPositiveInt("Сколько массивов ввести?");
                List<int[]> arrays = new ArrayList<>();
                for (int i = 0; i < c; i++){
                    System.out.println("Массив " + (i+1) + ": ");
                    int size = IN.readPositiveInt("Размер массива: ");
                    int[] arr = new int[size];
                    for (int j = 0; j < size; j++){
                        arr[j] = IN.readInt("Элемент: ");
                    }
                    arrays.add(arr);
                }
                System.out.println("Максимумы: " + MapMethod.map(arrays, arr -> {
                int max = arr[0];
                for (int x : arr) if (x > max) max = x;
                return max;
                }));
                break;
                case 0: return;
                default: System.out.println("Неверный выбор.");
            }
        }
        
    }

    private static void menuTask32() {
        while (true) {
            System.out.println("\n ЗАДАНИЕ 3.2: ФИЛЬТР");
            System.out.println(" 1. Демонстрация");
            System.out.println(" 2. Ввести данные вручную");
            System.out.println(" 0. Назад");
            int choice = IN.readInt("Ваш выбор: ");
            switch (choice) {
                case 1: demoTask32(); break;
                case 2: manualTask32(); break;
                case 0: return;
                default: System.out.println("Неверный выбор.");
            }
        }
    }

    private static void demoTask32() {
    List<String> strings = Arrays.asList("qwerty", "asdfg", "zx");
    System.out.println("Cтроки имеющие от трех символов: " + FilterMethod.filter(strings, s -> s.length() >= 3));

    List<Integer> nums = Arrays.asList(1, -3, 7);
    System.out.println("Отрицательные: " + FilterMethod.filter(nums, n -> n < 0));

    List<int[]> arrays = Arrays.asList(
            new int[]{-1, -5, -3},
            new int[]{-2, 4},
            new int[]{-7}
    );
    List<int[]> filtered = FilterMethod.filter(arrays, arr -> {
        for (int x : arr) if (x > 0) return false;
        return true;
    });
    System.out.println("Массивы без положительных:");
    for (int[] arr : filtered) {
        System.out.println(" " + Arrays.toString(arr));
    }
}


    private static void manualTask32() {while (true) {
            System.out.println(" 1. Cтроки имеющие от трех символов");
            System.out.println(" 2. Отрицательные");
            System.out.println(" 3. Массивы без положительных");
            System.out.println(" 0. Назад");
            int choice = IN.readInt("Ваш выбор: ");
            switch (choice) {
                case 1:
                int n = IN.readPositiveInt("Сколько строк ввести? ");
                List<String> strings = new ArrayList<>();
                for (int i = 0; i < n; i++) {
                    strings.add(IN.readNonEmptyString("Строка: "));
                }
                System.out.println("Строки имеющие от трех символов: " +
                FilterMethod.filter(strings, s -> s.length() >= 3));
                break;

                case 2:
                int m = IN.readPositiveInt("Сколько чисел ввести? ");
                List<Integer> nums = new ArrayList<>();
                for (int i = 0; i < m; i++) {
                    nums.add(IN.readInt("Число: "));
                }
                System.out.println("Отрицательные: " +
                        FilterMethod.filter(nums, num -> num < 0));
                break;

                case 3:
                int count = IN.readPositiveInt("Сколько массивов ввести? ");
                List<int[]> arrays = new ArrayList<>();
                for (int i = 0; i < count; i++) {
                    int size = IN.readPositiveInt("Размер массива ");
                    int[] arr = new int[size];
                    for (int j = 0; j < size; j++) {
                        arr[j] = IN.readInt("Элемент: ");
                    }
                    arrays.add(arr);
                }
                List<int[]> filtered = FilterMethod.filter(arrays, arr -> {
                    for (int x : arr) if (x > 0) return false;
                    return true;
                });
                System.out.println("Массивы без положительных:");
                for (int[] arr : filtered) {
                    System.out.println(" " + Arrays.toString(arr));
                }
                break;
                case 0: return;
                default: System.out.println("Неверный выбор.");
            }
        }
    }

    private static void menuTask33() {
        while (true) {
            System.out.println("\n ЗАДАНИЕ 3.3: СОКРАЩЕНИЕ");
            System.out.println(" 1. Демонстрация");
            System.out.println(" 2. Ввести данные вручную");
            System.out.println(" 0. Назад");
            int choice = IN.readInt("Ваш выбор: ");
            switch (choice) {
                case 1: demoTask33(); break;
                case 2: manualTask33(); break;
                case 0: return;
                default: System.out.println("Неверный выбор.");
            }
        }
    }

    private static void demoTask33() {
        List<String> strings = Arrays.asList("qwerty", "asdfg", "zx");
        System.out.println("Склейка: " + ReduceMethod.reduce(strings, "", (a, b) -> a + b));

        List<Integer> nums = Arrays.asList(1, -3, 7);
        System.out.println("Сумма: " + ReduceMethod.reduce(nums, 0, Integer::sum));

        List<List<Integer>> nested = Arrays.asList(
                Arrays.asList(1, 2, 3),
                Arrays.asList(4, 5),
                Arrays.asList(6)
        );
        System.out.println("Всего элементов: " +
                ReduceMethod.reduce(nested, 0, (acc, l) -> acc + l.size()));
    }

    private static void manualTask33() {
        while (true) {
            System.out.println(" 1. Склейка строк");
            System.out.println(" 2. Сумма");
            System.out.println(" 3. Общее количество");
            System.out.println(" 0. Назад");
            int choice = IN.readInt("Ваш выбор: ");
            switch (choice) {
                case 1:
                int n = IN.readPositiveInt("Сколько строк ввести? ");
                List<String> strings = new ArrayList<>();
                for (int i = 0; i < n; i++) {
                    strings.add(IN.readNonEmptyString("Строка: "));
                }
                System.out.println("Склейка: " +
                    ReduceMethod.reduce(strings, "", (a, b) -> a + b));
                break;

                case 2:
                int m = IN.readPositiveInt("Сколько чисел ввести? ");
                List<Integer> nums = new ArrayList<>();
                for (int i = 0; i < m; i++) {
                    nums.add(IN.readInt("Число: "));
                }
                System.out.println("Сумма: " +
                    ReduceMethod.reduce(nums, 0, Integer::sum));
                break;

                case 3:
                int count = IN.readPositiveInt("Сколько вложенных списков? ");
                List<List<Integer>> nested = new ArrayList<>();
                for (int i = 0; i < count; i++) {
                    int size = IN.readPositiveInt("Размер списка: ");
                    List<Integer> list = new ArrayList<>();
                    for (int j = 0; j < size; j++) {
                        list.add(IN.readInt("Элемент: "));
                    }
                    nested.add(list);
                }
                System.out.println("Всего элементов: " +
                    ReduceMethod.reduce(nested, 0, (acc, l) -> acc + l.size()));
                break;
                case 0: return;
                default: System.out.println("Неверный выбор.");
            }
        }
    }

    private static void menuTask34() {
        while (true) {
            System.out.println("\n ЗАДАНИЕ 3.4: КОЛЛЕКЦИОНИРОВАНИЕ");
            System.out.println(" 1. Демонстрация");
            System.out.println(" 2. Ввести данные вручную");
            System.out.println(" 0. Назад");
            int choice = IN.readInt("Ваш выбор: ");
            switch (choice) {
                case 1: demoTask34(); break;
                case 2: manualTask34(); break;
                case 0: return;
                default: System.out.println("Неверный выбор.");
            }
        }
    }

    private static void demoTask34() {
        List<Integer> nums = Arrays.asList(1, -3, 7);
        Map<String, List<Integer>> split = CollectMethod.collect(nums, HashMap::new,
                (map, n) -> map.computeIfAbsent(n >= 0 ? "positive" : "negative",
                k -> new ArrayList<>()).add(n)
        );
        System.out.println("Положительные: " + split.get("positive"));
        System.out.println("Отрицательные: " + split.get("negative"));

        List<String> strings = Arrays.asList("qwerty", "asdfg", "zx", "qw");
        Map<Integer, List<String>> byLength = CollectMethod.collect(
                strings, HashMap::new,(map, s) -> map.computeIfAbsent(s.length(),
                k -> new ArrayList<>()).add(s)
        );
        System.out.println("По длине: " + byLength);

        List<String> withDup = Arrays.asList("qwerty", "asdfg", "qwerty", "qw");
        Set<String> unique = CollectMethod.collect(withDup, HashSet::new, Set::add);
        System.out.println("Уникальные: " + unique);
    }

    private static void manualTask34() {
        while (true) {
            System.out.println(" 1. Раздиление на отрицательные и положительные");
            System.out.println(" 2. Раздиление по длине");
            System.out.println(" 3. Уникальные");
            System.out.println(" 0. Назад");
            int choice = IN.readInt("Ваш выбор: ");
            switch (choice) {
                case 1:
                int n = IN.readPositiveInt("Сколько чисел ввести? ");
                List<Integer> nums = new ArrayList<>();
                for (int i = 0; i < n; i++) {
                    nums.add(IN.readInt("Число: "));
                }
                Map<String, List<Integer>> split = CollectMethod.collect(nums, HashMap::new,
                        (map, x) -> map.computeIfAbsent(x >= 0 ? "positive" : "negative",
                        k -> new ArrayList<>()).add(x));
                System.out.println("Положительные: " + split.get("positive"));
                System.out.println("Отрицательные: " + split.get("negative"));
                break;

                case 2:
                int m = IN.readPositiveInt("Сколько строк ввести? ");
                List<String> strings = new ArrayList<>();
                for (int i = 0; i < m; i++) {
                    strings.add(IN.readNonEmptyString("Строка: "));
                }
                Map<Integer, List<String>> byLength = CollectMethod.collect(strings, 
                    HashMap::new,(map, s) -> map.computeIfAbsent(s.length(),
                    k -> new ArrayList<>()).add(s));
                System.out.println("По длине: " + byLength);
                break;

                case 3:
                int p = IN.readPositiveInt("Сколько строк ввести? ");
                List<String> strings1 = new ArrayList<>();
                for (int i = 0; i < p; i++) {
                    strings1.add(IN.readNonEmptyString("Строка: "));
                }
                Set<String> unique = CollectMethod.collect(strings1, HashSet::new, Set::add);
                System.out.println("Уникальные: " + unique);
                break;
                case 0: return;
                default: System.out.println("Неверный выбор.");
            }
        }
    }
}