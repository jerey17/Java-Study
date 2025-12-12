package section7;

/**
 * @author shsmchlr
 * class for simple ball which can bounce around an area
 */
public class Bouncer {
    protected double x, y, rad, angle, speed;	// position, size, angle of movement and speed
    // protected not private for use of inheritance later
    /**
     *
     */
    public Bouncer() {
        this(50, 50, 5, 45, 2);
    }
    /**
     * construct bouncing ball
     * @param ix	initial x position
     * @param iy	y position
     * @param ir	radius
     * @param iang	initial angle of travel
     * @param isp	initial speed
     */
    public Bouncer(double ix, double iy, double ir, double iang, double isp) {
        x = ix;
        y = iy;
        rad = ir;
        angle = iang;
        speed = isp;
    }
    /**
     * function to put ball at nx,ny
     * @param nx
     * @param ny
     */
    public void setXY(double nx, double ny) {
        x = nx;
        y = ny;
    }
    /**
     * function to check where ball is, and adjust angle if is hitting wall
     * @param xSize		max x size of arena
     * @param ySize
     */
    public void checkBall(int xSize, int ySize) {
        if (x < rad || x > xSize - rad) angle = 180 - angle;
        // if ball hit (tried to go through) left or right walls, set mirror angle, being 180-angle
        if (y < rad || y > ySize - rad) angle = -angle;
        // if ball hit (tried to go through) top or bottom walls, set mirror angle, being -angle
    }
    /**
     * move the ball according to speed and angle
     */
    public void adjustBall() {
        double radAngle = angle*Math.PI/180;	// put angle in radians
        x += speed * Math.cos(radAngle);		// new X position
        y += speed * Math.sin(radAngle);		// new Y position
    }
    /**
     * draw the ball into the interface i
     * @param i
     */
    public void drawBall(MyCanvas mc) {
        mc.showCircle(x, y, rad);					// call interface's routine
    }
    /**
     * return string describing ball and its position
     */
    public String toString() {
        return "Ball at " + Math.round(x) + ", " + Math.round(y);
    }
}