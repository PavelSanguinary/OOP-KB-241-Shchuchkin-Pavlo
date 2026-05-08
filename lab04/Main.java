class Point {
    double x;
    double y;
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }
    public String toString() {
        return "(" + x + "," + y + ")";
    }
}
abstract class Figure {
    public abstract double area();
    public abstract Point centroid();
}
class Triangle extends Figure {
    Point a, b, c;
    public Triangle(Point a, Point b, Point c) {
        this.a = a;
        this.b = b;
        this.c = c;
        if (area() == 0) {
            throw new IllegalArgumentException("Трикутник вироджений");
        }
    }
    public double area() {
        double s = Math.abs( a.x * (b.y - c.y) +b.x * (c.y - a.y) + c.x * (a.y - b.y)) / 2;
        return s;
    }

    public Point centroid() {
        double x = (a.x + b.x + c.x) / 3;
        double y = (a.y + b.y + c.y) / 3;
        return new Point(x, y);
    }
    public String toString() {
        return "Triangle[A" + a + " B" + b + " C" + c + "]";
    }
}
class Quadrilateral extends Figure {
    Point a, b, c, d;
    public Quadrilateral(Point a, Point b, Point c, Point d) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
        if (area() == 0) {
            throw new IllegalArgumentException("Чотирикутник вироджений");
        }
    }
    public double area() {
        double sum = 0;
        sum += a.x * b.y - b.x * a.y;
        sum += b.x * c.y - c.x * b.y;
        sum += c.x * d.y - d.x * c.y;
        sum += d.x * a.y - a.x * d.y;
        return Math.abs(sum) / 2;
    }
    public Point centroid() {
        Point[] p = {a, b, c, d};
        double sum = 0;
        double cx = 0;
        double cy = 0;
        for (int i = 0; i < 4; i++) {
            Point p1 = p[i];
            Point p2 = p[(i + 1) % 4];
            double k = p1.x * p2.y - p2.x * p1.y;
            sum += k;
            cx += (p1.x + p2.x) * k;
            cy += (p1.y + p2.y) * k;
        }
        cx = cx / (3 * sum);
        cy = cy / (3 * sum);

        return new Point(cx, cy);
    }
    public String toString() {
        return "Quadrilateral[A" + a + " B" + b + " C" + c + " D" + d + "]";
    }
}
class Circle extends Figure {
    Point center;
    double radius;
    public Circle(Point center, double radius) {
        this.center = center;
        this.radius = radius;
        if (radius <= 0) {
            throw new IllegalArgumentException("Коло вироджене");
        }
    }
    public double area() {
        return Math.PI * radius * radius;
    }
    public Point centroid() {
        return center;
    }
    public String toString() {
        return "Circle[" + center + " " + radius + "]";
    }
}
public class Main {
    public static void main(String[] args) {
        Triangle t = new Triangle(
                new Point(0, 0),
                new Point(4, 0),
                new Point(0, 3)
        );
        Quadrilateral q = new Quadrilateral(
                new Point(0, 0),
                new Point(4, 0),
                new Point(4, 3),
                new Point(0, 3)
        );
        Circle c = new Circle(new Point(2, 2), 5);
        System.out.println(t);
        System.out.println("Площа: " + t.area());
        System.out.println("Центроїд: " + t.centroid());
        System.out.println();
        System.out.println(q);
        System.out.println("Площа: " + q.area());
        System.out.println("Центроїд: " + q.centroid());
        System.out.println();
        System.out.println(c);
        System.out.println("Площа: " + c.area());
        System.out.println("Центроїд: " + c.centroid());
    }
}