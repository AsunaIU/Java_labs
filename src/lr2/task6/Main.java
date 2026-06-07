package lr2.task6;

public class Main {
    public static void main(String[] args) {

        Circle circle = new Circle(5);
        Square square = new Square(4);
        Triangle triangle = new Triangle(3, 4, 5);

        Shape[] shapes = {circle, square, triangle};

        for (Shape shape : shapes) {
            System.out.println(shape);
            System.out.printf("  Площадь:   %.2f%n", shape.getArea());
            System.out.printf("  Периметр:  %.2f%n", shape.getPerimeter());
            System.out.println();
        }
    }
}