package lr2.task5;

public class Rectangle {

    private double length;
    private double width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width  = width;
    }

    public double getLength()          { return length; }
    public double getWidth()           { return width; }
    public void   setLength(double l)  { this.length = l; }
    public void   setWidth(double w)   { this.width  = w; }


    public double getArea() {
        return length * width;
    }

    public double getPerimeter() {
        return 2 * (length + width);
    }

    @Override
    public String toString() {
        return "Rectangle: длина=" + length + ", ширина=" + width;
    }
}