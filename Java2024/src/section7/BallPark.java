package section7;

import java.util.ArrayList;


import javafx.scene.paint.Color;

/**
 * @author shsmchlr
 * Class to hold one or more balls, of type Bouncer initially
 */
public class BallPark {
    private int xSize, ySize;									// size of arena

    private Bouncer ball;										// declare Bouncer ball
 	private Hugger hball;										// declare Hugger ball
// 	private DotBall dball;
    private ArrayList<Bouncer> allBalls;						// array list of all balls

    BallPark(int xS, int yS) {
        xSize = xS;
        ySize = yS;
        ball = new Bouncer(xSize / 2, ySize / 2, 25, 45, 10);	// create bouncing ball
		hball = new Hugger(xSize / 2, ySize / 4, 20, 0, 5);		// create hugger ball
//		dball = new DotBall(xSize / 4, ySize / 2, 15, 60, 5, 4);		// create dotball ball
//        allBalls = new ArrayList<Bouncer>();							// create array list of balls
//        allBalls.add(new Bouncer(xSize / 2, ySize / 2, 25, 45, 10));	// add first, being a bouncer
//        allBalls.add(new Hugger(xSize / 2, ySize / 4, 20, 0, 5));		// add a hugger
//        allBalls.add(new DotBall(xSize / 2, 3*ySize / 4, 20, 120, 5, 3));	// and a second

    }
    public int getXSize() {
        return xSize;
    }
    public int getYSize() {
        return ySize;
    }
    /**
     * put ball at x,y
     * @param x
     * @param y
     */
    public void putBall(int x, int y) {
	    ball.setXY(x,y);			// put ball at x, y mouse position
        allBalls.get(0).setXY(x,y);			// put ball at x, y mouse position

    }

    /**
     * draw the world with ball in it
     */
    public void drawWorld (MyCanvas mc) {
        mc.clearCanvas();
	 	mc.setFillColour(Color.RED);					// set the fill colour
	 	ball.drawBall(mc);								// and draw ball
	 	mc.setFillColour(Color.GREEN);
	 	hball.drawBall(mc);								// draw the hugger ball
//	 	mc.setFillColour(Color.RED);					// set the fill colour
//	 	dball.drawBall(mc);								// and draw ball

//        for (Bouncer b : allBalls) {						// for all balls
//            mc.setFillColour(b instanceof Hugger ? Color.GREEN : Color.RED);	// set appropriate fill colour
//            b.drawBall(mc);								// then draw
//        }

    }

    public void updatePark() {
		ball.checkBall(xSize, ySize);						// check the angle
        ball.adjustBall();									// move the ball
		hball.checkBall(xSize, ySize);						// check the angle
        hball.adjustBall();									// move the ball
//		dball.checkBall(xSize, ySize);						// check the angle
//        dball.adjustBall();									// move the ball

//        for (Bouncer b : allBalls) {						// for all balls
//            b.checkBall(xSize, ySize);						// check angle
//            b.adjustBall();									// move ball
//        }

    }
    public String toString() {
        String s = "";
		s = ball.toString();		// set string describing ball
		s += "\n" + hball.toString();		// string for hball
//		s += "\n" + dball.toString();		// string for dball

        for (Bouncer b : allBalls) s = s + "\n" + b.toString();  // add string of each ball
        return s;
    }

}