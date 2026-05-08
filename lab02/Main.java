import java.util.Scanner;
class Point {
    double x;
    double y;
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }
    @Override
    public String toString() {
        return "(" + x + ";" + y + ")";
    }
}
class Line {
    double k;
    double b;
    public Line(double k, double b) {
        this.k = k;
        this.b = b;
    }
    public Point intersection(Line other) {
        if (this.k == other.k) {
            return null;
        }
        // x = (b2 - b1) / (k1 - k2)
        double x = (other.b - this.b) / (this.k - other.k);
        // y = k1 * x + b1
        double y = this.k * x + this.b;

        return new Point(x, y);
    }
}
public class Main {
    public static void main(String[] args) {
        Line line1 = new Line(1, 1);
        Line line2 = new Line(-1, 3);
        Point p = line1.intersection(line2);
        // Output: (1.0;2.0)
        System.out.println(p);
    }
}
