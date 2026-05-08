class Point {
    double x;
    double y;
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }
    public String toString() {
        return "(" + x + ";" + y + ")";
    }
}
class Triangle {
    Point a, b, c;
    public Triangle(Point a, Point b, Point c) {
        if ((a.x == b.x && a.y == b.y) || (a.x == c.x && a.y == c.y) || (b.x == c.x && b.y == c.y)) {
            throw new IllegalArgumentException("Точки не можуть співпадати!");
        }
        double s = Math.abs(
                a.x * (b.y - c.y) + b.x * (c.y - a.y) + c.x * (a.y - b.y)) / 2;
        if (s == 0) {
            throw new IllegalArgumentException("Трикутник не існує або вироджений!");
        }
        this.a = a;
        this.b = b;
        this.c = c;
    }
    public double area() {
        double s = Math.abs( a.x * (b.y - c.y) + b.x * (c.y - a.y) + c.x * (a.y - b.y)) / 2;
        return s;
    }

    public Point centroid() {
        double x = (a.x + b.x + c.x) / 3;
        double y = (a.y + b.y + c.y) / 3;
        return new Point(x, y);
    }
}
public class task3 {
    public static void main(String[] args) {
        Point p1 = new Point(0, 0);
        Point p2 = new Point(4, 0);
        Point p3 = new Point(0, 3);
        Triangle t = new Triangle(p1, p2, p3);
        System.out.println("Площа трикутника: " + t.area());
        Point center = t.centroid();
        System.out.println("Центроїд трикутника: " + center);
    }
}