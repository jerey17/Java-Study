package section1;

public class HelloWorld {
    public static void main(String[] args){
        System.out.println("Hello world!");
        int[] numbers = {5,7,3,9,10,20,98,2,117,6};
        int sum = 0;
        for(int i : numbers){
            sum = sum + i;
        }
        System.out.println(sum);
        System.out.println(3/2);

    }
}

