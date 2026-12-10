package models;

import java.util.ArrayList;

public class Shape {
    // container of Points
    private ArrayList<Point> points = new ArrayList<>();

    // addPoint(Point) - adds to the container
    public void addPoint(Point point) {
        points.add(point);
    }

    // length of the side that starts at point i
    private double getSide(int i) {
        Point current = points.get(i);
        // % connects the last point back to the first one
        Point next = points.get((i + 1) % points.size());
        return current.distance(next);
    }

    public double calculatePerimeter() {
        double perimeter = 0;
        for (int i = 0; i < points.size(); i++) {
            perimeter += getSide(i);
        }
        return perimeter;
    }

    public double getAverageSide() {
        if (points.isEmpty()) {
            return 0;
        }
        return calculatePerimeter() / points.size();
    }

    public double getLongestSide() {
        double longest = 0;
        for (int i = 0; i < points.size(); i++) {
            longest = Math.max(longest, getSide(i));
        }
        return longest;
    }
}
