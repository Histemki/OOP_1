package models;

import java.util.ArrayList;

public class Shape {
    // container of Points
    private ArrayList<Point> points = new ArrayList<>();

    // addPoint(Point) - adds to the container
    public void addPoint(Point point) {
        points.add(point);
    }

    public ArrayList<Point> getPoints() {
        return points;
    }

    public int getSideCount() {
        if(points.size() < 2){
            return 0;
        }
        else {
            return points.size();
        }
    }

    // Length of side i
    private double getSide(int i) {
        Point current;
        current = points.get(i);
        Point next;
        next = points.get((i + 1) % points.size());
        return current.distance(next);
    }

    // calculatePerimeter()
    public double calculatePerimeter() {
        double perimeter = 0;
        for (int i = 0; i < getSideCount(); i++) {
            perimeter += getSide(i);
        }
        return perimeter;
    }

    // getAverageSide()
    public double getAverageSide() {
        int sides = getSideCount();
        if(sides == 0){
            return 0;
        }
        else{
            return calculatePerimeter() / sides;
        }
    }

    // getLongestSide()
    public double getLongestSide() {
        double longest = 0;
        for (int i = 0; i < getSideCount(); i++) {
            double side = getSide(i);
            if (side > longest) {
                longest = side;
            }
        }
        return longest;
    }
}