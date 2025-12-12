package section4;

public class TestArrayAndFor {
    public static double[] getArray()
    {
        double[] arr ={1.2,4.5,3.4,6.7};
        return arr;
    }

    public static void main(String[] args) {
        double[] anArray = TestArrayAndFor.getArray();
        for(double d:anArray){
            System.out.println(d);
            d = d + 2.0;
        }
        for(int i=0;i<anArray.length;i++)
        {
            System.out.println(anArray[i]);
            anArray[i] += 2.0;
        }

        for(double d: anArray)
        {
            System.out.println(d);
        }
    }

}
