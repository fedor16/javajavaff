package ru.kataev.main;

import ru.kataev.roads.City;
import ru.kataev.roads.TwoWayCity;
import ru.kataev.roads.Path;

public class Maps {
    public static City[] first(String[] names, int[] price) {
        City a = new City(names[0]);
        City b = new City(names[1]);
        City c = new City(names[2]);
        City d = new City(names[3]);
        City e = new City(names[4]);
        City f = new City(names[5], new Path[]{new Path(b, price[7]), new Path(e, price[5])});
        a.add(b, price[0]);
        b.add(a, price[0]);
        a.add(d, price[1]);
        d.add(a, price[1]);
        b.add(c, price[2]);
        c.add(b, price[2]);
        c.add(d, price[3]);
        d.add(c, price[3]);
        d.add(e, price[4]);
        e.add(f, price[5]);
        a.add(f, price[6]);
        return new City[]{a, b, c, d, e, f};
    }

    public static City[] second(String[] names, int[] price) {
        City a = new TwoWayCity(names[0]);
        City b = new City(names[1]);
        City c = new City(names[2]);
        City d = new TwoWayCity(names[3]);
        City e = new City(names[4]);
        a.add(b, price[0]);
        a.add(c, price[1]);
        d.add(b, price[2]);
        d.add(e, price[3]);
        b.add(c, price[4]);
        e.add(c, price[5]);
        return new City[]{a, b, c, d, e};
    }
}
