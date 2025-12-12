package section8;

public class Circle extends Shape{
    private double r;

    public Circle(double radis){
        this.r = radis;
    }

    @Override
    protected double calculateArea(){
        return Math.PI * r * r;
    }

    @Override
    protected double calculatePerimeter() {
        return 2 * Math.PI * r;
    }


}
