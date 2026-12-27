class ShapeArea {
    int calculateArea(int side) {
        return side * side;
    }

    int calculateArea(int length, int breadth) {
        return length * breadth;
    }

    double calculateArea(double radius) {
        return Math.PI * radius * radius;
    }
}

public class AreaCalculator {
    public static void main(String[] args) {
        ShapeArea area = new ShapeArea();
        int squareArea = area.calculateArea(5);
        int rectangleArea = area.calculateArea(5, 10);
        double circleArea = area.calculateArea(5);
        System.out.println(squareArea);
        System.out.println(rectangleArea);
        System.out.println(circleArea);
    }
}
