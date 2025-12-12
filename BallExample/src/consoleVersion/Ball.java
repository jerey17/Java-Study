package consoleVersion;

import com.sun.jdi.PathSearchingVirtualMachine;

public class Ball {
    private int x , y , ballid , dx , dy;
    private static int ballCount = 0;


    public Ball(int bx,int by){
        x = bx;
        y = by;
        ballid = ballCount++;
        dx = 1;
        dy = 1;     //set default direction
    }

    public Ball(String s){
        this(0,0);
        StringSplitter ss = new StringSplitter(s," ");
        setXY(ss.getNthInt(0,5),ss.getNthInt(1,8));
    }

    public int getX(){
        return x;
    }

    public int getY(){
        return y;
    }

    public void setXY(int nx, int ny){
        x = nx;
        y = ny;
    }

    public String toString(){
        return "Ball " +  " at " + x + ", " + y;
    }

    public void showBall(ConsoleCanvas c){
        c.showIt(x,y,'B');
    }

    public void moveBall(BallPark bp){
        int newx=x+dx;
        int newy=y+dy;
        switch(bp.canGoHere(newx,newy)){
            case 0 : x=newx;
                     y=newy;
                     break;
            case 1 : dx = -dx;
                     break;

            case 2 : dy = -dy;
                     break;

            case 3 : dx = -dx;
                     dy = -dy;
                       break;

        }
    }

    public static void main(String[] args) {

    }
}
