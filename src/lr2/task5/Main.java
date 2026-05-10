package lr2.task5;

public class Main {
    public static void main(String[] args) {

        Rectangle rect = new Rectangle(5.0, 3.0);

        System.out.println(rect);
        System.out.println("Площадь: " + rect.getArea());
        System.out.println("Периметр: " + rect.getPerimeter());

        rect.setLength(10.0);
        rect.setWidth(4.0);
        System.out.println("\nПосле изменения размеров:");
        System.out.println(rect);
        System.out.println("Площадь: " + rect.getArea());
        System.out.println("Периметр: " + rect.getPerimeter());
    }
}
