package ru.kataev.birds;

public class Parrot extends Bird {
    private final String text;

    public Parrot(String text) {
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException("Нужен текст");
        }
        this.text = text;
    }

    @Override
    public void sing() {
        int count = 1 + (int) (Math.random() * text.length());
        System.out.println(text.substring(0, count));
    }

    @Override
    public String toString() {
        return "Попугай";
    }
}
