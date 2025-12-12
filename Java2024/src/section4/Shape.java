package section4;

import java.util.Random;

public enum Shape {
    CIRCLE,TRIANGLE,SQUARE,RECTANGLE,HEXAGON;

    static Random generator = new Random();

    public Shape next(){
        return values()[(ordinal() + 1) % values().length ];
    }

    public static Shape randomShape(){
        return values()[generator.nextInt(values().length)];
    }


    public String toString() {
        switch(this){
            case CIRCLE:
                return "The current shape is a CIRCLE";
            case SQUARE:
                return "The current shape is a SQUARE";
            case TRIANGLE:
                return "The current shape is a TRIANGLE";
            case RECTANGLE:
                return "The current shape is a RECTANGLE";
            case HEXAGON:
                return "The current shape is a HEXAGON";
            default:
                return "Unknown shape";
        }
    }

    public static void main(String[] args) {
//        Shape s = Shape.TRIANGLE;
//        Shape s2 = Shape.CIRCLE;
//        System.out.println("Next shape after TRIANGLE is: " + s.next().name());
//
//        // 测试 randomShape 方法
//        Shape randomShape = randomShape();
//        System.out.println("Randomly selected shape: " + randomShape.name());
//
//        // 测试 toString 方法
//        System.out.println(s2);

        for(Shape shape : Shape.values()){
            System.out.println(shape.toString());
        }
    }
}
