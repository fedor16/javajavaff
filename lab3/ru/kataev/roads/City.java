package ru.kataev.roads;

import java.util.ArrayList;

public class City {
    private final String name;
    private final ArrayList<Path> paths = new ArrayList<Path>();

    public City(String name) {
        this.name = name;
    }

    public City(String name, Path[] initial) {
        this(name);
        for (Path path : initial) {
            put(path.city, path.cost);
        }
    }

    public String getName() {
        return name;
    }

    private int index(City city) {
        for (int i = 0; i < paths.size(); i++) {
            if (paths.get(i).city == city) {
                return i;
            }
        }
        return -1;
    }

    final void put(City city, int cost) {
        Path path = new Path(city, cost);
        int i = index(city);
        if (i == -1) {
            paths.add(path);
        } else {
            paths.set(i, path);
        }
    }

    public void add(City city, int cost) {
        put(city, cost);
    }

    public void remove(City city) {
        int i = index(city);
        if (i != -1) {
            paths.remove(i);
        }
    }

    Path[] roads() {
        return paths.toArray(new Path[0]);
    }

    @Override
    public boolean equals(Object other) {
        if (!(other instanceof City)) {
            return false;
        }
        City city = (City) other;
        if (paths.size() != city.paths.size()) {
            return false;
        }
        for (Path path : paths) {
            int i = city.index(path.city);
            if (i == -1 || city.paths.get(i).cost != path.cost) {
                return false;
            }
        }
        return true;
    }

    @Override
    public int hashCode() {
        int result = 0;
        for (Path path : paths) {
            result += path.city.name.hashCode() + path.cost;
        }
        return result;
    }

    public String toString() {
        String result = name;
        for (Path path : paths) {
            result += " " + path;
        }
        return result;
    }
}
