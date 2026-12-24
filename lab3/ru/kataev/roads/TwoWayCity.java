package ru.kataev.roads;

public final class TwoWayCity extends City {
    public TwoWayCity(String name) {
        super(name);
    }

    public TwoWayCity(String name, Path[] paths) {
        super(name);
        for (Path path : paths) {
            add(path.city, path.cost);
        }
    }

    @Override
    public void add(City city, int cost) {
        put(city, cost);
        city.put(this, cost);
    }
}
