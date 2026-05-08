class Point{
    double x;
    double y;
    public Point(double x, double y){
        this.x = x;
        this.y=y;
    }
    public String toString() {
        return "(" + x + ";" + y + ")";
    }
}
class Segment{
    Point start, end;
    public Segment(Point start, Point end) {
        if (start.x == end.x && start.y == end.y) {
            throw new IllegalArgumentException("Відрізок неправильний!");
        }
        this.start = start;
        this.end = end;
    }
    public double length(){
        double a = Math.pow(end.x - start.x, 2);
        double b = Math.pow(end.y - start.y, 2);
        double l = Math.sqrt(a + b);
        return l;
    }
    public Point middle(){
        double k = (end.x+start.x)/2;
        double b = (end.y+start.y)/2;
        return new Point(k,b);
    }
    public Point intersection(Segment another) {
        double x1 = this.start.x, y1 = this.start.y;
        double x2 = this.end.x,   y2 = this.end.y;
        double x3 = another.start.x, y3 = another.start.y;
        double x4 = another.end.x,   y4 = another.end.y;
        double den = (x1 - x2) * (y3 - y4) - (y1 - y2) * (x3 - x4);
        if (den == 0) {
            return null; 
        }
        double t = ((x1 - x3) * (y3 - y4) - (y1 - y3) * (x3 - x4)) / den;
        double u = -((x1 - x2) * (y1 - y3) - (y1 - y2) * (x1 - x3)) / den;
        if (t >= 0 && t <= 1 && u >= 0 && u <= 1) {
            double x = x1 + t * (x2 - x1);
            double y = y1 + t * (y2 - y1);
            return new Point(x, y);
        }
        return null;
    }
}
public class task2 {
    public static void main(String[] args) {
        Point p1 = new Point(0, 0);
        Point p2 = new Point(3, 4);
        Segment s = new Segment(p1, p2);
        System.out.println(s.length());
        Point p = s.middle();
        System.out.println("Середина відрізка: " + p);
        Segment s1 = new Segment(new Point(0, 0), new Point(4, 4));
        Segment s2 = new Segment(new Point(0, 4), new Point(4, 0));
        Point intersect = s1.intersection(s2);

        if (intersect != null) {
            System.out.println("Пересікаються в: " + intersect);
        } else {
            System.out.println("Не пересікаються");
        }
    }

}
