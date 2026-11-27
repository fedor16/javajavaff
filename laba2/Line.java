public class Line { 
    Point start; 
    Point end;
    public Line(Point start, Point end) { 
        this.start = start; 
        this.end = end; 
    } 
    public String toString() {
        return "Линия начало: " + start.toString() + " конец: " + end.toString();
    } 
} 