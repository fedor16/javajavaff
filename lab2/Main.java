import java.util.Scanner;
import java.util.NoSuchElementException;
import static java.lang.Integer.parseInt;

public class Main {
    private static final Scanner input = new Scanner(System.in);

    static String read(String prompt) {
        while (true) {
            System.out.println(prompt);
            if (!input.hasNextLine()) {
                throw new NoSuchElementException();
            }
            String line = input.nextLine().trim();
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

    static Point point(String label) {
        System.out.println(label);
        return new Point(number("x:"), number("y:"));
    }

    static boolean samePoint(Point a, Point b) {
        return a.x == b.x && a.y == b.y;
    }

    static void points() {
        Point first = point("Первая точка");
        Point second = point("Вторая точка");
        while (samePoint(first, second)) {
            second = point("Такая точка уже есть, введите другую");
        }
        Point third = point("Третья точка");
        while (samePoint(first, third) || samePoint(second, third)) {
            third = point("Такая точка уже есть, введите другую");
        }
        System.out.println(first);
        System.out.println(second);
        System.out.println(third);
    }

    static String part(String label) {
        String value = read(label + ":");
        if (value.equals("-")) {
            return null;
        }
        return value;
    }

    static Name readName() {
        while (true) {
            Name name = new Name(part("Фамилия"), part("Имя"), part("Отчество"));
            if (!name.toString().isEmpty()) {
                return name;
            }
            System.out.println("Заполните хотя бы одно поле");
        }
    }

    static void people(boolean example) {
        if (example) {
            System.out.println(new Name(null, "Клеопатра", null));
            System.out.println(new Name("Пушкин", "Александр", "Сергеевич"));
            System.out.println(new Name("Маяковский", "Владимир", null));
        } else {
            System.out.println("Чтобы пропустить поле, введите -");
            for (int i = 1; i <= 3; i++) {
                System.out.println("Человек " + i);
                System.out.println(readName());
            }
        }
    }

    static int newX(String label, int oldX) {
        int x = number(label);
        while (x == oldX) {
            x = number("Введите другое значение x:");
        }
        return x;
    }

    static void lines(boolean example) {
        Line first;
        Line second;
        if (example) {
            first = new Line(new Point(1, 3), new Point(23, 8));
            second = new Line(new Point(5, 10), new Point(25, 10));
        } else {
            first = new Line(point("Начало первой линии"), point("Конец первой линии"));
            int y = number("Высота второй линии:");
            second = new Line(new Point(number("Начальный x:"), y), new Point(number("Конечный x:"), y));
        }
        Line third = new Line(first.start, second.end);
        System.out.println("Исходные линии");
        show(first, second, third);
        if (example) {
            first.start.x = 2;
            second.end.x = 30;
        } else {
            first.start.x = newX("Новый x начала первой линии:", first.start.x);
            second.end.x = newX("Новый x конца второй линии:", second.end.x);
        }
        System.out.println("Изменили общие точки");
        show(first, second, third);
        if (example) {
            first.start = new Point(9, 9);
        } else {
            Point start = point("Новое начало первой линии");
            while (samePoint(start, first.start)) {
                start = point("Введите другую точку");
            }
            first.start = start;
        }
        System.out.println("Изменили только первую линию");
        show(first, second, third);
    }

    static void show(Line first, Line second, Line third) {
        System.out.println("1. " + first);
        System.out.println("2. " + second);
        System.out.println("3. " + third);
    }

    static String[] readCities(int count) {
        String[] result = new String[count];
        for (int i = 0; i < count; i++) {
            boolean repeat = true;
            while (repeat) {
                result[i] = read("Название города " + (char) ('A' + i) + ":");
                repeat = false;
                for (int j = 0; j < i; j++) {
                    if (result[j].equalsIgnoreCase(result[i])) {
                        System.out.println("Такой город уже есть");
                        repeat = true;
                    }
                }
            }
        }
        return result;
    }

    static int cost(String road) {
        int value = number("Стоимость " + road + ":");
        while (value < 0) {
            value = number("Цена не может быть отрицательной, введите ещё раз:");
        }
        return value;
    }

    static void cities(boolean example) {
        String[] names = {"A", "B", "C", "D", "E", "F"};
        int ab = 5;
        int ad = 6;
        int bc = 3;
        int cd = 4;
        int de = 2;
        int ef = 2;
        int af = 1;
        int fb = 1;
        if (!example) {
            names = readCities(6);
            ab = cost("A <-> B");
            ad = cost("A <-> D");
            bc = cost("B <-> C");
            cd = cost("C <-> D");
            de = cost("D -> E");
            ef = cost("E <-> F");
            af = cost("A -> F");
            fb = cost("F -> B");
        }
        City a = new City(names[0]);
        City b = new City(names[1]);
        City c = new City(names[2]);
        City d = new City(names[3]);
        City e = new City(names[4]);
        City f = new City(names[5], new Path[]{new Path(b, fb), new Path(e, ef)});
        a.paths = new Path[]{new Path(b, ab), new Path(f, af), new Path(d, ad)};
        b.paths = new Path[]{new Path(a, ab), new Path(c, bc)};
        c.paths = new Path[]{new Path(b, bc), new Path(d, cd)};
        d.paths = new Path[]{new Path(a, ad), new Path(c, cd), new Path(e, de)};
        e.paths = new Path[]{new Path(f, ef)};
        City[] cities = {a, b, c, d, e, f};
        for (int i = 0; i < cities.length; i++) {
            System.out.println(cities[i]);
        }
    }

    static void constructors() {
        String[] labels = readCities(2);
        City a = new City(labels[0]);
        City b = new City(labels[1], new Path[]{new Path(a, cost("B -> A"))});
        System.out.println("Только название: " + a);
        System.out.println("Название и путь: " + b);
    }

    static int nonzero(String label) {
        int n = number(label);
        while (n == 0) {
            n = number("На 0 делить нельзя, введите другое число:");
        }
        return n;
    }

    static void fractions(boolean example) {
        if (example) {
            showFractions(new Fraction(1, 3), new Fraction(2, 3), new Fraction(1, 2), 2);
            return;
        }
        while (true) {
            Fraction f1 = new Fraction(number("Числитель 1:"), nonzero("Знаменатель 1:"));
            Fraction f2 = new Fraction(nonzero("Числитель 2:"), nonzero("Знаменатель 2:"));
            Fraction f3 = new Fraction(nonzero("Числитель 3:"), nonzero("Знаменатель 3:"));
            int n = nonzero("Целое число:");
            try {
                showFractions(f1, f2, f3, n);
                return;
            } catch (ArithmeticException error) {
                System.out.println("Результат слишком большой, введите числа поменьше");
            }
        }
    }

    static void showFractions(Fraction f1, Fraction f2, Fraction f3, int n) {
        System.out.println(f1 + " + " + f2 + " = " + f1.sum(f2));
        System.out.println(f1 + " + " + n + " = " + f1.sum(n));
        System.out.println(f1 + " - " + f2 + " = " + f1.minus(f2));
        System.out.println(f1 + " - " + n + " = " + f1.minus(n));
        System.out.println(f1 + " * " + f2 + " = " + f1.mult(f2));
        System.out.println(f1 + " * " + n + " = " + f1.mult(n));
        System.out.println(f1 + " / " + f2 + " = " + f1.div(f2));
        System.out.println(f1 + " / " + n + " = " + f1.div(n));
        System.out.println("(" + f1 + " + " + f2 + ") / (" + f3 + ") - 5 = "
                + f1.sum(f2).div(f3).minus(5));
    }

    static int mode() {
        System.out.println("1. Пример из задания");
        System.out.println("2. Ввести свои данные");
        System.out.println("0. Назад");
        int choice = number("Ваш выбор:");
        while (choice < 0 || choice > 2) {
            choice = number("Такого пункта нет, выберите 0, 1 или 2:");
        }
        return choice;
    }

    public static void main(String[] args) {
        try {
            while (true) {
                System.out.println("\nЛабораторная работа 2");
                System.out.println("1 - Точки");
                System.out.println("2 - Имена");
                System.out.println("3 - Прямая");
                System.out.println("4 - Города");
                System.out.println("5 - Создание городов");
                System.out.println("6 - Дроби");
                System.out.println("0 - Выход");
                int task = number("Выберите задание:");
                if (task == 0) {
                    return;
                } else if (task == 1) {
                    points();
                } else if (task == 5) {
                    constructors();
                } else if (task < 0 || task > 6) {
                    System.out.println("Такого пункта нет");
                } else {
                    int choice = mode();
                    if (choice != 0) {
                        boolean example = choice == 1;
                        if (task == 2) {
                            people(example);
                        } else if (task == 3) {
                            lines(example);
                        } else if (task == 4) {
                            cities(example);
                        } else if (task == 6) {
                            fractions(example);
                        }
                    }
                }
            }
        } catch (NoSuchElementException error) {
            System.out.println("Ввод завершён.");
        }
    }
}
