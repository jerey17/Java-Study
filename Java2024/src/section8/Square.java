package section8;

public class Square extends Shape{
    private double l;
    public Square(double length){
        this.l = length;
    }

    @Override
    protected double calculateArea() {
        return l * l;
    }

    @Override
    protected double calculatePerimeter() {
        return 4 * l;
    }
}
