import java.util.ArrayList; 
import java.util.List; 

public class City { 
    String name; 
    List<Path> paths; 
    public City(String name) { 
        this.name = name; 
        this.paths = new ArrayList<>(); 
    } 
    public void addPath(City destination, int cost) { 
        this.paths.add(new Path(destination, cost)); 
    } 
    public String toString() { 
        String result = name + ": ";
        for (int i = 0; i < paths.size(); i++) {
            Path p = paths.get(i); 
            result = result + "[" + p.destination.name + ":" + p.cost + "] "; 
        } 
        return result; 
    } 
} 