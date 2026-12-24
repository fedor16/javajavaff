public class Path {
    City city;
    int cost;

    public Path(City city, int cost) {
        this.city = city;
        this.cost = cost;
    }

    public String toString() {
        return city.name + ":" + cost;
    }
}
