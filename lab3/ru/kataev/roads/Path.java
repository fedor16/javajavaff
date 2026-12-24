package ru.kataev.roads;

public class Path {
    final City city;
    final int cost;

    public Path(City city, int cost) {
        if (city == null || cost < 0) {
            throw new IllegalArgumentException("Проверьте город и цену");
        }
        this.city = city;
        this.cost = cost;
    }

    public String toString() {
        return city.getName() + ":" + cost;
    }
}
