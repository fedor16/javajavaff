package ru.kataev.birds;

public class Cuckoo extends Bird {
    public Cuckoo() {
    }

    @Override
    public void sing() {
        int count = 1 + (int) (Math.random() * 10);
        for (int i = 0; i < count; i++) {
            System.out.println("ку-ку");
        }
    }

    @Override
    public String toString() {
        return "Кукушка";
    }
}
