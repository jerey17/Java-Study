package Robot;

public abstract class Robot {
    protected double x,y,rad;
    protected char col;
    static int robotCounter = 0;
    protected int robotID;
    protected double angle;

    Robot(double ix,double iy,double ir,double a){
        x = ix;
        y = iy;
        rad = ir;
        angle = a;
        robotID = robotCounter++;
        col = 'r';
    }

    public double getX(){return x;}
    public double getY(){return y;}
    public double getRad(){return rad;}

    public void setXY(double nx,double ny){
        x = nx;
        y = ny;
    }

    public int getID(){return robotID;}
    protected abstract String getStrType();
    public String toString(){return getStrType()+ " at "+Math.round(x)+", "+Math.round(y);}

    protected void drawCircle(MyCanvas mc){
        mc.showCircle(x,y,rad,col);
    }

    protected abstract void drawRobot(MyCanvas mc);

    protected void calX(double s,double a){
        double radAngle = a*Math.PI/180;
        x += s*Math.cos(radAngle);

    }

    protected void calY(double s,double a){
        double radAngle = a*Math.PI/180;
        y += s*Math.sin(radAngle);

    }

    protected abstract void checkRobot(RobotArena ra);

    protected abstract void adjustRobot();

    protected boolean hitting(double ox,double oy,double or){
        return (ox-x)*(ox-x) + (oy-y)*(oy-y) < (or+rad)*(or+rad);
    }

    protected boolean hitting (Robot oRobot) {
        return hitting(oRobot.getX(), oRobot.getY(), oRobot.getRad());
    }

}
