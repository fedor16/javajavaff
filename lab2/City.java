public class City {
    String name;
    Path[] paths;

    public City(String name) {
        this(name, new Path[0]);
    }

    public City(String name, Path[] paths) {
        this.name = name;
        this.paths = paths;
    }

    public String toString() {
        String result = name;
        for (int i = 0; i < paths.length; i++) {
            result += " " + paths[i];
        }
        return result;
    }
}
