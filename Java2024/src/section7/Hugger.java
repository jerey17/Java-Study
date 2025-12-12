package section7;

public class Hugger extends Bouncer{
    public Hugger(){
        super();
    }


    public Hugger(double ix,double iy,double ir,double iang,double isp){
        super(ix,iy,ir,iang,isp);
        angle = 90 * Math.floor(angle/90);

    }

    public void checkBall(int xSize,int ySize){
        if(angle<10 && x > xSize-rad*2) angle = 90;
        else if(angle>80 && angle < 100 && y > ySize-rad*2) angle = 180;

    }
}
