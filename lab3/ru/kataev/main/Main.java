package ru.kataev.main;

import java.util.Scanner;
import java.util.NoSuchElementException;
import ru.kataev.geometry.Line;
import ru.kataev.geometry.Point;
import ru.kataev.geometry.Point3D;
import ru.kataev.math.Fraction;
import ru.kataev.people.Name;
import ru.kataev.roads.*;
import ru.kataev.birds.*;
import static java.lang.Integer.parseInt;
import static java.lang.Math.pow;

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

    static String[] names(int count) {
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

    static int mode() {
        System.out.println("1. Пример из задания");
        System.out.println("2. Ввести свои данные");
        System.out.println("0. Назад");
        int choice = number("Ваш выбор:");
        while (choice < 0 || choice > 2) {
            choice = number("Выберите 0, 1 или 2:");
        }
        return choice;
    }

    static int[] prices(String[] roads) {
        int[] prices = new int[roads.length];
        for (int i = 0; i < roads.length; i++) {
            prices[i] = cost(roads[i]);
        }
        return prices;
    }

    static void showMap(City[] towns) {
        for (City town : towns) {
            System.out.println(town);
        }
    }

    static void cities() {
        int choice = mode();
        if (choice == 1) {
            String[] labels = {"A", "B", "C", "D", "E"};
            int[] costs = {1, 1, 1, 1, 1, 1};
            System.out.println("На рисунке цен нет, возьмём по 1 за дорогу");
            showMap(Maps.second(labels, costs));
        } else if (choice == 2) {
            String[] roads = {"A <-> B", "A <-> C", "D <-> B", "D <-> E", "B -> C", "E -> C"};
            showMap(Maps.second(names(5), prices(roads)));
        }
    }

    static City choose(City[] towns, String label) {
        while (true) {
            String name = read(label);
            for (City town : towns) {
                if (town.getName().equalsIgnoreCase(name)) {
                    return town;
                }
            }
            System.out.println("Такого города нет на карте");
        }
    }

    static void route() {
        int choice = mode();
        if (choice == 1) {
            String[] labels = {"A", "B", "C", "D", "E", "F"};
            int[] costs = {5, 6, 3, 4, 2, 2, 1, 1};
            City[] towns = Maps.first(labels, costs);
            showMap(towns);
            System.out.println("Маршрут: " + new Route(towns[5], towns[3]));
        } else if (choice == 2) {
            String[] roads = {"A <-> B", "A <-> D", "B <-> C", "C <-> D",
                              "D -> E", "E <-> F", "A -> F", "F -> B"};
            City[] towns = Maps.first(names(6), prices(roads));
            showMap(towns);
            Route route = new Route(choose(towns, "Откуда?"), choose(towns, "Куда?"));
            System.out.println("Маршрут: " + route);
            route.setStart(choose(towns, "Новое начало:"));
            route.setEnd(choose(towns, "Новый конец:"));
            System.out.println("Новый маршрут: " + route);
        }
    }

    static void roads() {
        String[] labels = names(2);
        City b = new City(labels[1]);
        City a = new City(labels[0], new Path[]{new Path(b, cost("AB"))});
        System.out.println("При создании: " + a);
        a.add(b, cost("AB после изменения"));
        System.out.println("После обновления: " + a);
        a.remove(b);
        System.out.println("После удаления: " + a);
        System.out.println("Городов в маршруте после удаления: " + new Route(a, b).getRoute().length);
    }

    static void twoWay() {
        String[] labels = names(2);
        City b = new City(labels[1]);
        City a = new TwoWayCity(labels[0], new Path[]{new Path(b, cost("A <-> B"))});
        System.out.println(a);
        System.out.println(b);
    }

    static void compare() {
        String[] labels = names(3);
        City a = new City(labels[0]);
        City b = new TwoWayCity(labels[1]);
        City c = new City(labels[2]);
        a.add(c, cost("AC"));
        b.add(c, cost("BC"));
        System.out.println(a);
        System.out.println(b);
        System.out.println("Одинаковые дороги: " + a.equals(b));
    }

    static void birds() {
        String text = read("Что скажет попугай?");
        Bird[] birds = {new Sparrow(), new Cuckoo(), new Parrot(text)};
        for (Bird bird : birds) {
            System.out.println(bird);
            bird.sing();
        }
    }

    static void point3D() {
        Point3D point = new Point3D(number("x:"), number("y:"), number("z:"));
        System.out.println("Точка: " + point);
        System.out.println("Копия: " + point.clone());
    }

    static void copyPoint() {
        Point point = new Point(number("x:"), number("y:"));
        Point copy = point.clone();
        System.out.println("Точка и копия: " + point + " " + copy);
        System.out.println("Совпадают координаты: " + point.equals(copy));
        System.out.println("Один объект: " + (point == copy));
    }

    static int nonzero(String label) {
        int value = number(label);
        while (value == 0) {
            value = number("На 0 делить нельзя, введите другое число:");
        }
        return value;
    }

    static void fractions() {
        while (true) {
            Fraction a = new Fraction(number("Числитель 1:"), nonzero("Знаменатель 1:"));
            Fraction b = new Fraction(nonzero("Числитель 2:"), nonzero("Знаменатель 2:"));
            int n = nonzero("Целое число:");
            try {
                System.out.println(a + " + " + b + " = " + a.sum(b));
                System.out.println(a + " - " + b + " = " + a.minus(b));
                System.out.println(a + " * " + b + " = " + a.mult(b));
                System.out.println(a + " / " + b + " = " + a.div(b));
                System.out.println(a + " + " + n + " = " + a.sum(n));
                System.out.println(a + " - " + n + " = " + a.minus(n));
                System.out.println(a + " * " + n + " = " + a.mult(n));
                System.out.println(a + " / " + n + " = " + a.div(n));
                return;
            } catch (ArithmeticException error) {
                System.out.println("Результат слишком большой, введите числа поменьше");
            }
        }
    }

    static void packageExamples() {
        System.out.println("ru.kataev — geometry, roads, birds, math, people, main");
        Name name = new Name(null, read("Имя:"), null);
        System.out.println("Имя: " + name);
        Point start = new Point(number("x начала:"), number("y начала:"));
        Point end = new Point(number("x конца:"), number("y конца:"));
        System.out.println(new Line(start, end));
        fractions();
    }

    static double power(String x, String y) {
        int base = parseInt(x);
        int exponent = parseInt(y);
        if (base == 0 && exponent < 0) {
            throw new ArithmeticException("Ноль нельзя возводить в отрицательную степень");
        }
        double result = pow(base, exponent);
        if (!Double.isFinite(result) || (base != 0 && result == 0)) {
            throw new ArithmeticException("Результат выходит за диапазон double");
        }
        return result;
    }

    static void degree(String[] args) {
        boolean useArgs = args.length == 2;
        if (args.length != 0 && !useArgs) {
            System.out.println("Нужно два аргумента, введите их с клавиатуры");
        }
        while (true) {
            String x;
            String y;
            if (useArgs) {
                x = args[0];
                y = args[1];
                useArgs = false;
            } else {
                x = read("Основание:");
                y = read("Показатель:");
            }
            try {
                System.out.println("Степень: " + power(x, y));
                return;
            } catch (NumberFormatException error) {
                System.out.println("Введите два целых числа");
            } catch (ArithmeticException error) {
                System.out.println(error.getMessage());
            }
        }
    }

    static void packages(String[] args) {
        while (true) {
            System.out.println("1 - Навести порядок");
            System.out.println("2 - Главный метод");
            System.out.println("3 - Возведение в степень");
            System.out.println("0 - Назад");
            String task = read("Ваш выбор:");
            if (task.equals("0")) {
                return;
            } else if (task.equals("1")) {
                packageExamples();
            } else if (task.equals("2")) {
                cities();
            } else if (task.equals("3")) {
                degree(args);
            } else {
                System.out.println("Такого пункта нет");
            }
        }
    }

    public static void main(String[] args) {
        try {
            while (true) {
                System.out.println("\nЛабораторная работа 3");
                System.out.println("1 - Дороги");
                System.out.println("2 - Маршрут");
                System.out.println("3 - Двусторонняя дорога");
                System.out.println("4 - Трёхмерная точка");
                System.out.println("5 - Птицы");
                System.out.println("6 - Городим");
                System.out.println("7 - Сравнение городов");
                System.out.println("8 - Пакеты");
                System.out.println("9 - Клонирование точки");
                System.out.println("0 - Выход");
                String task = read("Выберите задание:");
                if (task.equals("0")) {
                    return;
                } else if (task.equals("1")) {
                    roads();
                } else if (task.equals("2")) {
                    route();
                } else if (task.equals("3")) {
                    twoWay();
                } else if (task.equals("4")) {
                    point3D();
                } else if (task.equals("5")) {
                    birds();
                } else if (task.equals("6")) {
                    cities();
                } else if (task.equals("7")) {
                    compare();
                } else if (task.equals("8")) {
                    packages(args);
                } else if (task.equals("9")) {
                    copyPoint();
                } else {
                    System.out.println("Такого пункта нет");
                }
            }
        } catch (NoSuchElementException error) {
            System.out.println("Ввод завершён.");
        }
    }
}
