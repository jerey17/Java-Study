package consoleVersion;

import java.util.ArrayList;

public class BallPark {
    private int xmax,ymax;
    private Ball b;
    private ArrayList<Ball> manyBalls;


    public BallPark(int xp,int yp){
        xmax = xp;
        ymax = yp;
    }

    public BallPark(String s){
        StringSplitter ss = new StringSplitter(s,";");
        StringSplitter sbp = new StringSplitter(ss.getNth(0,"5 10")," ");
        xmax=sbp.getNthInt(0,5);
        ymax=sbp.getNthInt(1,8);
        b=new Ball(ss.getNth(1,"2 5"));
    }

    public int getXSize(){
        return xmax;
    }

    public int getYSize(){
        return ymax;
    }

    public void showPark(ConsoleCanvas c){
        b.showBall(c);
    }
    public void movePark(){
        b.moveBall(this);
    }

    public String toString(){
        return "Park size " + xmax + " by " + ymax + " with " + b.toString();
    }

    public int canGoHere(int x, int y){
        int status = 0;
        if(x<0 || x>=xmax) status += 1;
        if(y<0 || y>=ymax) status += 2;
        return status;
    }

    public static void main(String[] args) {
        BallPark bp = new BallPark("20 12;16 9");
        System.out.println(bp.toString());
        for(int ct =0;ct<10;ct++){
            bp.movePark();
            System.out.println(bp.toString());

        }
    }


}
