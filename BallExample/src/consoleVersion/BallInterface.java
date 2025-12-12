package consoleVersion;

import java.util.Scanner;

public class BallInterface {
    private Scanner s;
    private ConsoleCanvas c;
    private BallPark myPark;

    private void doDisplay(){
        c = new ConsoleCanvas(myPark.getXSize(), myPark.getYSize());
        myPark.showPark(c);
        System.out.println(c.toString());
    }

    private void simulate(int ntimes){
        for(int ct=0;ct<ntimes;ct++){

        }
    }
}
