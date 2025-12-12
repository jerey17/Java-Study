package Robot;


public class SimpleRobot extends Robot{
    private double rspeed;

    public SimpleRobot(double x, double y, double r,double a,double s) {
        super(x, y, r,a);
        this.rspeed = s;
    }

    public SimpleRobot(double x, double y, double r, double a) {
        super(x,y,r,a);
    }

    @Override
    protected String getStrType(){return "Simple Robot";}


    @Override
    protected void drawRobot(MyCanvas mc) {
        drawCircle(mc);
        mc.showWheel(this.x,this.y,this.rad,this.angle);

    }

    @Override
    protected void checkRobot(RobotArena ra) {
        angle = ra.CheckRobotAngle(x,y,rad,angle,robotID);

    }

    @Override
    protected void adjustRobot() {
         calX(rspeed,angle);
         calY(rspeed,angle);

    }
}
