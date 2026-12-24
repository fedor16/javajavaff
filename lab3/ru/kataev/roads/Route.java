package ru.kataev.roads;

import java.util.ArrayList;

public class Route {
    private City start;
    private City end;

    public Route(City start, City end) {
        setStart(start);
        setEnd(end);
    }

    public final void setStart(City city) {
        if (city == null) {
            throw new IllegalArgumentException("Нет начала");
        }
        start = city;
    }

    public final void setEnd(City city) {
        if (city == null) {
            throw new IllegalArgumentException("Нет конца");
        }
        end = city;
    }

    private boolean visited(ArrayList<City> cities, City next) {
        for (City city : cities) {
            if (city == next) {
                return true;
            }
        }
        return false;
    }

    public City[] getRoute() {
        ArrayList<City> cities = new ArrayList<City>();
        ArrayList<Integer> previous = new ArrayList<Integer>();
        cities.add(start);
        previous.add(-1);
        for (int i = 0; i < cities.size(); i++) {
            City current = cities.get(i);
            if (current == end) {
                ArrayList<City> result = new ArrayList<City>();
                for (int j = i; j != -1; j = previous.get(j)) {
                    result.add(0, cities.get(j));
                }
                return result.toArray(new City[0]);
            }
            for (Path path : current.roads()) {
                if (!visited(cities, path.city)) {
                    cities.add(path.city);
                    previous.add(i);
                }
            }
        }
        return new City[0];
    }

    public String toString() {
        String result = "";
        for (City city : getRoute()) {
            if (!result.isEmpty()) {
                result += " -> ";
            }
            result += city.getName();
        }
        return result;
    }
}
