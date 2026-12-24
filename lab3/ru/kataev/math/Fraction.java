package ru.kataev.math;

import static java.lang.Math.multiplyExact;

public class Fraction {
    int a;
    int b;

    public Fraction(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Знаменатель не может быть нулём");
        }
        this.a = a;
        this.b = b;
    }

    public Fraction sum(Fraction f) {
        int top = Math.addExact(multiplyExact(a, f.b), multiplyExact(f.a, b));
        return new Fraction(top, multiplyExact(b, f.b));
    }

    public Fraction sum(int n) {
        return sum(new Fraction(n, 1));
    }

    public Fraction minus(Fraction f) {
        int top = Math.subtractExact(multiplyExact(a, f.b), multiplyExact(f.a, b));
        return new Fraction(top, multiplyExact(b, f.b));
    }

    public Fraction minus(int n) {
        return minus(new Fraction(n, 1));
    }

    public Fraction mult(Fraction f) {
        return new Fraction(multiplyExact(a, f.a), multiplyExact(b, f.b));
    }

    public Fraction mult(int n) {
        return mult(new Fraction(n, 1));
    }

    public Fraction div(Fraction f) {
        return new Fraction(multiplyExact(a, f.b), multiplyExact(b, f.a));
    }

    public Fraction div(int n) {
        return div(new Fraction(n, 1));
    }

    public String toString() {
        return a + "/" + b;
    }
}
