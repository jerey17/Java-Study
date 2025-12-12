package section4;

public class TestVararg {
    static void display(int... numbers){
        System.out.println("Number of arguments: "+ numbers.length);
        for(int i: numbers){
            System.out.println(i);
        }
    }

    public static void main(String[] args) {
        TestVararg.display(100);
        TestVararg.display(1,2,3,4,5);
    }



}
