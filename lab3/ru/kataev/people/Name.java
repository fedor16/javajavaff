package ru.kataev.people;

public class Name {
    String surname;
    String first;
    String middle;

    public Name(String surname, String first, String middle) {
        this.surname = surname;
        this.first = first;
        this.middle = middle;
    }

    public String toString() {
        String result = "";
        if (surname != null) {
            result += surname.trim();
        }
        if (first != null && !first.isBlank()) {
            result += " " + first.trim();
        }
        if (middle != null && !middle.isBlank()) {
            result += " " + middle.trim();
        }
        return result.trim();
    }
}
