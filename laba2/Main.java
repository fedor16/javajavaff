import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.util.Scanner;
import java.util.List;       
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws UnsupportedEncodingException {
        System.setOut(new PrintStream(System.out, true, "cp866"));
        Scanner scanner = new Scanner(System.in, "cp866");

        boolean run = true;
        while (run) { 
            System.out.println("1. задание 1.1");
            System.out.println("2. задание 1.3"); 
            System.out.println("3. задания 2.1"); 
            System.out.println("4. задания 3.3"); 
            System.out.println("5. задание 5.5"); 
            System.out.println("0. выход");
            System.out.print("Выберите задание: "); 
            int choice = readInt(scanner);
            switch (choice) { 
                case 1: 
                    testPoints(scanner);
                    break; 
                case 2: 
                    testNames(scanner); 
                    break; 
                case 3: 
                    testLines(scanner); 
                    break; 
                case 4: 
                    testCities(); 
                    break;
                case 5:
                    testFractions(scanner);
                    break; 
                case 0: 
                    run = false; 
                    break; 
                default: 
                    System.out.println("такого пункта нет. введите другое число");
            }
        } 
    } 
//проверка ввода чисел
    public static int readInt(Scanner scanner) { 
        while (true) {
            if (scanner.hasNextInt()) { 
                int number = scanner.nextInt();
                scanner.nextLine(); 
                return number;
            } else {
                System.out.println("Неправильный ввод. введите целое число");
                scanner.nextLine(); 
            } 
        } 
    } 
//проверка ввода строки
    public static String readString(Scanner scanner) { 
        String text = scanner.nextLine();
        if (text.trim().isEmpty()) { 
            return null; 
        } 
        return text.trim(); 
    } 

    private static void testPoints(Scanner scanner) { 
        System.out.println("Первая точка: ");
        System.out.print("X: "); 
        int x1 = readInt(scanner); 
        System.out.print("Y: ");
        int y1 = readInt(scanner); 
        Point p1 = new Point(x1, y1);

        System.out.println("Вторая точка:"); 
        System.out.print("X: "); 
        int x2 = readInt(scanner);
        System.out.print("Y: "); 
        int y2 = readInt(scanner);
        Point p2 = new Point(x2, y2); 

        System.out.println("Третья точка:"); 
        System.out.print("X: "); 
        int x3 = readInt(scanner); 
        System.out.print("Y: "); 
        int y3 = readInt(scanner); 
        Point p3 = new Point(x3, y3);

        System.out.println("\nТочки:"); 
        System.out.println("Точка 1: " + p1.toString()); 
        System.out.println("Точка 2: " + p2.toString()); 
        System.out.println("Точка 3: " + p3.toString());
    } 

    private static void testNames(Scanner scanner) {
        Name[] names = new Name[3];
        for (int i = 0; i < 3; i++) {
            System.out.println("\nВвод имени: "); 
            System.out.print("Фамилия: ");
            String lastName = readString(scanner); 
            System.out.print("Имя: "); 
            String firstName = readString(scanner); 
            System.out.print("Отчество: "); 
            String patronymic = readString(scanner); 
            names[i] = new Name(lastName, firstName, patronymic); 
        } 
        System.out.println("\nПолучившияся имена:"); 
        for (int i = 0; i < 3; i++) { 
            System.out.println(names[i].toString()); 
        } 
    } 
    private static void testLines(Scanner scanner) { 
        System.out.println("1 линия:");
        System.out.print("Начало X: ");
        int x1Start = readInt(scanner); 
        System.out.print("Начало Y: ");
        int y1Start = readInt(scanner);
        Point p1Start = new Point(x1Start, y1Start); 
        System.out.print("Конец X: "); 
        int x1End = readInt(scanner);
        System.out.print("Конец Y: "); 
        int y1End = readInt(scanner); 
        Point p1End = new Point(x1End, y1End); 
        Line line1 = new Line(p1Start, p1End); 

        System.out.println("\nЛиния 2:");
        System.out.print("Высота: ");
        int y2 = readInt(scanner);
        System.out.print("Начало X: ");
        int x2Start = readInt(scanner);
        System.out.print("Конец X: ");
        int x2End = readInt(scanner);
        Point p2Start = new Point(x2Start, y2);
        Point p2End = new Point(x2End, y2);
        Line line2 = new Line(p2Start, p2End);

        Line line3 = new Line(line1.start, line2.end);

        System.out.println("\nПолучившияся линии:"); 
        System.out.println("1: " + line1.toString()); 
        System.out.println("2: " + line2.toString()); 
        System.out.println("3: " + line3.toString()); 

        System.out.println("\nНовые координаты для 1 и 2 линии:");
        System.out.print("Новый X для начала 1 линии: ");
        line1.start.x = readInt(scanner); 
        System.out.print("Новый Y для начала 1 линии: ");
        line1.start.y = readInt(scanner); 
        
        System.out.print("Новый X для конца 2 линии: ");
        line2.end.x = readInt(scanner);
        System.out.print("Новый Y для конца 2 линии: ");
        line2.end.y = readInt(scanner);

        System.out.println("\nПолучившиеся линии:"); 
        System.out.println("1: " + line1.toString()); 
        System.out.println("2: " + line2.toString()); 
        System.out.println("3: " + line3.toString());

        System.out.println("\nНовые точки для линии 1:"); 
        System.out.print("Новый X для начала 1 линии: "); 
        int newStartX = readInt(scanner); 
        System.out.print("Новый Y для начала 1 линии: "); 
        int newStartY = readInt(scanner); 
        line1.start = new Point(newStartX, newStartY); 

        System.out.print("Новый X для конца 1 линии: "); 
        line1.end.x = readInt(scanner); 
        System.out.print("Новый Y для конца 1 линии: "); 
        line1.end.y = readInt(scanner); 

        System.out.println("\nИтог:"); 
        System.out.println("1: " + line1.toString()); 
        System.out.println("2: " + line2.toString());
        System.out.println("3: " + line3.toString());
    }

    private static void testCities() { 
        City cityA = new City("A");
        City cityB = new City("B");
        City cityC = new City("C");
        City cityD = new City("D");
        City cityE = new City("E");
        City cityF = new City("F");

        cityA.addPath(cityF, 1);
        cityA.addPath(cityB, 5);
        cityA.addPath(cityD, 6);
        cityB.addPath(cityA, 5);
        cityB.addPath(cityC, 3);
        cityC.addPath(cityB, 3);
        cityC.addPath(cityD, 4);
        cityD.addPath(cityC, 4);
        cityD.addPath(cityE, 2);
        cityE.addPath(cityF, 2);
        cityF.addPath(cityB, 1);
        cityF.addPath(cityE, 2);

        System.out.println("\nРезультат:");
        System.out.println(cityA.toString());
        System.out.println(cityB.toString());
        System.out.println(cityC.toString());
        System.out.println(cityD.toString());
        System.out.println(cityE.toString());
        System.out.println(cityF.toString());
    }

    private static void testFractions(Scanner scanner) { 
        System.out.println("Дробь 1:");
        System.out.print("Числитель: ");
        int n1 = readInt(scanner);
        System.out.print("Знаменатель: "); 
        int d1 = readInt(scanner); 
        Fraction f1 = new Fraction(n1, d1);

        System.out.println("Дробь 2:"); 
        System.out.print("Числитель: "); 
        int n2 = readInt(scanner); 
        System.out.print("Знаменатель: "); 
        int d2 = readInt(scanner); 
        Fraction f2 = new Fraction(n2, d2);

        System.out.println("Дробь 3:"); 
        System.out.print("Числитель: ");
        int n3 = readInt(scanner);
        System.out.print("Знаменатель: ");
        int d3 = readInt(scanner);
        Fraction f3 = new Fraction(n3, d3);

        System.out.println(f1.toString() + " + " + f2.toString() + " = " + f1.sum(f2).toString()); 
        System.out.println(f1.toString() + " - " + f2.toString() + " = " + f1.minus(f2).toString());
        System.out.println(f1.toString() + " * " + f2.toString() + " = " + f1.multiply(f2).toString()); 
        System.out.println(f1.toString() + " / " + f2.toString() + " = " + f1.div(f2).toString());

        System.out.println("\nВыражение: f1.sum(f2).div(f3).minus(5)");
        Fraction result = f1.sum(f2).div(f3).minus(5); 
        System.out.println("Результат: " + result.toString());
    }
}