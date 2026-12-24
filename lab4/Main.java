import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;
import static java.lang.Integer.parseInt;

public class Main {
    private static final Scanner input = new Scanner(System.in);

    static String read(String prompt) {
        while (true) {
            System.out.println(prompt);
            if (!input.hasNextLine()) {
                throw new NoSuchElementException();
            }
            String line = input.nextLine().replace('\u00a0', ' ').strip();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("Строка пустая, попробуйте ещё раз");
        }
    }

    static int number(String prompt) {
        while (true) {
            try {
                return parseInt(read(prompt));
            } catch (NumberFormatException error) {
                System.out.println("Введите целое число");
            }
        }
    }

    static List<String> words(String prompt) {
        return Arrays.asList(read(prompt + " через пробел:").split("\\p{javaWhitespace}+"));
    }

    static List<Integer> numbers(String prompt) {
        while (true) {
            String line = read(prompt + " через пробел:");
            List<Integer> result = new ArrayList<Integer>();
            try {
                for (String word : line.split("\\p{javaWhitespace}+")) {
                    result.add(parseInt(word));
                }
                return result;
            } catch (NumberFormatException error) {
                System.out.println("Введите только целые числа");
            }
        }
    }

    static void printBox(Box<Integer> box) {
        System.out.println("Из коробки: " + box.take());
    }

    static <T> void printStorage(Storage<T> storage, T alternative) {
        System.out.println("Из хранилища: " + storage.get(alternative));
    }

    static void putPoint(Box<? super Point3D> box, Point3D point) {
        box.put(point);
    }

    static void box(boolean example) {
        Box<Integer> box = new Box<Integer>();
        if (example) {
            box.put(3);
        } else {
            box.put(number("Число для коробки:"));
        }
        System.out.println(box);
        if (!example) {
            int next = number("Попробуйте положить ещё одно число:");
            try {
                box.put(next);
            } catch (IllegalStateException error) {
                System.out.println(error.getMessage());
            }
        }
        printBox(box);
        System.out.println(box);
    }

    static Integer readInteger() {
        while (true) {
            String line = read("Целое число или null:");
            if (line.equals("null")) {
                return null;
            }
            try {
                return parseInt(line);
            } catch (NumberFormatException error) {
                System.out.println("Введите целое число или null");
            }
        }
    }

    static void storage(boolean example) {
        if (example) {
            printStorage(new Storage<Integer>(null), 0);
            printStorage(new Storage<Integer>(99), -1);
            printStorage(new Storage<String>(null), "default");
            printStorage(new Storage<String>("hello"), "hello world");
            return;
        }
        Storage<Integer> numbers = new Storage<Integer>(readInteger());
        printStorage(numbers, number("Запасное число:"));
        String word = read("Строка или null:");
        if (word.equals("null")) {
            word = null;
        }
        printStorage(new Storage<String>(word), read("Запасная строка:"));
    }

    static void points() {
        int x = number("x:");
        int y = number("y:");
        int z = number("z:");
        Point3D point = new Point3D(x, y, z);
        Box<Point3D> exact = new Box<Point3D>();
        Box<Point> general = new Box<Point>();
        putPoint(exact, point);
        putPoint(general, point);
        System.out.println("Box<Point3D>: " + exact.take());
        System.out.println("Box<Point>: " + general.take());
    }

    static List<List<Integer>> rows(boolean example) {
        List<List<Integer>> rows = new ArrayList<List<Integer>>();
        if (example) {
            rows.add(Arrays.asList(-5, -2, 0));
            rows.add(Arrays.asList(4, 1));
            return rows;
        }
        int count = number("Сколько рядов?");
        while (count < 1) {
            count = number("Нужен хотя бы один ряд. Сколько рядов?");
        }
        for (int i = 0; i < count; i++) {
            rows.add(numbers("Ряд " + (i + 1)));
        }
        return rows;
    }

    static List<int[]> arrays(List<List<Integer>> rows) {
        List<int[]> arrays = new ArrayList<int[]>();
        for (List<Integer> row : rows) {
            int[] array = new int[row.size()];
            for (int i = 0; i < array.length; i++) {
                array[i] = row.get(i);
            }
            arrays.add(array);
        }
        return arrays;
    }

    static void listTask(int task, boolean example) {
        List<String> strings;
        List<Integer> values;
        if (example) {
            strings = Arrays.asList("qwerty", "asdfg", "zx");
            values = Arrays.asList(1, -3, 7);
        } else {
            strings = words("Слова");
            values = numbers("Числа");
        }
        List<List<Integer>> data = rows(example);
        if (example) {
            System.out.println("Слова: " + strings);
            System.out.println("Числа: " + values);
            System.out.println("Ряды: " + data);
        }
        if (task == 4) {
            transform(strings, values, arrays(data));
        } else if (task == 5) {
            filter(strings, values, arrays(data));
        } else {
            reduce(strings, values, data);
        }
    }

    static void transform(List<String> strings, List<Integer> values, List<int[]> arrays) {
        List<Integer> lengths = Operations.map(strings, new Actions.WordLength());
        List<Long> absolute = Operations.map(values, new Actions.Absolute());
        List<Integer> maxima = Operations.map(arrays, new Actions.Maximum());
        System.out.println("Длины: " + lengths);
        System.out.println("Модули: " + absolute);
        System.out.println("Максимумы: " + maxima);
    }

    static void filter(List<String> strings, List<Integer> values, List<int[]> arrays) {
        System.out.println("Короче трёх: " + Operations.filter(strings, new Actions.ShortWord()));
        System.out.println("Положительные: " + Operations.filter(values, new Actions.Positive()));
        List<int[]> selected = Operations.filter(arrays, new Actions.NoPositive());
        if (selected.isEmpty()) {
            System.out.println("Массивов без положительных чисел нет");
            return;
        }
        System.out.println("Массивы без положительных чисел:");
        for (int[] array : selected) {
            System.out.println(Arrays.toString(array));
        }
    }

    static void reduce(List<String> strings, List<Integer> values, List<List<Integer>> rows) {
        String joined = Operations.reduce(strings, "", new Actions.Join());
        Actions.Sum add = new Actions.Sum();
        List<Long> wide = Operations.map(values, new Actions.ToLong());
        long sum = Operations.reduce(wide, 0L, add);
        List<Long> sizes = Operations.map(rows, new Actions.RowSize());
        long count = Operations.reduce(sizes, 0L, add);
        System.out.println("Общая строка: " + joined);
        System.out.println("Сумма: " + sum);
        System.out.println("Всего элементов в рядах: " + count);
        List<Long> empty = new ArrayList<Long>();
        System.out.println("Сумма пустого списка: " + Operations.reduce(empty, 0L, add));
    }

    static void groups(boolean example) {
        List<Integer> values;
        List<String> strings;
        List<String> repeated;
        if (example) {
            values = Arrays.asList(1, -3, 7);
            strings = Arrays.asList("qwerty", "asdfg", "zx", "qw");
            repeated = Arrays.asList("qwerty", "asdfg", "qwerty", "qw");
        } else {
            values = numbers("Числа");
            strings = words("Слова для группировки");
            repeated = words("Слова с повторами");
        }
        List<List<Integer>> signs = Operations.collect(values,
                new Actions.SignGroups(), new Actions.AddBySign());
        System.out.println("Положительные: " + signs.get(0));
        System.out.println("Отрицательные: " + signs.get(1));

        List<List<String>> byLength = Operations.collect(strings,
                new Actions.WordGroups(), new Actions.AddByLength());
        System.out.println("По длине: " + byLength);

        LinkedHashSet<String> unique = Operations.collect(repeated,
                new Actions.UniqueWords(), new Actions.AddWord());
        System.out.println("Без повторов: " + unique);
    }

    static int menu() {
        System.out.println("\nЛабораторная работа 4");
        System.out.println("1 - Коробка");
        System.out.println("2 - Хранилище");
        System.out.println("3 - Начало отсчёта");
        System.out.println("4 - Функция");
        System.out.println("5 - Фильтр");
        System.out.println("6 - Сокращение");
        System.out.println("7 - Коллекционирование");
        System.out.println("0 - Выход");
        return number("Выберите задание:");
    }

    static void runTask(int task) {
        if (task == 3) {
            points();
            return;
        }
        System.out.println("1. Пример из задания");
        System.out.println("2. Ввести свои данные");
        System.out.println("0. Назад");
        int mode = number("Ваш выбор:");
        while (mode < 0 || mode > 2) {
            mode = number("Выберите 0, 1 или 2:");
        }
        if (mode == 0) {
            return;
        }
        boolean example = mode == 1;
        if (task == 1) {
            box(example);
        } else if (task == 2) {
            storage(example);
        } else if (task == 7) {
            groups(example);
        } else {
            listTask(task, example);
        }
    }

    public static void main(String[] args) {
        try {
            int task = menu();
            while (task != 0) {
                if (task < 1 || task > 7) {
                    System.out.println("Такого пункта нет");
                } else {
                    runTask(task);
                }
                task = menu();
            }
        } catch (NoSuchElementException error) {
            System.out.println("Ввод завершён.");
        }
    }
}
