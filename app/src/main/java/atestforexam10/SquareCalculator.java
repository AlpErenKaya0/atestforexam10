package atestforexam10;

public class SquareCalculator {

    public double calculatePerimeter(Point p1, Point p2) {
        if (p1 == null || p2 == null) throw new IllegalArgumentException("Points cannot be null");

        double side = Math.sqrt(Math.pow(p2.x - p1.x, 2) + Math.pow(p2.y - p1.y, 2));
        
        if (side <= 0) throw new IllegalArgumentException("Side length must be positive");

        return 4 * side;
    }
}