package ru.kataev.birds;

public class Sparrow extends Bird {
    public Sparrow() {
    }

    @Override
    public void sing() {
        System.out.println("чырык");
    }

    @Override
    public String toString() {
        return "Воробей";
    }
}
